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
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ta5(int i, int[] iArr, uh5 uh5Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = uh5Var;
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
        qm6 qm6Var;
        boolean z;
        SQLiteCursor queryFinalized;
        qh7 qh7Var;
        int i3;
        TLRPC.Peer peer;
        int i4;
        String str;
        boolean z2;
        qh7 qh7Var2;
        ta5 ta5Var = this;
        qh7 qh7Var3 = (qh7) ta5Var.c;
        TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) ta5Var.d;
        boolean z3 = true;
        try {
            i = 0;
            qh7Var3.getUserConfig().y(0, qh7Var3.getUserConfig().m(0) + messages_dialogs.dialogs.size());
            message = null;
            int i5 = 0;
            while (true) {
                j = 1000;
                if (i5 >= messages_dialogs.messages.size()) {
                    break;
                }
                TLRPC.Message message2 = messages_dialogs.messages.get(i5);
                if (j21.a) {
                    if4.b("search migrate id " + message2.id + " date " + fg6.D0().y0().format(message2.date * 1000));
                }
                if (message == null || message2.date < message.date) {
                    message = message2;
                }
                i5++;
            }
            if (j21.a) {
                if4.b("migrate step with id " + message.id + " date " + fg6.D0().y0().format(message.date * 1000));
            }
            if (messages_dialogs.dialogs.size() >= 100) {
                i2 = message.id;
            } else {
                if (j21.a) {
                    if4.b("migrate stop due to not 100 dialogs");
                }
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    qh7Var3.getUserConfig().w(i6, ConnectionsManager.DEFAULT_DATACENTER_ID, qh7Var3.getUserConfig().L, qh7Var3.getUserConfig().M, qh7Var3.getUserConfig().N, qh7Var3.getUserConfig().O, qh7Var3.getUserConfig().P);
                    i6++;
                    j = j;
                }
                i2 = -1;
            }
            j2 = j;
            StringBuilder sb = new StringBuilder(messages_dialogs.dialogs.size() * 12);
            qm6Var = new qm6();
            for (int i8 = 0; i8 < messages_dialogs.dialogs.size(); i8++) {
                TLRPC.Dialog dialog = messages_dialogs.dialogs.get(i8);
                ai3.w(dialog);
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(dialog.id);
                qm6Var.k(dialog.id, dialog);
            }
            SQLiteDatabase sQLiteDatabase = qh7Var3.getMessagesStorage().b;
            Locale locale = Locale.US;
            try {
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT did, folder_id FROM dialogs WHERE did IN (" + sb.toString() + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    long longValue = queryFinalized2.longValue(0);
                    int intValue = queryFinalized2.intValue(1);
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) qm6Var.f(longValue);
                    if (dialog2 != null) {
                        if (dialog2.folder_id == intValue) {
                            messages_dialogs.dialogs.remove(dialog2);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= messages_dialogs.messages.size()) {
                                    break;
                                }
                                TLRPC.Message message3 = messages_dialogs.messages.get(i9);
                                if (k97.B0(message3) == longValue) {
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
                    qm6Var.l(longValue);
                }
                queryFinalized2.dispose();
                if (j21.a) {
                    if4.b("migrate found missing dialogs " + messages_dialogs.dialogs.size());
                }
                queryFinalized = qh7Var3.getMessagesStorage().b.queryFinalized("SELECT min(date) FROM dialogs WHERE date != 0 AND did >> 32 NOT IN (536870912, 1073741824)", new Object[0]);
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
                    i4 = ta5Var.b;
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
                                qh7 qh7Var4 = qh7Var3;
                                try {
                                    qh7Var3.getUserConfig().w(i12, qh7Var3.getUserConfig().K, qh7Var3.getUserConfig().L, qh7Var3.getUserConfig().M, qh7Var3.getUserConfig().N, qh7Var4.getUserConfig().O, qh7Var4.getUserConfig().P);
                                    i11 = i12 + 1;
                                    qh7Var3 = qh7Var4;
                                    z3 = z;
                                } catch (Exception e3) {
                                    e = e3;
                                    qh7Var3 = qh7Var4;
                                    z3 = z;
                                    if4.g(e, z3);
                                    ul.e3(new ef7(qh7Var3, (byte) 10));
                                    return;
                                }
                            }
                            z2 = z3;
                            qh7Var2 = qh7Var3;
                            if (j21.a) {
                                if4.b("migrate stop due to reached loaded dialogs " + fg6.D0().y0().format(max * j2));
                            }
                            i2 = -1;
                        } else {
                            z2 = z3;
                            qh7Var2 = qh7Var3;
                        }
                        messages_dialogs.messages.remove(i10);
                        i10--;
                        long B0 = k97.B0(message4);
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) qm6Var.f(B0);
                        qm6Var.l(B0);
                        if (dialog3 != null) {
                            messages_dialogs.dialogs.remove(dialog3);
                        }
                    } else {
                        z2 = z3;
                        qh7Var2 = qh7Var3;
                    }
                    i10++;
                    ta5Var = this;
                    qh7Var3 = qh7Var2;
                    z3 = z2;
                    i = 0;
                }
                z = z3;
                qh7Var = qh7Var3;
                if (message != null && message.date < max && i4 != -1) {
                    int i13 = 0;
                    while (i13 < 2) {
                        int i14 = i13;
                        qh7Var.getUserConfig().w(i14, qh7Var.getUserConfig().K, qh7Var.getUserConfig().L, qh7Var.getUserConfig().M, qh7Var.getUserConfig().N, qh7Var.getUserConfig().O, qh7Var.getUserConfig().P);
                        i13 = i14 + 1;
                        str = str;
                    }
                    String str2 = str;
                    if (j21.a) {
                        if4.b(str2 + fg6.D0().y0().format(max * j2));
                    }
                    i3 = -1;
                    queryFinalized.dispose();
                    qh7Var.getUserConfig().L = message.date;
                    peer = message.peer_id;
                    if (peer.channel_id == 0) {
                        qh7Var.getUserConfig().O = message.peer_id.channel_id;
                        qh7Var.getUserConfig().N = 0L;
                        qh7Var.getUserConfig().M = 0L;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat = messages_dialogs.chats.get(i15);
                            if (chat.id == qh7Var.getUserConfig().O) {
                                qh7Var.getUserConfig().P = chat.access_hash;
                                break;
                            }
                            i15++;
                        }
                    } else if (peer.chat_id != 0) {
                        qh7Var.getUserConfig().N = message.peer_id.chat_id;
                        qh7Var.getUserConfig().O = 0L;
                        qh7Var.getUserConfig().M = 0L;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat2 = messages_dialogs.chats.get(i16);
                            if (chat2.id == qh7Var.getUserConfig().N) {
                                qh7Var.getUserConfig().P = chat2.access_hash;
                                break;
                            }
                            i16++;
                        }
                    } else if (peer.user_id != 0) {
                        qh7Var.getUserConfig().M = message.peer_id.user_id;
                        qh7Var.getUserConfig().N = 0L;
                        qh7Var.getUserConfig().O = 0L;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= messages_dialogs.users.size()) {
                                break;
                            }
                            TLRPC.User user = messages_dialogs.users.get(i17);
                            if (user.id == qh7Var.getUserConfig().M) {
                                qh7Var.getUserConfig().P = user.access_hash;
                                break;
                            }
                            i17++;
                        }
                    }
                    qh7Var3 = qh7Var;
                    qh7Var3.U3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
                    return;
                }
            } else {
                z = true;
                qh7Var = qh7Var3;
            }
            qh7Var3.U3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
            return;
        } catch (Exception e4) {
            e = e4;
            z3 = z;
            if4.g(e, z3);
            ul.e3(new ef7(qh7Var3, (byte) 10));
            return;
        }
        i3 = i2;
        queryFinalized.dispose();
        qh7Var.getUserConfig().L = message.date;
        peer = message.peer_id;
        if (peer.channel_id == 0) {
        }
        qh7Var3 = qh7Var;
    }

    private final void b() {
        vy8 vy8Var = (vy8) this.c;
        ef9 ef9Var = (ef9) this.d;
        int b = ef9Var.b();
        int i = this.b;
        if (b == i && vy8Var.f.V2 == i && ef9Var.f == 2) {
            vy8Var.t(ef9Var, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:287:0x069d, code lost:
    
        if (r8 == null) goto L237;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        long j = 0;
        SQLiteCursor sQLiteCursor = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        int i = 0;
        i = 0;
        char c = 1;
        switch (this.a) {
            case 0:
                td5 td5Var = (td5) this.c;
                wd[] wdVarArr = (wd[]) this.d;
                int i2 = this.b;
                wd wdVar = wdVarArr[0];
                if (wdVar != null) {
                    wdVar.setOnCancelListener(new ku0(td5Var, i2, (byte) 6));
                    wdVarArr[0].show();
                    return;
                }
                return;
            case 1:
                ai5 ai5Var = (ai5) this.c;
                int i3 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                u2a u2aVar = ai5Var.d;
                bi5 bi5Var = ai5Var.x;
                if (i3 == ai5Var.n) {
                    ai5Var.h = false;
                    TLRPC.Chat chat = bi5Var.L1;
                    pab pabVar = bi5Var.p1;
                    if (!se2.T(chat)) {
                        qm6 qm6Var = u2aVar.h;
                        ArrayList arrayList2 = u2aVar.g;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        int size = arrayList.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            TLObject tLObject = (TLObject) arrayList.get(i4);
                            if (tLObject instanceof TLRPC.ChatParticipant) {
                                qm6Var.k(((TLRPC.ChatParticipant) tLObject).user_id, tLObject);
                            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                                qm6Var.k(k97.C1(((TLRPC.ChannelParticipant) tLObject).peer), tLObject);
                            }
                        }
                        u2aVar.i();
                    }
                    int i5 = ai5Var.f - 1;
                    boolean z = pabVar.getVisibility() == 0;
                    ai5Var.f();
                    if (ai5Var.f > i5) {
                        bi5Var.E0(i5);
                    }
                    if (ai5Var.h || u2aVar.e() || !bi5Var.j1.X0()) {
                        return;
                    }
                    pabVar.e(false, z);
                    return;
                }
                return;
            case 2:
                nj5 nj5Var = (nj5) this.c;
                int i6 = this.b;
                String str2 = (String) this.d;
                ArrayList arrayList3 = nj5Var.R;
                int i7 = nj5Var.Q;
                if (i6 == nj5Var.W) {
                    String str3 = (nj5Var.e0[0] ? "$" : "#") + nj5Var.b0;
                    jdb jdbVar = nj5Var.T;
                    if (jdbVar == null || !TextUtils.equals(jdbVar.C, str3)) {
                        nj5Var.T = new jdb(i7, null, str3);
                    }
                    if (nj5Var.T.i.size() <= 0) {
                        nj5Var.T.p(4, true);
                    }
                    nj5Var.S = true;
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    nj5Var.b0 = str2;
                    tL_channels_searchPosts.hashtag = str2;
                    tL_channels_searchPosts.limit = 10;
                    if (arrayList3.isEmpty()) {
                        tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        k97 k97Var = (k97) f10.g(1, arrayList3);
                        tL_channels_searchPosts.offset_rate = nj5Var.c0;
                        tL_channels_searchPosts.offset_peer = qh7.s1(i7).m1(k97Var.k.peer_id);
                    }
                    nj5Var.X = ConnectionsManager.getInstance(i7).sendRequest(tL_channels_searchPosts, new dg7((Object) nj5Var, i6, (Object) str3, (byte) 8));
                    return;
                }
                return;
            case 3:
                i36 i36Var = (i36) this.c;
                y11 y11Var = (y11) this.d;
                int i8 = this.b;
                if (i36Var.w0.getCurrentBrush() instanceof y11) {
                    i36Var.K0 = true;
                }
                i36Var.s(y11Var);
                c28 c28Var = i36Var.T0;
                int i9 = c28Var.d + 1;
                c28Var.a(i9);
                ul.N3(c28Var.a[i9], i8);
                c28Var.e = true;
                return;
            case 4:
                int i10 = this.b;
                int[] iArr = (int[]) this.c;
                uh5 uh5Var = (uh5) this.d;
                String str4 = LaunchActivity.C1;
                ConnectionsManager.getInstance(i10).cancelRequest(iArr[0], true);
                if (uh5Var != null) {
                    uh5Var.run();
                    return;
                }
                return;
            case 5:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i11 = this.b;
                pc6 pc6Var = (pc6) this.d;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    rc6 rc6Var = (rc6) it.next();
                    if (!rc6Var.d) {
                        if (i11 != -1) {
                            rc6Var.b.b(i11);
                        }
                        rc6Var.c = true;
                        pc6Var.invoke(rc6Var.a);
                    }
                }
                return;
            case 6:
                yw6 yw6Var = (yw6) this.c;
                int i12 = this.b;
                mkc mkcVar = (mkc) this.d;
                ArrayList arrayList4 = new ArrayList();
                try {
                    sQLiteCursor = yw6Var.getMessagesStorage().b.queryFinalized("SELECT data, date, hash FROM stickers_v2 WHERE id = " + (i12 + 1), new Object[0]);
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
                        j = yw6.s(arrayList4);
                    }
                } catch (Throwable th) {
                    try {
                        if4.g(th, true);
                        break;
                    } finally {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                    }
                }
                sQLiteCursor.dispose();
                yw6Var.B1(i12, arrayList4, true, i, j, new et3(mkcVar, arrayList4, (byte) 1));
                return;
            case 7:
                yw6 yw6Var2 = (yw6) this.c;
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = (TLRPC.TL_help_premiumPromo) this.d;
                int i14 = this.b;
                try {
                    if (tL_help_premiumPromo != null) {
                        yw6Var2.getMessagesStorage().b.executeFast("DELETE FROM premium_promo").stepThis().dispose();
                        SQLitePreparedStatement executeFast = yw6Var2.getMessagesStorage().b.executeFast("REPLACE INTO premium_promo VALUES(?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_help_premiumPromo.getObjectSize());
                        tL_help_premiumPromo.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i14);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = yw6Var2.getMessagesStorage().b.executeFast("UPDATE premium_promo SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i14);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 8:
                sw6 sw6Var = (sw6) this.c;
                sw6 sw6Var2 = (sw6) this.d;
                int i15 = this.b;
                SparseArray sparseArray = sw6Var.w.getMessagesStorage().h;
                ArrayList arrayList5 = (ArrayList) sparseArray.get(i15);
                if (arrayList5 != null) {
                    arrayList5.remove(sw6Var2);
                    if (arrayList5.isEmpty()) {
                        sparseArray.remove(i15);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                vq1 vq1Var = (vq1) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i16 = this.b;
                if (tLObject2 instanceof TLRPC.User) {
                    vq1Var.a = (TLRPC.User) tLObject2;
                    qh7.s1(i16).j4(vq1Var.a, false, false);
                }
                wn4 wn4Var = vq1Var.c;
                db6 db6Var = vq1Var.b;
                vq1Var.setEnabled(vq1Var.a != null);
                TLRPC.User user = vq1Var.a;
                if (user != null) {
                    db6Var.setText(ul.P2(fg6.a0(null, null, 2131748343, ijc.r(user)), -1, 2, new bu((Object) vq1Var, user.id, (byte) 20), null));
                }
                db6Var.animate().alpha(1.0f).setDuration(220L).start();
                wn4Var.animate().alpha(0.0f).setDuration(220L).setListener(new oi4(wn4Var)).start();
                return;
            case 10:
                qh7 qh7Var = (qh7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i17 = this.b;
                if (tLObject3 != null) {
                    qh7Var.m2--;
                    TLRPC.TL_peerNotifySettings tL_peerNotifySettings = (TLRPC.TL_peerNotifySettings) tLObject3;
                    SharedPreferences.Editor edit = qh7Var.Z3.edit();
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
                    qh7Var.getNotificationsController().h0.a(tL_peerNotifySettings.android_sound, edit, 0L, 0L, i17);
                    edit.apply();
                    if (qh7Var.m2 == 0) {
                        qh7Var.getUserConfig().T = true;
                        qh7Var.getUserConfig().u(false);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                a();
                return;
            case 12:
                qh7 qh7Var2 = (qh7) this.c;
                int i19 = this.b;
                e eVar = (e) this.d;
                qh7Var2.getConnectionsManager().cancelRequest(i19, true);
                eVar.setVisibleDialog(null);
                return;
            case 13:
                zg7 zg7Var = (zg7) this.c;
                int i20 = this.b;
                HashMap hashMap = (HashMap) this.d;
                ArrayList arrayList6 = zg7Var.b;
                arrayList6.clear();
                zg7Var.f = -1;
                zg7Var.g = -1;
                for (int i21 = 0; i21 < i20; i21++) {
                    arrayList6.add(null);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    arrayList6.set(((Integer) entry.getKey()).intValue(), (TLRPC.Photo) entry.getValue());
                }
                zg7Var.h.getNotificationCenter().k(yt7.h3, zg7Var);
                zg7Var.a(0, 80);
                return;
            case 14:
                ((gk7) this.c).getNotificationCenter().k(yt7.t1, (Long) this.d, Integer.valueOf(this.b), Boolean.TRUE);
                return;
            case 15:
                gk7 gk7Var = (gk7) this.c;
                int i22 = this.b;
                m71 m71Var = (m71) this.d;
                bk7 bk7Var = new bk7();
                try {
                    try {
                        SQLiteCursor queryFinalized = gk7Var.b.queryFinalized("SELECT offset_pos, read_pos, updated_at FROM news_feed_state WHERE feed_type = " + i22, new Object[0]);
                        try {
                            if (queryFinalized.next()) {
                                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    bk7Var.d = TL_feed.FeedPosition.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    byteBufferValue2.reuse();
                                }
                                NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(1);
                                if (byteBufferValue3 != null) {
                                    bk7Var.e = TL_feed.FeedPosition.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                    byteBufferValue3.reuse();
                                }
                                queryFinalized.longValue(2);
                            }
                            queryFinalized.dispose();
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            SQLiteCursor queryFinalized2 = gk7Var.b.queryFinalized("SELECT data FROM news_feed_messages WHERE feed_type = " + i22 + " ORDER BY pos ASC", new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    NativeByteBuffer byteBufferValue4 = queryFinalized2.byteBufferValue(0);
                                    if (byteBufferValue4 != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                        byteBufferValue4.reuse();
                                        if (TLdeserialize != null && !(TLdeserialize instanceof TLRPC.TL_messageEmpty) && TLdeserialize.peer_id != null) {
                                            bk7Var.a.add(TLdeserialize);
                                            gk7.b(TLdeserialize.peer_id, arrayList7, arrayList8);
                                            gk7.d(TLdeserialize, arrayList7, arrayList8, null);
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLiteCursor3 = queryFinalized2;
                                    gk7Var.p(e, true);
                                    ul.e3(new od7(m71Var, bk7Var, (byte) 27));
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    sQLiteCursor2 = queryFinalized2;
                                    if (sQLiteCursor2 != null) {
                                        sQLiteCursor2.dispose();
                                    }
                                    throw th;
                                }
                            }
                            queryFinalized2.dispose();
                            if (!arrayList8.isEmpty()) {
                                gk7Var.R(TextUtils.join(",", arrayList8), bk7Var.c);
                            }
                            if (!arrayList7.isEmpty()) {
                                gk7Var.m0(arrayList7, bk7Var.b, false);
                            }
                        } catch (Exception e3) {
                            e = e3;
                            sQLiteCursor3 = queryFinalized;
                        } catch (Throwable th3) {
                            th = th3;
                            sQLiteCursor2 = queryFinalized;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Exception e4) {
                    e = e4;
                }
                ul.e3(new od7(m71Var, bk7Var, (byte) 27));
                return;
            case 16:
                ((NativeInstance) this.c).lambda$onEmitJoinPayload$3(this.b, (String) this.d);
                return;
            case 17:
                ((yt7) this.c).k(this.b, (Object[]) this.d);
                return;
            case 18:
                xv7 xv7Var = (xv7) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i23 = this.b;
                xv7Var.w.addAll(0, arrayList9);
                if (a.x || !a.w) {
                    if (i23 == 3 || ((i23 == 1 && a.w) || (i23 == 2 && !a.w))) {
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
            case 19:
                zz7 zz7Var = (zz7) this.c;
                z65 z65Var = (z65) this.d;
                int i24 = this.b;
                zz7Var.run();
                ul.e3(new rn0(ul.U2(fg6.a0(null, null, 2131749521, wz7.m(z65Var.b), fg6.x(i24, true))), c == true ? 1 : 0));
                return;
            case 20:
                OpusDred.lambda$download$7((TLObject) this.c, (TLRPC.TL_error) this.d, this.b);
                return;
            case 21:
                q38 q38Var = (q38) this.c;
                y11 y11Var2 = (y11) this.d;
                int i25 = this.b;
                if (q38Var.o0.getCurrentBrush() instanceof y11) {
                    q38Var.C0 = true;
                }
                q38Var.s(y11Var2);
                c28 c28Var2 = q38Var.K0;
                int i26 = c28Var2.d + 1;
                c28Var2.a(i26);
                ul.N3(c28Var2.a[i26], i25);
                c28Var2.e = true;
                return;
            case 22:
                a48 a48Var = (a48) this.c;
                a48Var.e((zja) this.d, this.b, a48Var.h);
                a48Var.h = null;
                return;
            case 23:
                p pVar = (p) this.c;
                int i27 = this.b;
                Intent intent2 = (Intent) this.d;
                if (i27 == -1) {
                    Parcelable.Creator<k88> creator = k88.CREATOR;
                    byte[] byteArrayExtra = intent2.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                    k88 k88Var = (k88) (byteArrayExtra != null ? x6f.a(byteArrayExtra, creator) : null);
                    if (k88Var == null || (str = k88Var.h) == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject("paymentMethodData");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenizationData");
                        jSONObject2.getString(TeXSymbolParser.TYPE_ATTR);
                        String string = jSONObject2.getString("token");
                        if (pVar.L0 == null && pVar.N0 == null) {
                            ou9 a = c9f.a(string);
                            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) a.c, (String) a.b);
                            fe1 fe1Var = (fe1) a.d;
                            pVar.y0 = fe1Var.c() + " *" + fe1Var.d();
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
                        pVar.i0();
                    } catch (JSONException e5) {
                        if4.g(e5, true);
                    }
                } else if (i27 == 1) {
                    int i28 = q80.b;
                    Status status = intent2 != null ? (Status) intent2.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status") : null;
                    StringBuilder sb = new StringBuilder("android pay error ");
                    sb.append(status != null ? status.b : "");
                    if4.d(sb.toString());
                }
                pVar.N0(true, false);
                pVar.J0(false);
                FrameLayout frameLayout = pVar.Q;
                if (frameLayout != null) {
                    frameLayout.setClickable(true);
                    return;
                }
                return;
            case 24:
                rj8 rj8Var = (rj8) this.c;
                Uri uri = (Uri) this.d;
                int i29 = this.b;
                rj8Var.getClass();
                try {
                    File file = new File(uri.getPath());
                    int i30 = uic.t0;
                    Point point = ul.q;
                    ym ymVar = new ym(file, true, 0L, 0, null, null, null, 0L, i30, false, point.x, point.y, null, 0, true);
                    Bitmap q = ymVar.q(0L, false);
                    ymVar.u();
                    ul.e3(new ta5((Object) rj8Var, i29, (Object) q, (byte) 25));
                    return;
                } catch (Throwable th5) {
                    if4.g(th5, true);
                    ul.e3(new k58(rj8Var, (byte) 28));
                    return;
                }
            case 25:
                rj8 rj8Var2 = (rj8) this.c;
                int i31 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                if (i31 == rj8Var2.a) {
                    rj8Var2.setImageBitmap(bitmap);
                    rj8Var2.c = true;
                    rj8Var2.b = false;
                    return;
                }
                return;
            case 26:
                fp8 fp8Var = (fp8) this.c;
                om1 om1Var = (om1) this.d;
                int i32 = this.b;
                gw1 gw1Var = om1Var.b;
                int i33 = gw1.Md;
                gw1Var.Ta(i32);
                fp8Var.b(i32 == 1 || i32 == 13);
                return;
            case 27:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                String str5 = (String) this.d;
                int i34 = this.b;
                RectF rectF = ProfileActivity.s7;
                ul.g(str5);
                if (i34 == profileActivity.X2) {
                    h41.b0(profileActivity).i(fg6.M0(2131753706, null)).j();
                    return;
                } else {
                    h41.b0(profileActivity).i(fg6.M0(2131743789, null)).j();
                    return;
                }
            case 28:
                b();
                return;
            default:
                mna mnaVar = (mna) this.c;
                int i35 = this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                n4b n4bVar = mnaVar.e;
                if (i35 != -1) {
                    int i36 = tL_starGiftCollection.collection_id;
                    int i37 = n4bVar.a;
                    int f = n4bVar.f(i36);
                    if (f != -1) {
                        TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) n4bVar.e.remove(f);
                        n4bVar.h.remove(Integer.valueOf(tL_starGiftCollection2.collection_id));
                        TL_stars.deleteStarGiftCollection deletestargiftcollection = new TL_stars.deleteStarGiftCollection();
                        deletestargiftcollection.peer = qh7.s1(i37).j1(n4bVar.b);
                        deletestargiftcollection.collection_id = tL_starGiftCollection2.collection_id;
                        ConnectionsManager.getInstance(i37).sendRequest(deletestargiftcollection, null);
                    }
                    mnaVar.f(true);
                    sqc sqcVar = mnaVar.n;
                    if (i35 < n4bVar.d().size()) {
                        i35++;
                    }
                    sqcVar.e(-1, i35);
                    mnaVar.r();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ta5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ ta5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
