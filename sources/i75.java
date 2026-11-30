// default package

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.FrameLayout;
import com.google.android.gms.common.api.Status;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ i75(int i, int[] iArr, sh5 sh5Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = sh5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0348 A[Catch: Exception -> 0x0425, TryCatch #2 {Exception -> 0x0425, blocks: (B:84:0x0232, B:92:0x0256, B:94:0x025e, B:96:0x0285, B:98:0x029b, B:100:0x02a5, B:108:0x02b6, B:115:0x02c1, B:117:0x0301, B:119:0x0307, B:121:0x0333, B:123:0x0348, B:124:0x035f, B:126:0x0367, B:130:0x037b, B:128:0x0385, B:138:0x0388, B:140:0x038e, B:141:0x03a5, B:143:0x03ad, B:147:0x03c1, B:145:0x03ca, B:149:0x03cd, B:151:0x03d3, B:152:0x03ea, B:154:0x03f2, B:158:0x0406), top: B:83:0x0232 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0388 A[Catch: Exception -> 0x0425, TryCatch #2 {Exception -> 0x0425, blocks: (B:84:0x0232, B:92:0x0256, B:94:0x025e, B:96:0x0285, B:98:0x029b, B:100:0x02a5, B:108:0x02b6, B:115:0x02c1, B:117:0x0301, B:119:0x0307, B:121:0x0333, B:123:0x0348, B:124:0x035f, B:126:0x0367, B:130:0x037b, B:128:0x0385, B:138:0x0388, B:140:0x038e, B:141:0x03a5, B:143:0x03ad, B:147:0x03c1, B:145:0x03ca, B:149:0x03cd, B:151:0x03d3, B:152:0x03ea, B:154:0x03f2, B:158:0x0406), top: B:83:0x0232 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        int i;
        TLRPC.Message message;
        long j;
        int i2;
        long j2;
        ej6 ej6Var;
        boolean z;
        SQLiteCursor queryFinalized;
        ce7 ce7Var;
        int i3;
        TLRPC.Peer peer;
        int i4;
        String str;
        boolean z2;
        ce7 ce7Var2;
        i75 i75Var = this;
        ce7 ce7Var3 = (ce7) i75Var.c;
        TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) i75Var.d;
        boolean z3 = true;
        try {
            i = 0;
            ce7Var3.getUserConfig().y(0, ce7Var3.getUserConfig().m(0) + messages_dialogs.dialogs.size());
            message = null;
            int i5 = 0;
            while (true) {
                j = 1000;
                if (i5 >= messages_dialogs.messages.size()) {
                    break;
                }
                TLRPC.Message message2 = messages_dialogs.messages.get(i5);
                if (g11.a) {
                    yc4.b("search migrate id " + message2.id + " date " + sc6.D0().y0().format(message2.date * 1000));
                }
                if (message == null || message2.date < message.date) {
                    message = message2;
                }
                i5++;
            }
            if (g11.a) {
                yc4.b("migrate step with id " + message.id + " date " + sc6.D0().y0().format(message.date * 1000));
            }
            if (messages_dialogs.dialogs.size() >= 100) {
                i2 = message.id;
            } else {
                if (g11.a) {
                    yc4.b("migrate stop due to not 100 dialogs");
                }
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    ce7Var3.getUserConfig().w(i6, ConnectionsManager.DEFAULT_DATACENTER_ID, ce7Var3.getUserConfig().L, ce7Var3.getUserConfig().M, ce7Var3.getUserConfig().N, ce7Var3.getUserConfig().O, ce7Var3.getUserConfig().P);
                    i6++;
                    j = j;
                }
                i2 = -1;
            }
            j2 = j;
            StringBuilder sb = new StringBuilder(messages_dialogs.dialogs.size() * 12);
            ej6Var = new ej6();
            for (int i8 = 0; i8 < messages_dialogs.dialogs.size(); i8++) {
                TLRPC.Dialog dialog = messages_dialogs.dialogs.get(i8);
                fg3.w(dialog);
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(dialog.id);
                ej6Var.k(dialog.id, dialog);
            }
            SQLiteDatabase sQLiteDatabase = ce7Var3.getMessagesStorage().b;
            Locale locale = Locale.US;
            try {
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT did, folder_id FROM dialogs WHERE did IN (" + sb.toString() + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    long longValue = queryFinalized2.longValue(0);
                    int intValue = queryFinalized2.intValue(1);
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) ej6Var.f(longValue);
                    if (dialog2 != null) {
                        if (dialog2.folder_id == intValue) {
                            messages_dialogs.dialogs.remove(dialog2);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= messages_dialogs.messages.size()) {
                                    break;
                                }
                                TLRPC.Message message3 = messages_dialogs.messages.get(i9);
                                if (y57.B0(message3) == longValue) {
                                    messages_dialogs.messages.remove(i9);
                                    i9--;
                                    if (message3.id == dialog2.top_message) {
                                        dialog2.top_message = 0;
                                        break;
                                    }
                                }
                                i9++;
                            }
                        }
                    }
                    ej6Var.l(longValue);
                }
                queryFinalized2.dispose();
                if (g11.a) {
                    yc4.b("migrate found missing dialogs " + messages_dialogs.dialogs.size());
                }
                queryFinalized = ce7Var3.getMessagesStorage().b.queryFinalized("SELECT min(date) FROM dialogs WHERE date != 0 AND did >> 32 NOT IN (536870912, 1073741824)", new Object[0]);
            } catch (Exception e) {
                e = e;
                z = true;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            if (queryFinalized.next()) {
                int max = Math.max(1441062000, queryFinalized.intValue(0));
                int i10 = 0;
                while (true) {
                    int size = messages_dialogs.messages.size();
                    i4 = i75Var.b;
                    str = "migrate stop due to reached loaded dialogs ";
                    if (i10 >= size) {
                        break;
                    }
                    TLRPC.Message message4 = messages_dialogs.messages.get(i10);
                    if (message4.date < max) {
                        if (i4 != -1) {
                            int i11 = i;
                            while (i11 < 2) {
                                int i12 = i11;
                                z = z3;
                                ce7 ce7Var4 = ce7Var3;
                                try {
                                    ce7Var3.getUserConfig().w(i12, ce7Var3.getUserConfig().K, ce7Var3.getUserConfig().L, ce7Var3.getUserConfig().M, ce7Var3.getUserConfig().N, ce7Var4.getUserConfig().O, ce7Var4.getUserConfig().P);
                                    i11 = i12 + 1;
                                    ce7Var3 = ce7Var4;
                                    z3 = z;
                                } catch (Exception e3) {
                                    e = e3;
                                    ce7Var3 = ce7Var4;
                                    z3 = z;
                                    yc4.g(e, z3);
                                    gl.d3(new xb7(ce7Var3, (byte) 8));
                                    return;
                                }
                            }
                            z2 = z3;
                            ce7Var2 = ce7Var3;
                            if (g11.a) {
                                yc4.b("migrate stop due to reached loaded dialogs " + sc6.D0().y0().format(max * j2));
                            }
                            i2 = -1;
                        } else {
                            z2 = z3;
                            ce7Var2 = ce7Var3;
                        }
                        messages_dialogs.messages.remove(i10);
                        i10--;
                        long B0 = y57.B0(message4);
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) ej6Var.f(B0);
                        ej6Var.l(B0);
                        if (dialog3 != null) {
                            messages_dialogs.dialogs.remove(dialog3);
                        }
                    } else {
                        z2 = z3;
                        ce7Var2 = ce7Var3;
                    }
                    i10++;
                    i75Var = this;
                    ce7Var3 = ce7Var2;
                    z3 = z2;
                    i = 0;
                }
                z = z3;
                ce7Var = ce7Var3;
                if (message != null && message.date < max && i4 != -1) {
                    int i13 = 0;
                    while (i13 < 2) {
                        int i14 = i13;
                        ce7Var.getUserConfig().w(i14, ce7Var.getUserConfig().K, ce7Var.getUserConfig().L, ce7Var.getUserConfig().M, ce7Var.getUserConfig().N, ce7Var.getUserConfig().O, ce7Var.getUserConfig().P);
                        i13 = i14 + 1;
                        str = str;
                    }
                    String str2 = str;
                    if (g11.a) {
                        yc4.b(str2 + sc6.D0().y0().format(max * j2));
                    }
                    i3 = -1;
                    queryFinalized.dispose();
                    ce7Var.getUserConfig().L = message.date;
                    peer = message.peer_id;
                    if (peer.channel_id == 0) {
                        ce7Var.getUserConfig().O = message.peer_id.channel_id;
                        ce7Var.getUserConfig().N = 0L;
                        ce7Var.getUserConfig().M = 0L;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat = messages_dialogs.chats.get(i15);
                            if (chat.id == ce7Var.getUserConfig().O) {
                                ce7Var.getUserConfig().P = chat.access_hash;
                                break;
                            }
                            i15++;
                        }
                    } else if (peer.chat_id != 0) {
                        ce7Var.getUserConfig().N = message.peer_id.chat_id;
                        ce7Var.getUserConfig().O = 0L;
                        ce7Var.getUserConfig().M = 0L;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat2 = messages_dialogs.chats.get(i16);
                            if (chat2.id == ce7Var.getUserConfig().N) {
                                ce7Var.getUserConfig().P = chat2.access_hash;
                                break;
                            }
                            i16++;
                        }
                    } else if (peer.user_id != 0) {
                        ce7Var.getUserConfig().M = message.peer_id.user_id;
                        ce7Var.getUserConfig().N = 0L;
                        ce7Var.getUserConfig().O = 0L;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= messages_dialogs.users.size()) {
                                break;
                            }
                            TLRPC.User user = messages_dialogs.users.get(i17);
                            if (user.id == ce7Var.getUserConfig().M) {
                                ce7Var.getUserConfig().P = user.access_hash;
                                break;
                            }
                            i17++;
                        }
                    }
                    ce7Var3 = ce7Var;
                    ce7Var3.T3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
                    return;
                }
            } else {
                z = true;
                ce7Var = ce7Var3;
            }
            ce7Var3.T3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
            return;
        } catch (Exception e4) {
            e = e4;
            z3 = z;
            yc4.g(e, z3);
            gl.d3(new xb7(ce7Var3, (byte) 8));
            return;
        }
        i3 = i2;
        queryFinalized.dispose();
        ce7Var.getUserConfig().L = message.date;
        peer = message.peer_id;
        if (peer.channel_id == 0) {
        }
        ce7Var3 = ce7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:232:0x05d3, code lost:
    
        if (r8 == null) goto L195;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        long j = 0;
        SQLiteCursor sQLiteCursor = null;
        int i = 0;
        i = 0;
        char c = 1;
        switch (this.a) {
            case 0:
                ha5 ha5Var = (ha5) this.c;
                hd[] hdVarArr = (hd[]) this.d;
                int i2 = this.b;
                hd hdVar = hdVarArr[0];
                if (hdVar != null) {
                    hdVar.setOnCancelListener(new gt0(ha5Var, i2, (byte) 6));
                    hdVarArr[0].show();
                    return;
                }
                return;
            case 1:
                pe5 pe5Var = (pe5) this.c;
                int i3 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                cy9 cy9Var = pe5Var.d;
                qe5 qe5Var = pe5Var.x;
                if (i3 == pe5Var.n) {
                    pe5Var.h = false;
                    TLRPC.Chat chat = qe5Var.P1;
                    o5b o5bVar = qe5Var.t1;
                    if (!fd2.T(chat)) {
                        ej6 ej6Var = cy9Var.h;
                        ArrayList arrayList2 = cy9Var.g;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        int size = arrayList.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            TLObject tLObject = (TLObject) arrayList.get(i4);
                            if (tLObject instanceof TLRPC.ChatParticipant) {
                                ej6Var.k(((TLRPC.ChatParticipant) tLObject).user_id, tLObject);
                            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                                ej6Var.k(y57.B1(((TLRPC.ChannelParticipant) tLObject).peer), tLObject);
                            }
                        }
                        cy9Var.i();
                    }
                    int i5 = pe5Var.f - 1;
                    boolean z = o5bVar.getVisibility() == 0;
                    pe5Var.f();
                    if (pe5Var.f > i5) {
                        qe5Var.K0(i5);
                    }
                    if (pe5Var.h || cy9Var.e() || !qe5Var.n1.V0()) {
                        return;
                    }
                    o5bVar.e(false, z);
                    return;
                }
                return;
            case 2:
                cg5 cg5Var = (cg5) this.c;
                int i6 = this.b;
                String str2 = (String) this.d;
                ArrayList arrayList3 = cg5Var.R;
                int i7 = cg5Var.Q;
                if (i6 == cg5Var.W) {
                    String str3 = (cg5Var.e0[0] ? "$" : "#") + cg5Var.b0;
                    g8b g8bVar = cg5Var.T;
                    if (g8bVar == null || !TextUtils.equals(g8bVar.C, str3)) {
                        cg5Var.T = new g8b(i7, null, str3);
                    }
                    if (cg5Var.T.i.size() <= 0) {
                        cg5Var.T.p(4, true);
                    }
                    cg5Var.S = true;
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    cg5Var.b0 = str2;
                    tL_channels_searchPosts.hashtag = str2;
                    tL_channels_searchPosts.limit = 10;
                    if (arrayList3.isEmpty()) {
                        tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        y57 y57Var = (y57) b00.g(1, arrayList3);
                        tL_channels_searchPosts.offset_rate = cg5Var.c0;
                        tL_channels_searchPosts.offset_peer = ce7.s1(i7).m1(y57Var.k.peer_id);
                    }
                    cg5Var.X = ConnectionsManager.getInstance(i7).sendRequest(tL_channels_searchPosts, new pc7((Object) cg5Var, i6, (Object) str3, (byte) 8));
                    return;
                }
                return;
            case 3:
                yz5 yz5Var = (yz5) this.c;
                v01 v01Var = (v01) this.d;
                int i8 = this.b;
                if (yz5Var.G0.getCurrentBrush() instanceof v01) {
                    yz5Var.U0 = true;
                }
                yz5Var.s(v01Var);
                mx7 mx7Var = yz5Var.d1;
                int i9 = mx7Var.d + 1;
                mx7Var.a(i9);
                gl.M3(mx7Var.a[i9], i8);
                mx7Var.e = true;
                return;
            case 4:
                int i10 = this.b;
                int[] iArr = (int[]) this.c;
                sh5 sh5Var = (sh5) this.d;
                String str4 = LaunchActivity.C1;
                ConnectionsManager.getInstance(i10).cancelRequest(iArr[0], true);
                if (sh5Var != null) {
                    sh5Var.run();
                    return;
                }
                return;
            case 5:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i11 = this.b;
                e96 e96Var = (e96) this.d;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    g96 g96Var = (g96) it.next();
                    if (!g96Var.d) {
                        if (i11 != -1) {
                            g96Var.b.b(i11);
                        }
                        g96Var.c = true;
                        e96Var.invoke(g96Var.a);
                    }
                }
                return;
            case 6:
                ot6 ot6Var = (ot6) this.c;
                int i12 = this.b;
                gfc gfcVar = (gfc) this.d;
                ArrayList arrayList4 = new ArrayList();
                try {
                    sQLiteCursor = ot6Var.getMessagesStorage().b.queryFinalized("SELECT data, date, hash FROM stickers_v2 WHERE id = " + (i12 + 1), new Object[0]);
                    if (sQLiteCursor.next()) {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            int readInt32 = byteBufferValue.readInt32(false);
                            for (int i13 = 0; i13 < readInt32; i13++) {
                                arrayList4.add(TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false));
                            }
                            byteBufferValue.reuse();
                        }
                        i = sQLiteCursor.intValue(1);
                        j = ot6.s(arrayList4);
                    }
                } catch (Throwable th) {
                    try {
                        yc4.g(th, true);
                        break;
                    } catch (Throwable th2) {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        throw th2;
                    }
                }
                sQLiteCursor.dispose();
                ot6Var.B1(i12, arrayList4, true, i, j, new hr3(gfcVar, arrayList4, (byte) 1));
                return;
            case 7:
                ot6 ot6Var2 = (ot6) this.c;
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = (TLRPC.TL_help_premiumPromo) this.d;
                int i14 = this.b;
                try {
                    if (tL_help_premiumPromo != null) {
                        ot6Var2.getMessagesStorage().b.executeFast("DELETE FROM premium_promo").stepThis().dispose();
                        SQLitePreparedStatement executeFast = ot6Var2.getMessagesStorage().b.executeFast("REPLACE INTO premium_promo VALUES(?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_help_premiumPromo.getObjectSize());
                        tL_help_premiumPromo.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i14);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = ot6Var2.getMessagesStorage().b.executeFast("UPDATE premium_promo SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i14);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 8:
                it6 it6Var = (it6) this.c;
                it6 it6Var2 = (it6) this.d;
                int i15 = this.b;
                SparseArray sparseArray = it6Var.w.getMessagesStorage().h;
                ArrayList arrayList5 = (ArrayList) sparseArray.get(i15);
                if (arrayList5 != null) {
                    arrayList5.remove(it6Var2);
                    if (arrayList5.isEmpty()) {
                        sparseArray.remove(i15);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                qp1 qp1Var = (qp1) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i16 = this.b;
                if (tLObject2 instanceof TLRPC.User) {
                    qp1Var.a = (TLRPC.User) tLObject2;
                    ce7.s1(i16).i4(qp1Var.a, false, false);
                }
                pl4 pl4Var = qp1Var.c;
                s76 s76Var = qp1Var.b;
                qp1Var.setEnabled(qp1Var.a != null);
                TLRPC.User user = qp1Var.a;
                if (user != null) {
                    s76Var.setText(gl.O2(sc6.a0(null, null, 2131748345, cec.r(user)), -1, 2, new jt((Object) qp1Var, user.id, (byte) 20), null));
                }
                s76Var.animate().alpha(1.0f).setDuration(220L).start();
                pl4Var.animate().alpha(0.0f).setDuration(220L).setListener(new dg4(pl4Var)).start();
                return;
            case 10:
                ce7 ce7Var = (ce7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i17 = this.b;
                if (tLObject3 != null) {
                    ce7Var.k2--;
                    TLRPC.TL_peerNotifySettings tL_peerNotifySettings = (TLRPC.TL_peerNotifySettings) tLObject3;
                    SharedPreferences.Editor edit = ce7Var.X3.edit();
                    int i18 = tL_peerNotifySettings.flags & 1;
                    if (i17 == 0) {
                        if (i18 != 0) {
                            edit.putBoolean("EnablePreviewGroup", tL_peerNotifySettings.show_previews);
                        }
                        if ((tL_peerNotifySettings.flags & 4) != 0) {
                            edit.putInt("EnableGroup2", tL_peerNotifySettings.mute_until);
                        }
                    } else if (i17 == 1) {
                        if (i18 != 0) {
                            edit.putBoolean("EnablePreviewAll", tL_peerNotifySettings.show_previews);
                        }
                        if ((tL_peerNotifySettings.flags & 64) != 0) {
                            edit.putBoolean("EnableAllStories", !tL_peerNotifySettings.stories_muted);
                        }
                        if ((tL_peerNotifySettings.flags & 128) != 0) {
                            edit.putBoolean("EnableHideStoriesSenders", tL_peerNotifySettings.stories_hide_sender);
                        }
                        if ((tL_peerNotifySettings.flags & 4) != 0) {
                            edit.putInt("EnableAll2", tL_peerNotifySettings.mute_until);
                        }
                        if ((tL_peerNotifySettings.flags & 64) != 0) {
                            edit.putBoolean("EnableAllStories", !tL_peerNotifySettings.stories_muted);
                        }
                    } else {
                        if (i18 != 0) {
                            edit.putBoolean("EnablePreviewChannel", tL_peerNotifySettings.show_previews);
                        }
                        if ((tL_peerNotifySettings.flags & 4) != 0) {
                            edit.putInt("EnableChannel2", tL_peerNotifySettings.mute_until);
                        }
                    }
                    ce7Var.getNotificationsController().h0.a(tL_peerNotifySettings.android_sound, edit, 0L, 0L, i17);
                    edit.apply();
                    if (ce7Var.k2 == 0) {
                        ce7Var.getUserConfig().T = true;
                        ce7Var.getUserConfig().u(false);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                a();
                return;
            case 12:
                ce7 ce7Var2 = (ce7) this.c;
                int i19 = this.b;
                e eVar = (e) this.d;
                ce7Var2.getConnectionsManager().cancelRequest(i19, true);
                eVar.setVisibleDialog(null);
                return;
            case 13:
                ld7 ld7Var = (ld7) this.c;
                int i20 = this.b;
                HashMap hashMap = (HashMap) this.d;
                ArrayList arrayList6 = ld7Var.b;
                arrayList6.clear();
                ld7Var.f = -1;
                ld7Var.g = -1;
                for (int i21 = 0; i21 < i20; i21++) {
                    arrayList6.add(null);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    arrayList6.set(((Integer) entry.getKey()).intValue(), (TLRPC.Photo) entry.getValue());
                }
                ld7Var.h.getNotificationCenter().k(203, ld7Var);
                ld7Var.a(0, 80);
                return;
            case 14:
                ((rg7) this.c).getNotificationCenter().k(ep7.r1, (Long) this.d, Integer.valueOf(this.b), Boolean.TRUE);
                return;
            case 15:
                ((NativeInstance) this.c).lambda$onEmitJoinPayload$3(this.b, (String) this.d);
                return;
            case 16:
                ((ep7) this.c).k(this.b, (Object[]) this.d);
                return;
            case 17:
                dr7 dr7Var = (dr7) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                int i22 = this.b;
                dr7Var.w.addAll(0, arrayList7);
                if (a.x || !a.w) {
                    if (i22 == 3 || ((i22 == 1 && a.w) || (i22 == 2 && !a.w))) {
                        Intent intent = new Intent(a.b, (Class<?>) PopupNotificationActivity.class);
                        intent.setFlags(268763140);
                        try {
                            a.b.startActivity(intent);
                            return;
                        } catch (Throwable unused) {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 18:
                hv7 hv7Var = (hv7) this.c;
                x35 x35Var = (x35) this.d;
                int i23 = this.b;
                hv7Var.run();
                gl.d3(new om0(gl.T2(sc6.a0(null, null, 2131749520, ev7.l(x35Var.b), sc6.x(i23, true))), c == true ? 1 : 0));
                return;
            case 19:
                OpusDred.lambda$download$7((TLObject) this.c, (TLRPC.TL_error) this.d, this.b);
                return;
            case 20:
                az7 az7Var = (az7) this.c;
                v01 v01Var2 = (v01) this.d;
                int i24 = this.b;
                if (az7Var.y0.getCurrentBrush() instanceof v01) {
                    az7Var.M0 = true;
                }
                az7Var.s(v01Var2);
                mx7 mx7Var2 = az7Var.U0;
                int i25 = mx7Var2.d + 1;
                mx7Var2.a(i25);
                gl.M3(mx7Var2.a[i25], i24);
                mx7Var2.e = true;
                return;
            case 21:
                kz7 kz7Var = (kz7) this.c;
                kz7Var.e((gfa) this.d, this.b, kz7Var.h);
                kz7Var.h = null;
                return;
            case 22:
                p pVar = (p) this.c;
                int i26 = this.b;
                Intent intent2 = (Intent) this.d;
                if (i26 == -1) {
                    Parcelable.Creator<s38> creator = s38.CREATOR;
                    byte[] byteArrayExtra = intent2.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                    s38 s38Var = (s38) (byteArrayExtra != null ? b1f.a(byteArrayExtra, creator) : null);
                    if (s38Var == null || (str = s38Var.h) == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject("paymentMethodData");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenizationData");
                        jSONObject2.getString(TeXSymbolParser.TYPE_ATTR);
                        String string = jSONObject2.getString("token");
                        if (pVar.L0 == null && pVar.N0 == null) {
                            uq9 a = i3f.a(string);
                            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) a.c, (String) a.b);
                            bd1 bd1Var = (bd1) a.d;
                            pVar.y0 = bd1Var.c() + " *" + bd1Var.d();
                        } else {
                            TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay = new TLRPC.TL_inputPaymentCredentialsGooglePay();
                            pVar.K0 = tL_inputPaymentCredentialsGooglePay;
                            tL_inputPaymentCredentialsGooglePay.payment_token = new TLRPC.TL_dataJSON();
                            pVar.K0.payment_token.data = jSONObject2.toString();
                            String optString = jSONObject.optString("description");
                            if (TextUtils.isEmpty(optString)) {
                                pVar.y0 = "Android Pay";
                            } else {
                                pVar.y0 = optString;
                            }
                        }
                        pVar.g0();
                    } catch (JSONException e2) {
                        yc4.g(e2, true);
                    }
                } else if (i26 == 1) {
                    int i27 = n70.b;
                    Status status = intent2 != null ? (Status) intent2.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status") : null;
                    StringBuilder sb = new StringBuilder("android pay error ");
                    sb.append(status != null ? status.b : "");
                    yc4.d(sb.toString());
                }
                pVar.M0(true, false);
                pVar.I0(false);
                FrameLayout frameLayout = pVar.Q;
                if (frameLayout != null) {
                    frameLayout.setClickable(true);
                    return;
                }
                return;
            case 23:
                ze8 ze8Var = (ze8) this.c;
                Uri uri = (Uri) this.d;
                int i28 = this.b;
                ze8Var.getClass();
                try {
                    File file = new File(uri.getPath());
                    int i29 = pdc.t0;
                    Point point = gl.q;
                    km kmVar = new km(file, true, 0L, 0, null, null, null, 0L, i29, false, point.x, point.y, null, 0, true);
                    Bitmap q = kmVar.q(0L, false);
                    kmVar.u();
                    gl.d3(new i75((Object) ze8Var, i28, (Object) q, (byte) 24));
                    return;
                } catch (Throwable th3) {
                    yc4.g(th3, true);
                    gl.d3(new h58(ze8Var, (byte) 19));
                    return;
                }
            case 24:
                ze8 ze8Var2 = (ze8) this.c;
                int i30 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                if (i30 == ze8Var2.a) {
                    ze8Var2.setImageBitmap(bitmap);
                    ze8Var2.c = true;
                    ze8Var2.b = false;
                    return;
                }
                return;
            case 25:
                lk8 lk8Var = (lk8) this.c;
                il1 il1Var = (il1) this.d;
                int i31 = this.b;
                cv1 cv1Var = il1Var.b;
                int i32 = cv1.Bd;
                cv1Var.Ta(i31);
                lk8Var.b(i31 == 1 || i31 == 13);
                return;
            case 26:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                String str5 = (String) this.d;
                int i33 = this.b;
                RectF rectF = ProfileActivity.Z6;
                gl.g(str5);
                if (i33 == profileActivity.X2) {
                    e31.b0(profileActivity).i(sc6.M0(2131753706, null)).j();
                    return;
                } else {
                    e31.b0(profileActivity).i(sc6.M0(2131743839, null)).j();
                    return;
                }
            case 27:
                cu8 cu8Var = (cu8) this.c;
                na9 na9Var = (na9) this.d;
                int i34 = this.b;
                if (na9Var.b() == i34 && cu8Var.e.V2 == i34 && na9Var.f == 2) {
                    cu8Var.t(na9Var, i34);
                    return;
                }
                return;
            case 28:
                pia piaVar = (pia) this.c;
                int i35 = this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                mza mzaVar = piaVar.e;
                if (i35 != -1) {
                    int i36 = tL_starGiftCollection.collection_id;
                    int i37 = mzaVar.a;
                    int f = mzaVar.f(i36);
                    if (f != -1) {
                        TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) mzaVar.e.remove(f);
                        mzaVar.h.remove(Integer.valueOf(tL_starGiftCollection2.collection_id));
                        TL_stars.deleteStarGiftCollection deletestargiftcollection = new TL_stars.deleteStarGiftCollection();
                        deletestargiftcollection.peer = ce7.s1(i37).j1(mzaVar.b);
                        deletestargiftcollection.collection_id = tL_starGiftCollection2.collection_id;
                        ConnectionsManager.getInstance(i37).sendRequest(deletestargiftcollection, null);
                    }
                    piaVar.f(true);
                    llc llcVar = piaVar.n;
                    if (i35 < mzaVar.d().size()) {
                        i35++;
                    }
                    llcVar.e(-1, i35);
                    piaVar.o();
                    return;
                }
                return;
            default:
                q19.p((e) this.c, this.b + 1, (o19) this.d);
                return;
        }
    }

    public /* synthetic */ i75(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ i75(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
