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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fa5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fa5(int i, int[] iArr, pk5 pk5Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = pk5Var;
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
        bm6 bm6Var;
        boolean z;
        SQLiteCursor queryFinalized;
        ah7 ah7Var;
        int i3;
        TLRPC.Peer peer;
        int i4;
        String str;
        boolean z2;
        ah7 ah7Var2;
        fa5 fa5Var = this;
        ah7 ah7Var3 = (ah7) fa5Var.c;
        TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) fa5Var.d;
        boolean z3 = true;
        try {
            i = 0;
            ah7Var3.getUserConfig().y(0, ah7Var3.getUserConfig().m(0) + messages_dialogs.dialogs.size());
            message = null;
            int i5 = 0;
            while (true) {
                j = 1000;
                if (i5 >= messages_dialogs.messages.size()) {
                    break;
                }
                TLRPC.Message message2 = messages_dialogs.messages.get(i5);
                if (e21.a) {
                    ve4.b("search migrate id " + message2.id + " date " + qf6.D0().y0().format(message2.date * 1000));
                }
                if (message == null || message2.date < message.date) {
                    message = message2;
                }
                i5++;
            }
            if (e21.a) {
                ve4.b("migrate step with id " + message.id + " date " + qf6.D0().y0().format(message.date * 1000));
            }
            if (messages_dialogs.dialogs.size() >= 100) {
                i2 = message.id;
            } else {
                if (e21.a) {
                    ve4.b("migrate stop due to not 100 dialogs");
                }
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    ah7Var3.getUserConfig().w(i6, ConnectionsManager.DEFAULT_DATACENTER_ID, ah7Var3.getUserConfig().L, ah7Var3.getUserConfig().M, ah7Var3.getUserConfig().N, ah7Var3.getUserConfig().O, ah7Var3.getUserConfig().P);
                    i6++;
                    j = j;
                }
                i2 = -1;
            }
            j2 = j;
            StringBuilder sb = new StringBuilder(messages_dialogs.dialogs.size() * 12);
            bm6Var = new bm6();
            for (int i8 = 0; i8 < messages_dialogs.dialogs.size(); i8++) {
                TLRPC.Dialog dialog = messages_dialogs.dialogs.get(i8);
                vh3.w(dialog);
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(dialog.id);
                bm6Var.k(dialog.id, dialog);
            }
            SQLiteDatabase sQLiteDatabase = ah7Var3.getMessagesStorage().b;
            Locale locale = Locale.US;
            try {
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT did, folder_id FROM dialogs WHERE did IN (" + sb.toString() + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    long longValue = queryFinalized2.longValue(0);
                    int intValue = queryFinalized2.intValue(1);
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) bm6Var.f(longValue);
                    if (dialog2 != null) {
                        if (dialog2.folder_id == intValue) {
                            messages_dialogs.dialogs.remove(dialog2);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= messages_dialogs.messages.size()) {
                                    break;
                                }
                                TLRPC.Message message3 = messages_dialogs.messages.get(i9);
                                if (u87.B0(message3) == longValue) {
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
                    bm6Var.l(longValue);
                }
                queryFinalized2.dispose();
                if (e21.a) {
                    ve4.b("migrate found missing dialogs " + messages_dialogs.dialogs.size());
                }
                queryFinalized = ah7Var3.getMessagesStorage().b.queryFinalized("SELECT min(date) FROM dialogs WHERE date != 0 AND did >> 32 NOT IN (536870912, 1073741824)", new Object[0]);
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
                    i4 = fa5Var.b;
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
                                ah7 ah7Var4 = ah7Var3;
                                try {
                                    ah7Var3.getUserConfig().w(i12, ah7Var3.getUserConfig().K, ah7Var3.getUserConfig().L, ah7Var3.getUserConfig().M, ah7Var3.getUserConfig().N, ah7Var4.getUserConfig().O, ah7Var4.getUserConfig().P);
                                    i11 = i12 + 1;
                                    ah7Var3 = ah7Var4;
                                    z3 = z;
                                } catch (Exception e3) {
                                    e = e3;
                                    ah7Var3 = ah7Var4;
                                    z3 = z;
                                    ve4.g(e, z3);
                                    pl.e3(new oe7(ah7Var3, (byte) 9));
                                    return;
                                }
                            }
                            z2 = z3;
                            ah7Var2 = ah7Var3;
                            if (e21.a) {
                                ve4.b("migrate stop due to reached loaded dialogs " + qf6.D0().y0().format(max * j2));
                            }
                            i2 = -1;
                        } else {
                            z2 = z3;
                            ah7Var2 = ah7Var3;
                        }
                        messages_dialogs.messages.remove(i10);
                        i10--;
                        long B0 = u87.B0(message4);
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) bm6Var.f(B0);
                        bm6Var.l(B0);
                        if (dialog3 != null) {
                            messages_dialogs.dialogs.remove(dialog3);
                        }
                    } else {
                        z2 = z3;
                        ah7Var2 = ah7Var3;
                    }
                    i10++;
                    fa5Var = this;
                    ah7Var3 = ah7Var2;
                    z3 = z2;
                    i = 0;
                }
                z = z3;
                ah7Var = ah7Var3;
                if (message != null && message.date < max && i4 != -1) {
                    int i13 = 0;
                    while (i13 < 2) {
                        int i14 = i13;
                        ah7Var.getUserConfig().w(i14, ah7Var.getUserConfig().K, ah7Var.getUserConfig().L, ah7Var.getUserConfig().M, ah7Var.getUserConfig().N, ah7Var.getUserConfig().O, ah7Var.getUserConfig().P);
                        i13 = i14 + 1;
                        str = str;
                    }
                    String str2 = str;
                    if (e21.a) {
                        ve4.b(str2 + qf6.D0().y0().format(max * j2));
                    }
                    i3 = -1;
                    queryFinalized.dispose();
                    ah7Var.getUserConfig().L = message.date;
                    peer = message.peer_id;
                    if (peer.channel_id == 0) {
                        ah7Var.getUserConfig().O = message.peer_id.channel_id;
                        ah7Var.getUserConfig().N = 0L;
                        ah7Var.getUserConfig().M = 0L;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat = messages_dialogs.chats.get(i15);
                            if (chat.id == ah7Var.getUserConfig().O) {
                                ah7Var.getUserConfig().P = chat.access_hash;
                                break;
                            }
                            i15++;
                        }
                    } else if (peer.chat_id != 0) {
                        ah7Var.getUserConfig().N = message.peer_id.chat_id;
                        ah7Var.getUserConfig().O = 0L;
                        ah7Var.getUserConfig().M = 0L;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat2 = messages_dialogs.chats.get(i16);
                            if (chat2.id == ah7Var.getUserConfig().N) {
                                ah7Var.getUserConfig().P = chat2.access_hash;
                                break;
                            }
                            i16++;
                        }
                    } else if (peer.user_id != 0) {
                        ah7Var.getUserConfig().M = message.peer_id.user_id;
                        ah7Var.getUserConfig().N = 0L;
                        ah7Var.getUserConfig().O = 0L;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= messages_dialogs.users.size()) {
                                break;
                            }
                            TLRPC.User user = messages_dialogs.users.get(i17);
                            if (user.id == ah7Var.getUserConfig().M) {
                                ah7Var.getUserConfig().P = user.access_hash;
                                break;
                            }
                            i17++;
                        }
                    }
                    ah7Var3 = ah7Var;
                    ah7Var3.U3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
                    return;
                }
            } else {
                z = true;
                ah7Var = ah7Var3;
            }
            ah7Var3.U3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
            return;
        } catch (Exception e4) {
            e = e4;
            z3 = z;
            ve4.g(e, z3);
            pl.e3(new oe7(ah7Var3, (byte) 9));
            return;
        }
        i3 = i2;
        queryFinalized.dispose();
        ah7Var.getUserConfig().L = message.date;
        peer = message.peer_id;
        if (peer.channel_id == 0) {
        }
        ah7Var3 = ah7Var;
    }

    private final void b() {
        gx8 gx8Var = (gx8) this.c;
        pd9 pd9Var = (pd9) this.d;
        int b = pd9Var.b();
        int i = this.b;
        if (b == i && gx8Var.e.V2 == i && pd9Var.f == 2) {
            gx8Var.t(pd9Var, i);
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
                fd5 fd5Var = (fd5) this.c;
                qd[] qdVarArr = (qd[]) this.d;
                int i2 = this.b;
                qd qdVar = qdVarArr[0];
                if (qdVar != null) {
                    qdVar.setOnCancelListener(new fu0(fd5Var, i2, (byte) 6));
                    qdVarArr[0].show();
                    return;
                }
                return;
            case 1:
                mh5 mh5Var = (mh5) this.c;
                int i3 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                c1a c1aVar = mh5Var.d;
                nh5 nh5Var = mh5Var.x;
                if (i3 == mh5Var.n) {
                    mh5Var.h = false;
                    TLRPC.Chat chat = nh5Var.L1;
                    t8b t8bVar = nh5Var.p1;
                    if (!oe2.T(chat)) {
                        bm6 bm6Var = c1aVar.h;
                        ArrayList arrayList2 = c1aVar.g;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        int size = arrayList.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            TLObject tLObject = (TLObject) arrayList.get(i4);
                            if (tLObject instanceof TLRPC.ChatParticipant) {
                                bm6Var.k(((TLRPC.ChatParticipant) tLObject).user_id, tLObject);
                            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                                bm6Var.k(u87.C1(((TLRPC.ChannelParticipant) tLObject).peer), tLObject);
                            }
                        }
                        c1aVar.i();
                    }
                    int i5 = mh5Var.f - 1;
                    boolean z = t8bVar.getVisibility() == 0;
                    mh5Var.f();
                    if (mh5Var.f > i5) {
                        nh5Var.E0(i5);
                    }
                    if (mh5Var.h || c1aVar.e() || !nh5Var.j1.W0()) {
                        return;
                    }
                    t8bVar.e(false, z);
                    return;
                }
                return;
            case 2:
                zi5 zi5Var = (zi5) this.c;
                int i6 = this.b;
                String str2 = (String) this.d;
                ArrayList arrayList3 = zi5Var.R;
                int i7 = zi5Var.Q;
                if (i6 == zi5Var.W) {
                    String str3 = (zi5Var.e0[0] ? "$" : "#") + zi5Var.b0;
                    lbb lbbVar = zi5Var.T;
                    if (lbbVar == null || !TextUtils.equals(lbbVar.C, str3)) {
                        zi5Var.T = new lbb(i7, null, str3);
                    }
                    if (zi5Var.T.i.size() <= 0) {
                        zi5Var.T.p(4, true);
                    }
                    zi5Var.S = true;
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    zi5Var.b0 = str2;
                    tL_channels_searchPosts.hashtag = str2;
                    tL_channels_searchPosts.limit = 10;
                    if (arrayList3.isEmpty()) {
                        tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        u87 u87Var = (u87) a10.g(1, arrayList3);
                        tL_channels_searchPosts.offset_rate = zi5Var.c0;
                        tL_channels_searchPosts.offset_peer = ah7.s1(i7).m1(u87Var.k.peer_id);
                    }
                    zi5Var.X = ConnectionsManager.getInstance(i7).sendRequest(tL_channels_searchPosts, new mf7((Object) zi5Var, i6, (Object) str3, (byte) 8));
                    return;
                }
                return;
            case 3:
                u26 u26Var = (u26) this.c;
                t11 t11Var = (t11) this.d;
                int i8 = this.b;
                if (u26Var.Q0.getCurrentBrush() instanceof t11) {
                    u26Var.e1 = true;
                }
                u26Var.s(t11Var);
                o08 o08Var = u26Var.n1;
                int i9 = o08Var.d + 1;
                o08Var.a(i9);
                pl.N3(o08Var.a[i9], i8);
                o08Var.e = true;
                return;
            case 4:
                int i10 = this.b;
                int[] iArr = (int[]) this.c;
                pk5 pk5Var = (pk5) this.d;
                String str4 = LaunchActivity.C1;
                ConnectionsManager.getInstance(i10).cancelRequest(iArr[0], true);
                if (pk5Var != null) {
                    pk5Var.run();
                    return;
                }
                return;
            case 5:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i11 = this.b;
                ac6 ac6Var = (ac6) this.d;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    cc6 cc6Var = (cc6) it.next();
                    if (!cc6Var.d) {
                        if (i11 != -1) {
                            cc6Var.b.b(i11);
                        }
                        cc6Var.c = true;
                        ac6Var.invoke(cc6Var.a);
                    }
                }
                return;
            case 6:
                iw6 iw6Var = (iw6) this.c;
                int i12 = this.b;
                qic qicVar = (qic) this.d;
                ArrayList arrayList4 = new ArrayList();
                try {
                    sQLiteCursor = iw6Var.getMessagesStorage().b.queryFinalized("SELECT data, date, hash FROM stickers_v2 WHERE id = " + (i12 + 1), new Object[0]);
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
                        j = iw6.s(arrayList4);
                    }
                } catch (Throwable th) {
                    try {
                        ve4.g(th, true);
                        break;
                    } finally {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                    }
                }
                sQLiteCursor.dispose();
                iw6Var.B1(i12, arrayList4, true, i, j, new zs3(qicVar, arrayList4, (byte) 1));
                return;
            case 7:
                iw6 iw6Var2 = (iw6) this.c;
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = (TLRPC.TL_help_premiumPromo) this.d;
                int i14 = this.b;
                try {
                    if (tL_help_premiumPromo != null) {
                        iw6Var2.getMessagesStorage().b.executeFast("DELETE FROM premium_promo").stepThis().dispose();
                        SQLitePreparedStatement executeFast = iw6Var2.getMessagesStorage().b.executeFast("REPLACE INTO premium_promo VALUES(?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_help_premiumPromo.getObjectSize());
                        tL_help_premiumPromo.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i14);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = iw6Var2.getMessagesStorage().b.executeFast("UPDATE premium_promo SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i14);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 8:
                cw6 cw6Var = (cw6) this.c;
                cw6 cw6Var2 = (cw6) this.d;
                int i15 = this.b;
                SparseArray sparseArray = cw6Var.w.getMessagesStorage().h;
                ArrayList arrayList5 = (ArrayList) sparseArray.get(i15);
                if (arrayList5 != null) {
                    arrayList5.remove(cw6Var2);
                    if (arrayList5.isEmpty()) {
                        sparseArray.remove(i15);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                qq1 qq1Var = (qq1) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i16 = this.b;
                if (tLObject2 instanceof TLRPC.User) {
                    qq1Var.a = (TLRPC.User) tLObject2;
                    ah7.s1(i16).j4(qq1Var.a, false, false);
                }
                mn4 mn4Var = qq1Var.c;
                oa6 oa6Var = qq1Var.b;
                qq1Var.setEnabled(qq1Var.a != null);
                TLRPC.User user = qq1Var.a;
                if (user != null) {
                    oa6Var.setText(pl.P2(qf6.a0(null, null, 2131748342, mhc.r(user)), -1, 2, new wt((Object) qq1Var, user.id, (byte) 20), null));
                }
                oa6Var.animate().alpha(1.0f).setDuration(220L).start();
                mn4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ai4(mn4Var)).start();
                return;
            case 10:
                ah7 ah7Var = (ah7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i17 = this.b;
                if (tLObject3 != null) {
                    ah7Var.m2--;
                    TLRPC.TL_peerNotifySettings tL_peerNotifySettings = (TLRPC.TL_peerNotifySettings) tLObject3;
                    SharedPreferences.Editor edit = ah7Var.Z3.edit();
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
                    ah7Var.getNotificationsController().h0.a(tL_peerNotifySettings.android_sound, edit, 0L, 0L, i17);
                    edit.apply();
                    if (ah7Var.m2 == 0) {
                        ah7Var.getUserConfig().T = true;
                        ah7Var.getUserConfig().u(false);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                a();
                return;
            case 12:
                ah7 ah7Var2 = (ah7) this.c;
                int i19 = this.b;
                e eVar = (e) this.d;
                ah7Var2.getConnectionsManager().cancelRequest(i19, true);
                eVar.setVisibleDialog(null);
                return;
            case 13:
                jg7 jg7Var = (jg7) this.c;
                int i20 = this.b;
                HashMap hashMap = (HashMap) this.d;
                ArrayList arrayList6 = jg7Var.b;
                arrayList6.clear();
                jg7Var.f = -1;
                jg7Var.g = -1;
                for (int i21 = 0; i21 < i20; i21++) {
                    arrayList6.add(null);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    arrayList6.set(((Integer) entry.getKey()).intValue(), (TLRPC.Photo) entry.getValue());
                }
                jg7Var.h.getNotificationCenter().k(es7.f3, jg7Var);
                jg7Var.a(0, 80);
                return;
            case 14:
                ((pj7) this.c).getNotificationCenter().k(es7.r1, (Long) this.d, Integer.valueOf(this.b), Boolean.TRUE);
                return;
            case 15:
                pj7 pj7Var = (pj7) this.c;
                int i22 = this.b;
                h71 h71Var = (h71) this.d;
                kj7 kj7Var = new kj7();
                try {
                    try {
                        SQLiteCursor queryFinalized = pj7Var.b.queryFinalized("SELECT offset_pos, read_pos, updated_at FROM news_feed_state WHERE feed_type = " + i22, new Object[0]);
                        try {
                            if (queryFinalized.next()) {
                                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    kj7Var.d = TL_feed.FeedPosition.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    byteBufferValue2.reuse();
                                }
                                NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(1);
                                if (byteBufferValue3 != null) {
                                    kj7Var.e = TL_feed.FeedPosition.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                    byteBufferValue3.reuse();
                                }
                                queryFinalized.longValue(2);
                            }
                            queryFinalized.dispose();
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            SQLiteCursor queryFinalized2 = pj7Var.b.queryFinalized("SELECT data FROM news_feed_messages WHERE feed_type = " + i22 + " ORDER BY pos ASC", new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    NativeByteBuffer byteBufferValue4 = queryFinalized2.byteBufferValue(0);
                                    if (byteBufferValue4 != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                        byteBufferValue4.reuse();
                                        if (TLdeserialize != null && !(TLdeserialize instanceof TLRPC.TL_messageEmpty) && TLdeserialize.peer_id != null) {
                                            kj7Var.a.add(TLdeserialize);
                                            pj7.b(TLdeserialize.peer_id, arrayList7, arrayList8);
                                            pj7.d(TLdeserialize, arrayList7, arrayList8, null);
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLiteCursor3 = queryFinalized2;
                                    pj7Var.p(e, true);
                                    pl.e3(new hd7(h71Var, kj7Var, (byte) 24));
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
                                pj7Var.R(TextUtils.join(",", arrayList8), kj7Var.c);
                            }
                            if (!arrayList7.isEmpty()) {
                                pj7Var.m0(arrayList7, kj7Var.b, false);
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
                pl.e3(new hd7(h71Var, kj7Var, (byte) 24));
                return;
            case 16:
                ((NativeInstance) this.c).lambda$onEmitJoinPayload$3(this.b, (String) this.d);
                return;
            case 17:
                ((es7) this.c).k(this.b, (Object[]) this.d);
                return;
            case 18:
                fu7 fu7Var = (fu7) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i23 = this.b;
                fu7Var.w.addAll(0, arrayList9);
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
                jy7 jy7Var = (jy7) this.c;
                l65 l65Var = (l65) this.d;
                int i24 = this.b;
                jy7Var.run();
                pl.e3(new mn0(pl.U2(qf6.a0(null, null, 2131749520, gy7.m(l65Var.b), qf6.x(i24, true))), c == true ? 1 : 0));
                return;
            case 20:
                OpusDred.lambda$download$7((TLObject) this.c, (TLRPC.TL_error) this.d, this.b);
                return;
            case 21:
                c28 c28Var = (c28) this.c;
                t11 t11Var2 = (t11) this.d;
                int i25 = this.b;
                if (c28Var.I0.getCurrentBrush() instanceof t11) {
                    c28Var.W0 = true;
                }
                c28Var.s(t11Var2);
                o08 o08Var2 = c28Var.e1;
                int i26 = o08Var2.d + 1;
                o08Var2.a(i26);
                pl.N3(o08Var2.a[i26], i25);
                o08Var2.e = true;
                return;
            case 22:
                m28 m28Var = (m28) this.c;
                m28Var.e((hia) this.d, this.b, m28Var.h);
                m28Var.h = null;
                return;
            case 23:
                p pVar = (p) this.c;
                int i27 = this.b;
                Intent intent2 = (Intent) this.d;
                if (i27 == -1) {
                    Parcelable.Creator<u68> creator = u68.CREATOR;
                    byte[] byteArrayExtra = intent2.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                    u68 u68Var = (u68) (byteArrayExtra != null ? y4f.a(byteArrayExtra, creator) : null);
                    if (u68Var == null || (str = u68Var.h) == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject("paymentMethodData");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenizationData");
                        jSONObject2.getString(TeXSymbolParser.TYPE_ATTR);
                        String string = jSONObject2.getString("token");
                        if (pVar.L0 == null && pVar.N0 == null) {
                            ys9 a = d7f.a(string);
                            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) a.c, (String) a.b);
                            ae1 ae1Var = (ae1) a.d;
                            pVar.y0 = ae1Var.c() + " *" + ae1Var.d();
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
                        ve4.g(e5, true);
                    }
                } else if (i27 == 1) {
                    int i28 = l80.b;
                    Status status = intent2 != null ? (Status) intent2.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status") : null;
                    StringBuilder sb = new StringBuilder("android pay error ");
                    sb.append(status != null ? status.b : "");
                    ve4.d(sb.toString());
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
                ci8 ci8Var = (ci8) this.c;
                Uri uri = (Uri) this.d;
                int i29 = this.b;
                ci8Var.getClass();
                try {
                    File file = new File(uri.getPath());
                    int i30 = ygc.t0;
                    Point point = pl.q;
                    tm tmVar = new tm(file, true, 0L, 0, null, null, null, 0L, i30, false, point.x, point.y, null, 0, true);
                    Bitmap q = tmVar.q(0L, false);
                    tmVar.u();
                    pl.e3(new fa5((Object) ci8Var, i29, (Object) q, (byte) 25));
                    return;
                } catch (Throwable th5) {
                    ve4.g(th5, true);
                    pl.e3(new v58(ci8Var, (byte) 23));
                    return;
                }
            case 25:
                ci8 ci8Var2 = (ci8) this.c;
                int i31 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                if (i31 == ci8Var2.a) {
                    ci8Var2.setImageBitmap(bitmap);
                    ci8Var2.c = true;
                    ci8Var2.b = false;
                    return;
                }
                return;
            case 26:
                pn8 pn8Var = (pn8) this.c;
                im1 im1Var = (im1) this.d;
                int i32 = this.b;
                cw1 cw1Var = im1Var.b;
                int i33 = cw1.Hd;
                cw1Var.Ta(i32);
                pn8Var.b(i32 == 1 || i32 == 13);
                return;
            case 27:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                String str5 = (String) this.d;
                int i34 = this.b;
                RectF rectF = ProfileActivity.a7;
                pl.g(str5);
                if (i34 == profileActivity.X2) {
                    c41.b0(profileActivity).i(qf6.M0(2131753706, null)).j();
                    return;
                } else {
                    c41.b0(profileActivity).i(qf6.M0(2131743830, null)).j();
                    return;
                }
            case 28:
                b();
                return;
            default:
                sla slaVar = (sla) this.c;
                int i35 = this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                s2b s2bVar = slaVar.e;
                if (i35 != -1) {
                    int i36 = tL_starGiftCollection.collection_id;
                    int i37 = s2bVar.a;
                    int f = s2bVar.f(i36);
                    if (f != -1) {
                        TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) s2bVar.e.remove(f);
                        s2bVar.h.remove(Integer.valueOf(tL_starGiftCollection2.collection_id));
                        TL_stars.deleteStarGiftCollection deletestargiftcollection = new TL_stars.deleteStarGiftCollection();
                        deletestargiftcollection.peer = ah7.s1(i37).j1(s2bVar.b);
                        deletestargiftcollection.collection_id = tL_starGiftCollection2.collection_id;
                        ConnectionsManager.getInstance(i37).sendRequest(deletestargiftcollection, null);
                    }
                    slaVar.f(true);
                    voc vocVar = slaVar.n;
                    if (i35 < s2bVar.d().size()) {
                        i35++;
                    }
                    vocVar.e(-1, i35);
                    slaVar.q();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ fa5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ fa5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
