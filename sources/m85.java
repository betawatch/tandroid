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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ m85(int i, int[] iArr, qi5 qi5Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = qi5Var;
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
        ik6 ik6Var;
        boolean z;
        SQLiteCursor queryFinalized;
        ef7 ef7Var;
        int i3;
        TLRPC.Peer peer;
        int i4;
        String str;
        boolean z2;
        ef7 ef7Var2;
        m85 m85Var = this;
        ef7 ef7Var3 = (ef7) m85Var.c;
        TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) m85Var.d;
        boolean z3 = true;
        try {
            i = 0;
            ef7Var3.getUserConfig().y(0, ef7Var3.getUserConfig().m(0) + messages_dialogs.dialogs.size());
            message = null;
            int i5 = 0;
            while (true) {
                j = 1000;
                if (i5 >= messages_dialogs.messages.size()) {
                    break;
                }
                TLRPC.Message message2 = messages_dialogs.messages.get(i5);
                if (g11.a) {
                    ed4.b("search migrate id " + message2.id + " date " + xd6.D0().y0().format(message2.date * 1000));
                }
                if (message == null || message2.date < message.date) {
                    message = message2;
                }
                i5++;
            }
            if (g11.a) {
                ed4.b("migrate step with id " + message.id + " date " + xd6.D0().y0().format(message.date * 1000));
            }
            if (messages_dialogs.dialogs.size() >= 100) {
                i2 = message.id;
            } else {
                if (g11.a) {
                    ed4.b("migrate stop due to not 100 dialogs");
                }
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    ef7Var3.getUserConfig().w(i6, ConnectionsManager.DEFAULT_DATACENTER_ID, ef7Var3.getUserConfig().L, ef7Var3.getUserConfig().M, ef7Var3.getUserConfig().N, ef7Var3.getUserConfig().O, ef7Var3.getUserConfig().P);
                    i6++;
                    j = j;
                }
                i2 = -1;
            }
            j2 = j;
            StringBuilder sb = new StringBuilder(messages_dialogs.dialogs.size() * 12);
            ik6Var = new ik6();
            for (int i8 = 0; i8 < messages_dialogs.dialogs.size(); i8++) {
                TLRPC.Dialog dialog = messages_dialogs.dialogs.get(i8);
                ig3.w(dialog);
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(dialog.id);
                ik6Var.k(dialog.id, dialog);
            }
            SQLiteDatabase sQLiteDatabase = ef7Var3.getMessagesStorage().b;
            Locale locale = Locale.US;
            try {
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT did, folder_id FROM dialogs WHERE did IN (" + sb.toString() + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    long longValue = queryFinalized2.longValue(0);
                    int intValue = queryFinalized2.intValue(1);
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) ik6Var.f(longValue);
                    if (dialog2 != null) {
                        if (dialog2.folder_id == intValue) {
                            messages_dialogs.dialogs.remove(dialog2);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= messages_dialogs.messages.size()) {
                                    break;
                                }
                                TLRPC.Message message3 = messages_dialogs.messages.get(i9);
                                if (a77.B0(message3) == longValue) {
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
                    ik6Var.l(longValue);
                }
                queryFinalized2.dispose();
                if (g11.a) {
                    ed4.b("migrate found missing dialogs " + messages_dialogs.dialogs.size());
                }
                queryFinalized = ef7Var3.getMessagesStorage().b.queryFinalized("SELECT min(date) FROM dialogs WHERE date != 0 AND did >> 32 NOT IN (536870912, 1073741824)", new Object[0]);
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
                    i4 = m85Var.b;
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
                                ef7 ef7Var4 = ef7Var3;
                                try {
                                    ef7Var3.getUserConfig().w(i12, ef7Var3.getUserConfig().K, ef7Var3.getUserConfig().L, ef7Var3.getUserConfig().M, ef7Var3.getUserConfig().N, ef7Var4.getUserConfig().O, ef7Var4.getUserConfig().P);
                                    i11 = i12 + 1;
                                    ef7Var3 = ef7Var4;
                                    z3 = z;
                                } catch (Exception e3) {
                                    e = e3;
                                    ef7Var3 = ef7Var4;
                                    z3 = z;
                                    ed4.g(e, z3);
                                    hl.d3(new zc7(ef7Var3, (byte) 8));
                                    return;
                                }
                            }
                            z2 = z3;
                            ef7Var2 = ef7Var3;
                            if (g11.a) {
                                ed4.b("migrate stop due to reached loaded dialogs " + xd6.D0().y0().format(max * j2));
                            }
                            i2 = -1;
                        } else {
                            z2 = z3;
                            ef7Var2 = ef7Var3;
                        }
                        messages_dialogs.messages.remove(i10);
                        i10--;
                        long B0 = a77.B0(message4);
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) ik6Var.f(B0);
                        ik6Var.l(B0);
                        if (dialog3 != null) {
                            messages_dialogs.dialogs.remove(dialog3);
                        }
                    } else {
                        z2 = z3;
                        ef7Var2 = ef7Var3;
                    }
                    i10++;
                    m85Var = this;
                    ef7Var3 = ef7Var2;
                    z3 = z2;
                    i = 0;
                }
                z = z3;
                ef7Var = ef7Var3;
                if (message != null && message.date < max && i4 != -1) {
                    int i13 = 0;
                    while (i13 < 2) {
                        int i14 = i13;
                        ef7Var.getUserConfig().w(i14, ef7Var.getUserConfig().K, ef7Var.getUserConfig().L, ef7Var.getUserConfig().M, ef7Var.getUserConfig().N, ef7Var.getUserConfig().O, ef7Var.getUserConfig().P);
                        i13 = i14 + 1;
                        str = str;
                    }
                    String str2 = str;
                    if (g11.a) {
                        ed4.b(str2 + xd6.D0().y0().format(max * j2));
                    }
                    i3 = -1;
                    queryFinalized.dispose();
                    ef7Var.getUserConfig().L = message.date;
                    peer = message.peer_id;
                    if (peer.channel_id == 0) {
                        ef7Var.getUserConfig().O = message.peer_id.channel_id;
                        ef7Var.getUserConfig().N = 0L;
                        ef7Var.getUserConfig().M = 0L;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat = messages_dialogs.chats.get(i15);
                            if (chat.id == ef7Var.getUserConfig().O) {
                                ef7Var.getUserConfig().P = chat.access_hash;
                                break;
                            }
                            i15++;
                        }
                    } else if (peer.chat_id != 0) {
                        ef7Var.getUserConfig().N = message.peer_id.chat_id;
                        ef7Var.getUserConfig().O = 0L;
                        ef7Var.getUserConfig().M = 0L;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat2 = messages_dialogs.chats.get(i16);
                            if (chat2.id == ef7Var.getUserConfig().N) {
                                ef7Var.getUserConfig().P = chat2.access_hash;
                                break;
                            }
                            i16++;
                        }
                    } else if (peer.user_id != 0) {
                        ef7Var.getUserConfig().M = message.peer_id.user_id;
                        ef7Var.getUserConfig().N = 0L;
                        ef7Var.getUserConfig().O = 0L;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= messages_dialogs.users.size()) {
                                break;
                            }
                            TLRPC.User user = messages_dialogs.users.get(i17);
                            if (user.id == ef7Var.getUserConfig().M) {
                                ef7Var.getUserConfig().P = user.access_hash;
                                break;
                            }
                            i17++;
                        }
                    }
                    ef7Var3 = ef7Var;
                    ef7Var3.T3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
                    return;
                }
            } else {
                z = true;
                ef7Var = ef7Var3;
            }
            ef7Var3.T3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
            return;
        } catch (Exception e4) {
            e = e4;
            z3 = z;
            ed4.g(e, z3);
            hl.d3(new zc7(ef7Var3, (byte) 8));
            return;
        }
        i3 = i2;
        queryFinalized.dispose();
        ef7Var.getUserConfig().L = message.date;
        peer = message.peer_id;
        if (peer.channel_id == 0) {
        }
        ef7Var3 = ef7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:232:0x05d2, code lost:
    
        if (r9 == null) goto L195;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        byte b = 20;
        long j = 0;
        SQLiteCursor sQLiteCursor = null;
        int i = 0;
        i = 0;
        char c = 1;
        switch (this.a) {
            case 0:
                lb5 lb5Var = (lb5) this.c;
                id[] idVarArr = (id[]) this.d;
                int i2 = this.b;
                id idVar = idVarArr[0];
                if (idVar != null) {
                    idVar.setOnCancelListener(new gt0(lb5Var, i2, (byte) 6));
                    idVarArr[0].show();
                    return;
                }
                return;
            case 1:
                tf5 tf5Var = (tf5) this.c;
                int i3 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                jz9 jz9Var = tf5Var.d;
                uf5 uf5Var = tf5Var.x;
                if (i3 == tf5Var.n) {
                    tf5Var.h = false;
                    TLRPC.Chat chat = uf5Var.P1;
                    u6b u6bVar = uf5Var.t1;
                    if (!gd2.T(chat)) {
                        ik6 ik6Var = jz9Var.h;
                        ArrayList arrayList2 = jz9Var.g;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        int size = arrayList.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            TLObject tLObject = (TLObject) arrayList.get(i4);
                            if (tLObject instanceof TLRPC.ChatParticipant) {
                                ik6Var.k(((TLRPC.ChatParticipant) tLObject).user_id, tLObject);
                            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                                ik6Var.k(a77.B1(((TLRPC.ChannelParticipant) tLObject).peer), tLObject);
                            }
                        }
                        jz9Var.i();
                    }
                    int i5 = tf5Var.f - 1;
                    boolean z = u6bVar.getVisibility() == 0;
                    tf5Var.f();
                    if (tf5Var.f > i5) {
                        uf5Var.K0(i5);
                    }
                    if (tf5Var.h || jz9Var.e() || !uf5Var.n1.V0()) {
                        return;
                    }
                    u6bVar.e(false, z);
                    return;
                }
                return;
            case 2:
                gh5 gh5Var = (gh5) this.c;
                int i6 = this.b;
                String str2 = (String) this.d;
                ArrayList arrayList3 = gh5Var.R;
                int i7 = gh5Var.Q;
                if (i6 == gh5Var.W) {
                    String str3 = (gh5Var.e0[0] ? "$" : "#") + gh5Var.b0;
                    n9b n9bVar = gh5Var.T;
                    if (n9bVar == null || !TextUtils.equals(n9bVar.C, str3)) {
                        gh5Var.T = new n9b(i7, null, str3);
                    }
                    if (gh5Var.T.i.size() <= 0) {
                        gh5Var.T.p(4, true);
                    }
                    gh5Var.S = true;
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    gh5Var.b0 = str2;
                    tL_channels_searchPosts.hashtag = str2;
                    tL_channels_searchPosts.limit = 10;
                    if (arrayList3.isEmpty()) {
                        tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        a77 a77Var = (a77) b00.g(1, arrayList3);
                        tL_channels_searchPosts.offset_rate = gh5Var.c0;
                        tL_channels_searchPosts.offset_peer = ef7.s1(i7).m1(a77Var.k.peer_id);
                    }
                    gh5Var.X = ConnectionsManager.getInstance(i7).sendRequest(tL_channels_searchPosts, new rd7((Object) gh5Var, i6, (Object) str3, (byte) 8));
                    return;
                }
                return;
            case 3:
                b16 b16Var = (b16) this.c;
                v01 v01Var = (v01) this.d;
                int i8 = this.b;
                if (b16Var.M0.getCurrentBrush() instanceof v01) {
                    b16Var.a1 = true;
                }
                b16Var.s(v01Var);
                ty7 ty7Var = b16Var.j1;
                int i9 = ty7Var.d + 1;
                ty7Var.a(i9);
                hl.M3(ty7Var.a[i9], i8);
                ty7Var.e = true;
                return;
            case 4:
                int i10 = this.b;
                int[] iArr = (int[]) this.c;
                qi5 qi5Var = (qi5) this.d;
                String str4 = LaunchActivity.C1;
                ConnectionsManager.getInstance(i10).cancelRequest(iArr[0], true);
                if (qi5Var != null) {
                    qi5Var.run();
                    return;
                }
                return;
            case 5:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i11 = this.b;
                ha6 ha6Var = (ha6) this.d;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    ja6 ja6Var = (ja6) it.next();
                    if (!ja6Var.d) {
                        if (i11 != -1) {
                            ja6Var.b.b(i11);
                        }
                        ja6Var.c = true;
                        ha6Var.invoke(ja6Var.a);
                    }
                }
                return;
            case 6:
                qu6 qu6Var = (qu6) this.c;
                int i12 = this.b;
                ngc ngcVar = (ngc) this.d;
                ArrayList arrayList4 = new ArrayList();
                try {
                    sQLiteCursor = qu6Var.getMessagesStorage().b.queryFinalized("SELECT data, date, hash FROM stickers_v2 WHERE id = " + (i12 + 1), new Object[0]);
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
                        j = qu6.s(arrayList4);
                    }
                } catch (Throwable th) {
                    try {
                        ed4.g(th, true);
                        break;
                    } catch (Throwable th2) {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        throw th2;
                    }
                }
                sQLiteCursor.dispose();
                qu6Var.B1(i12, arrayList4, true, i, j, new kr3(ngcVar, arrayList4, (byte) 1));
                return;
            case 7:
                qu6 qu6Var2 = (qu6) this.c;
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = (TLRPC.TL_help_premiumPromo) this.d;
                int i14 = this.b;
                try {
                    if (tL_help_premiumPromo != null) {
                        qu6Var2.getMessagesStorage().b.executeFast("DELETE FROM premium_promo").stepThis().dispose();
                        SQLitePreparedStatement executeFast = qu6Var2.getMessagesStorage().b.executeFast("REPLACE INTO premium_promo VALUES(?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_help_premiumPromo.getObjectSize());
                        tL_help_premiumPromo.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i14);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = qu6Var2.getMessagesStorage().b.executeFast("UPDATE premium_promo SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i14);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 8:
                ku6 ku6Var = (ku6) this.c;
                ku6 ku6Var2 = (ku6) this.d;
                int i15 = this.b;
                SparseArray sparseArray = ku6Var.w.getMessagesStorage().h;
                ArrayList arrayList5 = (ArrayList) sparseArray.get(i15);
                if (arrayList5 != null) {
                    arrayList5.remove(ku6Var2);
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
                    ef7.s1(i16).i4(qp1Var.a, false, false);
                }
                ul4 ul4Var = qp1Var.c;
                v86 v86Var = qp1Var.b;
                qp1Var.setEnabled(qp1Var.a != null);
                TLRPC.User user = qp1Var.a;
                if (user != null) {
                    v86Var.setText(hl.O2(xd6.a0(null, null, 2131748345, jfc.r(user)), -1, 2, new jt(qp1Var, user.id, b), null));
                }
                v86Var.animate().alpha(1.0f).setDuration(220L).start();
                ul4Var.animate().alpha(0.0f).setDuration(220L).setListener(new jg4(ul4Var)).start();
                return;
            case 10:
                ef7 ef7Var = (ef7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i17 = this.b;
                if (tLObject3 != null) {
                    ef7Var.k2--;
                    TLRPC.TL_peerNotifySettings tL_peerNotifySettings = (TLRPC.TL_peerNotifySettings) tLObject3;
                    SharedPreferences.Editor edit = ef7Var.X3.edit();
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
                    ef7Var.getNotificationsController().h0.a(tL_peerNotifySettings.android_sound, edit, 0L, 0L, i17);
                    edit.apply();
                    if (ef7Var.k2 == 0) {
                        ef7Var.getUserConfig().T = true;
                        ef7Var.getUserConfig().u(false);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                a();
                return;
            case 12:
                ef7 ef7Var2 = (ef7) this.c;
                int i19 = this.b;
                e eVar = (e) this.d;
                ef7Var2.getConnectionsManager().cancelRequest(i19, true);
                eVar.setVisibleDialog(null);
                return;
            case 13:
                ne7 ne7Var = (ne7) this.c;
                int i20 = this.b;
                HashMap hashMap = (HashMap) this.d;
                ArrayList arrayList6 = ne7Var.b;
                arrayList6.clear();
                ne7Var.f = -1;
                ne7Var.g = -1;
                for (int i21 = 0; i21 < i20; i21++) {
                    arrayList6.add(null);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    arrayList6.set(((Integer) entry.getKey()).intValue(), (TLRPC.Photo) entry.getValue());
                }
                ne7Var.h.getNotificationCenter().k(lq7.f3, ne7Var);
                ne7Var.a(0, 80);
                return;
            case 14:
                ((uh7) this.c).getNotificationCenter().k(lq7.r1, (Long) this.d, Integer.valueOf(this.b), Boolean.TRUE);
                return;
            case 15:
                ((NativeInstance) this.c).lambda$onEmitJoinPayload$3(this.b, (String) this.d);
                return;
            case 16:
                ((lq7) this.c).k(this.b, (Object[]) this.d);
                return;
            case 17:
                ls7 ls7Var = (ls7) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                int i22 = this.b;
                ls7Var.w.addAll(0, arrayList7);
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
                ow7 ow7Var = (ow7) this.c;
                s45 s45Var = (s45) this.d;
                int i23 = this.b;
                ow7Var.run();
                hl.d3(new om0(hl.T2(xd6.a0(null, null, 2131749520, lw7.l(s45Var.b), xd6.x(i23, true))), c == true ? 1 : 0));
                return;
            case 19:
                OpusDred.lambda$download$7((TLObject) this.c, (TLRPC.TL_error) this.d, this.b);
                return;
            case 20:
                h08 h08Var = (h08) this.c;
                v01 v01Var2 = (v01) this.d;
                int i24 = this.b;
                if (h08Var.E0.getCurrentBrush() instanceof v01) {
                    h08Var.S0 = true;
                }
                h08Var.s(v01Var2);
                ty7 ty7Var2 = h08Var.a1;
                int i25 = ty7Var2.d + 1;
                ty7Var2.a(i25);
                hl.M3(ty7Var2.a[i25], i24);
                ty7Var2.e = true;
                return;
            case 21:
                r08 r08Var = (r08) this.c;
                r08Var.e((mga) this.d, this.b, r08Var.h);
                r08Var.h = null;
                return;
            case 22:
                p pVar = (p) this.c;
                int i26 = this.b;
                Intent intent2 = (Intent) this.d;
                if (i26 == -1) {
                    Parcelable.Creator<z48> creator = z48.CREATOR;
                    byte[] byteArrayExtra = intent2.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                    z48 z48Var = (z48) (byteArrayExtra != null ? v2f.a(byteArrayExtra, creator) : null);
                    if (z48Var == null || (str = z48Var.h) == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject("paymentMethodData");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenizationData");
                        jSONObject2.getString(TeXSymbolParser.TYPE_ATTR);
                        String string = jSONObject2.getString("token");
                        if (pVar.L0 == null && pVar.N0 == null) {
                            er9 a = b5f.a(string);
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
                        pVar.h0();
                    } catch (JSONException e2) {
                        ed4.g(e2, true);
                    }
                } else if (i26 == 1) {
                    int i27 = n70.b;
                    Status status = intent2 != null ? (Status) intent2.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status") : null;
                    StringBuilder sb = new StringBuilder("android pay error ");
                    sb.append(status != null ? status.b : "");
                    ed4.d(sb.toString());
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
                hg8 hg8Var = (hg8) this.c;
                Uri uri = (Uri) this.d;
                int i28 = this.b;
                hg8Var.getClass();
                try {
                    File file = new File(uri.getPath());
                    int i29 = wec.t0;
                    Point point = hl.q;
                    lm lmVar = new lm(file, true, 0L, 0, null, null, null, 0L, i29, false, point.x, point.y, null, 0, true);
                    Bitmap q = lmVar.q(0L, false);
                    lmVar.u();
                    hl.d3(new m85((Object) hg8Var, i28, (Object) q, (byte) 24));
                    return;
                } catch (Throwable th3) {
                    ed4.g(th3, true);
                    hl.d3(new a68(hg8Var, b));
                    return;
                }
            case 24:
                hg8 hg8Var2 = (hg8) this.c;
                int i30 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                if (i30 == hg8Var2.a) {
                    hg8Var2.setImageBitmap(bitmap);
                    hg8Var2.c = true;
                    hg8Var2.b = false;
                    return;
                }
                return;
            case 25:
                ul8 ul8Var = (ul8) this.c;
                il1 il1Var = (il1) this.d;
                int i31 = this.b;
                cv1 cv1Var = il1Var.b;
                int i32 = cv1.Ed;
                cv1Var.Sa(i31);
                ul8Var.b(i31 == 1 || i31 == 13);
                return;
            case 26:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                String str5 = (String) this.d;
                int i33 = this.b;
                RectF rectF = ProfileActivity.Z6;
                hl.g(str5);
                if (i33 == profileActivity.X2) {
                    e31.b0(profileActivity).i(xd6.M0(2131753706, null)).j();
                    return;
                } else {
                    e31.b0(profileActivity).i(xd6.M0(2131743839, null)).j();
                    return;
                }
            case 27:
                lv8 lv8Var = (lv8) this.c;
                ub9 ub9Var = (ub9) this.d;
                int i34 = this.b;
                if (ub9Var.b() == i34 && lv8Var.e.V2 == i34 && ub9Var.f == 2) {
                    lv8Var.t(ub9Var, i34);
                    return;
                }
                return;
            case 28:
                wja wjaVar = (wja) this.c;
                int i35 = this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                t0b t0bVar = wjaVar.e;
                if (i35 != -1) {
                    int i36 = tL_starGiftCollection.collection_id;
                    int i37 = t0bVar.a;
                    int f = t0bVar.f(i36);
                    if (f != -1) {
                        TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) t0bVar.e.remove(f);
                        t0bVar.h.remove(Integer.valueOf(tL_starGiftCollection2.collection_id));
                        TL_stars.deleteStarGiftCollection deletestargiftcollection = new TL_stars.deleteStarGiftCollection();
                        deletestargiftcollection.peer = ef7.s1(i37).j1(t0bVar.b);
                        deletestargiftcollection.collection_id = tL_starGiftCollection2.collection_id;
                        ConnectionsManager.getInstance(i37).sendRequest(deletestargiftcollection, null);
                    }
                    wjaVar.f(true);
                    tmc tmcVar = wjaVar.n;
                    if (i35 < t0bVar.d().size()) {
                        i35++;
                    }
                    tmcVar.e(-1, i35);
                    wjaVar.o();
                    return;
                }
                return;
            default:
                x29.p((e) this.c, this.b + 1, (v29) this.d);
                return;
        }
    }

    public /* synthetic */ m85(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ m85(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
