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
import java.util.AbstractMap;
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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tc5(int i, int[] iArr, pj5 pj5Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = pj5Var;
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
        ro6 ro6Var;
        boolean z;
        SQLiteCursor queryFinalized;
        ij7 ij7Var;
        int i3;
        TLRPC.Peer peer;
        int i4;
        String str;
        boolean z2;
        ij7 ij7Var2;
        tc5 tc5Var = this;
        ij7 ij7Var3 = (ij7) tc5Var.c;
        TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) tc5Var.d;
        boolean z3 = true;
        try {
            i = 0;
            ij7Var3.getUserConfig().y(0, ij7Var3.getUserConfig().m(0) + messages_dialogs.dialogs.size());
            message = null;
            int i5 = 0;
            while (true) {
                j = 1000;
                if (i5 >= messages_dialogs.messages.size()) {
                    break;
                }
                TLRPC.Message message2 = messages_dialogs.messages.get(i5);
                if (o21.a) {
                    zf4.b("search migrate id " + message2.id + " date " + fi6.D0().y0().format(message2.date * 1000));
                }
                if (message == null || message2.date < message.date) {
                    message = message2;
                }
                i5++;
            }
            if (o21.a) {
                zf4.b("migrate step with id " + message.id + " date " + fi6.D0().y0().format(message.date * 1000));
            }
            if (messages_dialogs.dialogs.size() >= 100) {
                i2 = message.id;
            } else {
                if (o21.a) {
                    zf4.b("migrate stop due to not 100 dialogs");
                }
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    ij7Var3.getUserConfig().w(i6, ConnectionsManager.DEFAULT_DATACENTER_ID, ij7Var3.getUserConfig().L, ij7Var3.getUserConfig().M, ij7Var3.getUserConfig().N, ij7Var3.getUserConfig().O, ij7Var3.getUserConfig().P);
                    i6++;
                    j = j;
                }
                i2 = -1;
            }
            j2 = j;
            StringBuilder sb = new StringBuilder(messages_dialogs.dialogs.size() * 12);
            ro6Var = new ro6();
            for (int i8 = 0; i8 < messages_dialogs.dialogs.size(); i8++) {
                TLRPC.Dialog dialog = messages_dialogs.dialogs.get(i8);
                ri3.w(dialog);
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(dialog.id);
                ro6Var.k(dialog.id, dialog);
            }
            SQLiteDatabase sQLiteDatabase = ij7Var3.getMessagesStorage().b;
            Locale locale = Locale.US;
            try {
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT did, folder_id FROM dialogs WHERE did IN (" + sb.toString() + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    long longValue = queryFinalized2.longValue(0);
                    int intValue = queryFinalized2.intValue(1);
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) ro6Var.f(longValue);
                    if (dialog2 != null) {
                        if (dialog2.folder_id == intValue) {
                            messages_dialogs.dialogs.remove(dialog2);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= messages_dialogs.messages.size()) {
                                    break;
                                }
                                TLRPC.Message message3 = messages_dialogs.messages.get(i9);
                                if (xa7.B0(message3) == longValue) {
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
                    ro6Var.l(longValue);
                }
                queryFinalized2.dispose();
                if (o21.a) {
                    zf4.b("migrate found missing dialogs " + messages_dialogs.dialogs.size());
                }
                queryFinalized = ij7Var3.getMessagesStorage().b.queryFinalized("SELECT min(date) FROM dialogs WHERE date != 0 AND did >> 32 NOT IN (536870912, 1073741824)", new Object[0]);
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
                    i4 = tc5Var.b;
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
                                ij7 ij7Var4 = ij7Var3;
                                try {
                                    ij7Var3.getUserConfig().w(i12, ij7Var3.getUserConfig().K, ij7Var3.getUserConfig().L, ij7Var3.getUserConfig().M, ij7Var3.getUserConfig().N, ij7Var4.getUserConfig().O, ij7Var4.getUserConfig().P);
                                    i11 = i12 + 1;
                                    ij7Var3 = ij7Var4;
                                    z3 = z;
                                } catch (Exception e3) {
                                    e = e3;
                                    ij7Var3 = ij7Var4;
                                    z3 = z;
                                    zf4.g(e, z3);
                                    bm.f3(new ug7(ij7Var3, (byte) 10));
                                    return;
                                }
                            }
                            z2 = z3;
                            ij7Var2 = ij7Var3;
                            if (o21.a) {
                                zf4.b("migrate stop due to reached loaded dialogs " + fi6.D0().y0().format(max * j2));
                            }
                            i2 = -1;
                        } else {
                            z2 = z3;
                            ij7Var2 = ij7Var3;
                        }
                        messages_dialogs.messages.remove(i10);
                        i10--;
                        long B0 = xa7.B0(message4);
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) ro6Var.f(B0);
                        ro6Var.l(B0);
                        if (dialog3 != null) {
                            messages_dialogs.dialogs.remove(dialog3);
                        }
                    } else {
                        z2 = z3;
                        ij7Var2 = ij7Var3;
                    }
                    i10++;
                    tc5Var = this;
                    ij7Var3 = ij7Var2;
                    z3 = z2;
                    i = 0;
                }
                z = z3;
                ij7Var = ij7Var3;
                if (message != null && message.date < max && i4 != -1) {
                    int i13 = 0;
                    while (i13 < 2) {
                        int i14 = i13;
                        ij7Var.getUserConfig().w(i14, ij7Var.getUserConfig().K, ij7Var.getUserConfig().L, ij7Var.getUserConfig().M, ij7Var.getUserConfig().N, ij7Var.getUserConfig().O, ij7Var.getUserConfig().P);
                        i13 = i14 + 1;
                        str = str;
                    }
                    String str2 = str;
                    if (o21.a) {
                        zf4.b(str2 + fi6.D0().y0().format(max * j2));
                    }
                    i3 = -1;
                    queryFinalized.dispose();
                    ij7Var.getUserConfig().L = message.date;
                    peer = message.peer_id;
                    if (peer.channel_id == 0) {
                        ij7Var.getUserConfig().O = message.peer_id.channel_id;
                        ij7Var.getUserConfig().N = 0L;
                        ij7Var.getUserConfig().M = 0L;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat = messages_dialogs.chats.get(i15);
                            if (chat.id == ij7Var.getUserConfig().O) {
                                ij7Var.getUserConfig().P = chat.access_hash;
                                break;
                            }
                            i15++;
                        }
                    } else if (peer.chat_id != 0) {
                        ij7Var.getUserConfig().N = message.peer_id.chat_id;
                        ij7Var.getUserConfig().O = 0L;
                        ij7Var.getUserConfig().M = 0L;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat2 = messages_dialogs.chats.get(i16);
                            if (chat2.id == ij7Var.getUserConfig().N) {
                                ij7Var.getUserConfig().P = chat2.access_hash;
                                break;
                            }
                            i16++;
                        }
                    } else if (peer.user_id != 0) {
                        ij7Var.getUserConfig().M = message.peer_id.user_id;
                        ij7Var.getUserConfig().N = 0L;
                        ij7Var.getUserConfig().O = 0L;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= messages_dialogs.users.size()) {
                                break;
                            }
                            TLRPC.User user = messages_dialogs.users.get(i17);
                            if (user.id == ij7Var.getUserConfig().M) {
                                ij7Var.getUserConfig().P = user.access_hash;
                                break;
                            }
                            i17++;
                        }
                    }
                    ij7Var3 = ij7Var;
                    ij7Var3.U3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
                    return;
                }
            } else {
                z = true;
                ij7Var = ij7Var3;
            }
            ij7Var3.U3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
            return;
        } catch (Exception e4) {
            e = e4;
            z3 = z;
            zf4.g(e, z3);
            bm.f3(new ug7(ij7Var3, (byte) 10));
            return;
        }
        i3 = i2;
        queryFinalized.dispose();
        ij7Var.getUserConfig().L = message.date;
        peer = message.peer_id;
        if (peer.channel_id == 0) {
        }
        ij7Var3 = ij7Var;
    }

    private final void b() {
        ar8 ar8Var = (ar8) this.c;
        gw1 gw1Var = ((pm1) this.d).b;
        int i = gw1.Pd;
        int i2 = this.b;
        gw1Var.Qa(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        ar8Var.b(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:286:0x06a5, code lost:
    
        if (r9 == null) goto L233;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        byte b = 27;
        long j = 0;
        byte b2 = 2;
        SQLiteCursor sQLiteCursor = null;
        r9 = null;
        SQLiteCursor sQLiteCursor2 = null;
        int i = 0;
        char c = 1;
        switch (this.a) {
            case 0:
                sf5 sf5Var = (sf5) this.c;
                de[] deVarArr = (de[]) this.d;
                int i2 = this.b;
                de deVar = deVarArr[0];
                if (deVar != null) {
                    deVar.setOnCancelListener(new pu0(sf5Var, i2, (byte) 6));
                    deVarArr[0].show();
                    return;
                }
                return;
            case 1:
                yj5 yj5Var = (yj5) this.c;
                int i3 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                m4a m4aVar = yj5Var.d;
                zj5 zj5Var = yj5Var.x;
                if (i3 == yj5Var.n) {
                    yj5Var.h = false;
                    TLRPC.Chat chat = zj5Var.L1;
                    tcb tcbVar = zj5Var.p1;
                    if (!bf2.T(chat)) {
                        ro6 ro6Var = m4aVar.h;
                        ArrayList arrayList2 = m4aVar.g;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        int size = arrayList.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            TLObject tLObject = (TLObject) arrayList.get(i4);
                            if (tLObject instanceof TLRPC.ChatParticipant) {
                                ro6Var.k(((TLRPC.ChatParticipant) tLObject).user_id, tLObject);
                            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                                ro6Var.k(xa7.C1(((TLRPC.ChannelParticipant) tLObject).peer), tLObject);
                            }
                        }
                        m4aVar.i();
                    }
                    int i5 = yj5Var.f - 1;
                    boolean z = tcbVar.getVisibility() == 0;
                    yj5Var.f();
                    if (yj5Var.f > i5) {
                        zj5Var.E0(i5);
                    }
                    if (yj5Var.h || m4aVar.e() || !zj5Var.j1.Y0()) {
                        return;
                    }
                    tcbVar.e(false, z);
                    return;
                }
                return;
            case 2:
                ll5 ll5Var = (ll5) this.c;
                int i6 = this.b;
                String str2 = (String) this.d;
                ArrayList arrayList3 = ll5Var.R;
                int i7 = ll5Var.Q;
                if (i6 == ll5Var.W) {
                    String str3 = (ll5Var.e0[0] ? "$" : "#") + ll5Var.b0;
                    mfb mfbVar = ll5Var.T;
                    if (mfbVar == null || !TextUtils.equals(mfbVar.C, str3)) {
                        ll5Var.T = new mfb(i7, null, str3);
                    }
                    if (ll5Var.T.i.size() <= 0) {
                        ll5Var.T.p(4, true);
                    }
                    ll5Var.S = true;
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    ll5Var.b0 = str2;
                    tL_channels_searchPosts.hashtag = str2;
                    tL_channels_searchPosts.limit = 10;
                    if (arrayList3.isEmpty()) {
                        tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        xa7 xa7Var = (xa7) o40.h(1, arrayList3);
                        tL_channels_searchPosts.offset_rate = ll5Var.c0;
                        tL_channels_searchPosts.offset_peer = ij7.s1(i7).m1(xa7Var.k.peer_id);
                    }
                    ll5Var.X = ConnectionsManager.getInstance(i7).sendRequest(tL_channels_searchPosts, new th7((Object) ll5Var, i6, (Object) str3, (byte) 8));
                    return;
                }
                return;
            case 3:
                h56 h56Var = (h56) this.c;
                d21 d21Var = (d21) this.d;
                int i8 = this.b;
                if (h56Var.x0.getCurrentBrush() instanceof d21) {
                    h56Var.L0 = true;
                }
                h56Var.s(d21Var);
                z38 z38Var = h56Var.U0;
                int i9 = z38Var.d + 1;
                z38Var.a(i9);
                bm.O3(z38Var.a[i9], i8);
                z38Var.e = true;
                return;
            case 4:
                int i10 = this.b;
                int[] iArr = (int[]) this.c;
                pj5 pj5Var = (pj5) this.d;
                String str4 = LaunchActivity.D1;
                ConnectionsManager.getInstance(i10).cancelRequest(iArr[0], true);
                if (pj5Var != null) {
                    pj5Var.run();
                    return;
                }
                return;
            case 5:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i11 = this.b;
                pe6 pe6Var = (pe6) this.d;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    re6 re6Var = (re6) it.next();
                    if (!re6Var.d) {
                        if (i11 != -1) {
                            re6Var.b.b(i11);
                        }
                        re6Var.c = true;
                        pe6Var.invoke(re6Var.a);
                    }
                }
                return;
            case 6:
                my6 my6Var = (my6) this.c;
                int i12 = this.b;
                qmc qmcVar = (qmc) this.d;
                ArrayList arrayList4 = new ArrayList();
                try {
                    sQLiteCursor = my6Var.getMessagesStorage().b.queryFinalized("SELECT data, date, hash FROM stickers_v2 WHERE id = " + (i12 + 1), new Object[0]);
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
                        j = my6.s(arrayList4);
                    }
                } catch (Throwable th) {
                    try {
                        zf4.g(th, true);
                        break;
                    } finally {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                    }
                }
                sQLiteCursor.dispose();
                my6Var.B1(i12, arrayList4, true, i, j, new ut3(qmcVar, arrayList4, (byte) 1));
                return;
            case 7:
                my6 my6Var2 = (my6) this.c;
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = (TLRPC.TL_help_premiumPromo) this.d;
                int i14 = this.b;
                try {
                    if (tL_help_premiumPromo != null) {
                        my6Var2.getMessagesStorage().b.executeFast("DELETE FROM premium_promo").stepThis().dispose();
                        SQLitePreparedStatement executeFast = my6Var2.getMessagesStorage().b.executeFast("REPLACE INTO premium_promo VALUES(?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_help_premiumPromo.getObjectSize());
                        tL_help_premiumPromo.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i14);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = my6Var2.getMessagesStorage().b.executeFast("UPDATE premium_promo SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i14);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 8:
                gy6 gy6Var = (gy6) this.c;
                gy6 gy6Var2 = (gy6) this.d;
                int i15 = this.b;
                SparseArray sparseArray = gy6Var.w.getMessagesStorage().h;
                ArrayList arrayList5 = (ArrayList) sparseArray.get(i15);
                if (arrayList5 != null) {
                    arrayList5.remove(gy6Var2);
                    if (arrayList5.isEmpty()) {
                        sparseArray.remove(i15);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                wq1 wq1Var = (wq1) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i16 = this.b;
                if (tLObject2 instanceof TLRPC.User) {
                    wq1Var.a = (TLRPC.User) tLObject2;
                    ij7.s1(i16).j4(wq1Var.a, false, false);
                }
                oo4 oo4Var = wq1Var.c;
                dd6 dd6Var = wq1Var.b;
                wq1Var.setEnabled(wq1Var.a != null);
                TLRPC.User user = wq1Var.a;
                if (user != null) {
                    dd6Var.setText(bm.Q2(fi6.a0(null, null, 2131748317, klc.r(user)), -1, 2, new hu((Object) wq1Var, user.id, (byte) 20), null));
                }
                dd6Var.animate().alpha(1.0f).setDuration(220L).start();
                oo4Var.animate().alpha(0.0f).setDuration(220L).setListener(new dj4(oo4Var)).start();
                return;
            case 10:
                ij7 ij7Var = (ij7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i17 = this.b;
                if (tLObject3 != null) {
                    ij7Var.m2--;
                    TLRPC.TL_peerNotifySettings tL_peerNotifySettings = (TLRPC.TL_peerNotifySettings) tLObject3;
                    SharedPreferences.Editor edit = ij7Var.Z3.edit();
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
                    ij7Var.getNotificationsController().h0.a(tL_peerNotifySettings.android_sound, edit, 0L, 0L, i17);
                    edit.apply();
                    if (ij7Var.m2 == 0) {
                        ij7Var.getUserConfig().T = true;
                        ij7Var.getUserConfig().u(false);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                a();
                return;
            case 12:
                ij7 ij7Var2 = (ij7) this.c;
                int i19 = this.b;
                e eVar = (e) this.d;
                ij7Var2.getConnectionsManager().cancelRequest(i19, true);
                eVar.setVisibleDialog(null);
                return;
            case 13:
                qi7 qi7Var = (qi7) this.c;
                int i20 = this.b;
                HashMap hashMap = (HashMap) this.d;
                ArrayList arrayList6 = qi7Var.b;
                arrayList6.clear();
                qi7Var.f = -1;
                qi7Var.g = -1;
                for (int i21 = 0; i21 < i20; i21++) {
                    arrayList6.add(null);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    arrayList6.set(((Integer) entry.getKey()).intValue(), (TLRPC.Photo) entry.getValue());
                }
                qi7Var.h.getNotificationCenter().k(ov7.h3, qi7Var);
                qi7Var.a(0, 80);
                return;
            case 14:
                ((wl7) this.c).getNotificationCenter().k(ov7.t1, (Long) this.d, Integer.valueOf(this.b), Boolean.TRUE);
                return;
            case 15:
                wl7 wl7Var = (wl7) this.c;
                int i22 = this.b;
                sr0 sr0Var = (sr0) this.d;
                rl7 rl7Var = new rl7();
                try {
                    try {
                        SQLiteCursor queryFinalized = wl7Var.b.queryFinalized("SELECT offset_pos, read_pos, updated_at FROM news_feed_state WHERE feed_type = " + i22, new Object[0]);
                        try {
                            if (queryFinalized.next()) {
                                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    rl7Var.d = TL_feed.FeedPosition.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    byteBufferValue2.reuse();
                                }
                                NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(1);
                                if (byteBufferValue3 != null) {
                                    rl7Var.e = TL_feed.FeedPosition.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                    byteBufferValue3.reuse();
                                }
                                queryFinalized.longValue(2);
                            }
                            queryFinalized.dispose();
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            SQLiteCursor queryFinalized2 = wl7Var.b.queryFinalized("SELECT data FROM news_feed_messages WHERE feed_type = " + i22 + " ORDER BY pos ASC", new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    NativeByteBuffer byteBufferValue4 = queryFinalized2.byteBufferValue(0);
                                    if (byteBufferValue4 != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                        byteBufferValue4.reuse();
                                        if (TLdeserialize != null && !(TLdeserialize instanceof TLRPC.TL_messageEmpty) && TLdeserialize.peer_id != null) {
                                            rl7Var.a.add(TLdeserialize);
                                            wl7.b(TLdeserialize.peer_id, arrayList7, arrayList8);
                                            wl7.d(TLdeserialize, arrayList7, arrayList8, null);
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLiteCursor2 = queryFinalized2;
                                    wl7Var.p(e, true);
                                    bm.f3(new xe7(sr0Var, rl7Var, b));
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
                                wl7Var.R(TextUtils.join(",", arrayList8), rl7Var.c);
                            }
                            if (!arrayList7.isEmpty()) {
                                wl7Var.m0(arrayList7, rl7Var.b, false);
                            }
                        } catch (Exception e3) {
                            e = e3;
                            sQLiteCursor2 = queryFinalized;
                        } catch (Throwable th3) {
                            th = th3;
                            sQLiteCursor2 = queryFinalized;
                        }
                    } catch (Exception e4) {
                        e = e4;
                    }
                    bm.f3(new xe7(sr0Var, rl7Var, b));
                    return;
                } catch (Throwable th4) {
                    th = th4;
                }
                break;
            case 16:
                ((NativeInstance) this.c).lambda$onEmitJoinPayload$3(this.b, (String) this.d);
                return;
            case 17:
                rl7 rl7Var2 = (rl7) this.c;
                int i23 = this.b;
                tl4 tl4Var = (tl4) this.d;
                HashMap hashMap2 = new HashMap();
                HashMap hashMap3 = new HashMap();
                ArrayList arrayList9 = rl7Var2.b;
                ArrayList arrayList10 = rl7Var2.a;
                int size2 = arrayList9.size();
                int i24 = 0;
                while (i24 < size2) {
                    Object obj = arrayList9.get(i24);
                    i24++;
                    TLRPC.User user2 = (TLRPC.User) obj;
                    hashMap2.put(Long.valueOf(user2.id), user2);
                }
                ArrayList arrayList11 = rl7Var2.c;
                int size3 = arrayList11.size();
                int i25 = 0;
                while (i25 < size3) {
                    Object obj2 = arrayList11.get(i25);
                    i25++;
                    TLRPC.Chat chat2 = (TLRPC.Chat) obj2;
                    hashMap3.put(Long.valueOf(chat2.id), chat2);
                }
                ArrayList arrayList12 = new ArrayList(arrayList10.size());
                int size4 = arrayList10.size();
                while (i < size4) {
                    Object obj3 = arrayList10.get(i);
                    i++;
                    arrayList12.add(new xa7(i23, (TLRPC.Message) obj3, (AbstractMap) hashMap2, (AbstractMap) hashMap3, false, false));
                }
                bm.f3(new la6(i23, tl4Var, rl7Var2, arrayList12));
                return;
            case 18:
                ((jt7) this.c).p0(this.b, (tl4) this.d);
                return;
            case 19:
                ((ov7) this.c).k(this.b, (Object[]) this.d);
                return;
            case 20:
                mx7 mx7Var = (mx7) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                int i26 = this.b;
                mx7Var.w.addAll(0, arrayList13);
                if (a.x || !a.w) {
                    if (i26 == 3 || ((i26 == 1 && a.w) || (i26 == 2 && !a.w))) {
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
            case 21:
                v18 v18Var = (v18) this.c;
                u85 u85Var = (u85) this.d;
                int i27 = this.b;
                v18Var.run();
                bm.f3(new xn0(bm.V2(fi6.a0(null, null, 2131749495, s18.n(u85Var.b), fi6.x(i27, true))), c == true ? 1 : 0));
                return;
            case 22:
                OpusDred.lambda$download$7((TLObject) this.c, (TLRPC.TL_error) this.d, this.b);
                return;
            case 23:
                o58 o58Var = (o58) this.c;
                d21 d21Var2 = (d21) this.d;
                int i28 = this.b;
                if (o58Var.p0.getCurrentBrush() instanceof d21) {
                    o58Var.D0 = true;
                }
                o58Var.s(d21Var2);
                z38 z38Var2 = o58Var.L0;
                int i29 = z38Var2.d + 1;
                z38Var2.a(i29);
                bm.O3(z38Var2.a[i29], i28);
                z38Var2.e = true;
                return;
            case 24:
                y58 y58Var = (y58) this.c;
                y58Var.e((yla) this.d, this.b, y58Var.h);
                y58Var.h = null;
                return;
            case 25:
                p pVar = (p) this.c;
                int i30 = this.b;
                Intent intent2 = (Intent) this.d;
                if (i30 == -1) {
                    Parcelable.Creator<ha8> creator = ha8.CREATOR;
                    byte[] byteArrayExtra = intent2.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                    ha8 ha8Var = (ha8) (byteArrayExtra != null ? d9f.a(byteArrayExtra, creator) : null);
                    if (ha8Var == null || (str = ha8Var.h) == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject("paymentMethodData");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenizationData");
                        jSONObject2.getString(TeXSymbolParser.TYPE_ATTR);
                        String string = jSONObject2.getString("token");
                        if (pVar.L0 == null && pVar.N0 == null) {
                            ym9 a = bcf.a(string);
                            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) a.c, (String) a.b);
                            ne1 ne1Var = (ne1) a.d;
                            pVar.y0 = ne1Var.c() + " *" + ne1Var.d();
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
                        pVar.j0();
                    } catch (JSONException e5) {
                        zf4.g(e5, true);
                    }
                } else if (i30 == 1) {
                    int i31 = w80.b;
                    Status status = intent2 != null ? (Status) intent2.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status") : null;
                    StringBuilder sb = new StringBuilder("android pay error ");
                    sb.append(status != null ? status.b : "");
                    zf4.d(sb.toString());
                }
                pVar.O0(true, false);
                pVar.K0(false);
                FrameLayout frameLayout = pVar.Q;
                if (frameLayout != null) {
                    frameLayout.setClickable(true);
                    return;
                }
                return;
            case 26:
                pl8 pl8Var = (pl8) this.c;
                Uri uri = (Uri) this.d;
                int i32 = this.b;
                pl8Var.getClass();
                try {
                    File file = new File(uri.getPath());
                    int i33 = wkc.t0;
                    Point point = bm.q;
                    fn fnVar = new fn(file, true, 0L, 0, null, null, null, 0L, i33, false, point.x, point.y, null, 0, true);
                    Bitmap q = fnVar.q(0L, false);
                    fnVar.u();
                    bm.f3(new tc5(pl8Var, i32, q, b));
                    return;
                } catch (Throwable th5) {
                    zf4.g(th5, true);
                    bm.f3(new dl8(pl8Var, b2));
                    return;
                }
            case 27:
                pl8 pl8Var2 = (pl8) this.c;
                int i34 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                if (i34 == pl8Var2.a) {
                    pl8Var2.setImageBitmap(bitmap);
                    pl8Var2.c = true;
                    pl8Var2.b = false;
                    return;
                }
                return;
            case 28:
                b();
                return;
            default:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                String str5 = (String) this.d;
                int i35 = this.b;
                RectF rectF = ProfileActivity.s7;
                bm.g(str5);
                if (i35 == profileActivity.X2) {
                    m41.b0(profileActivity).i(fi6.M0(2131753707, null)).j();
                    return;
                } else {
                    m41.b0(profileActivity).i(fi6.M0(2131743750, null)).j();
                    return;
                }
        }
    }

    public /* synthetic */ tc5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ tc5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
