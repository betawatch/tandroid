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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d85(int i, int[] iArr, hi5 hi5Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = hi5Var;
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
        zj6 zj6Var;
        boolean z;
        SQLiteCursor queryFinalized;
        ye7 ye7Var;
        int i3;
        TLRPC.Peer peer;
        int i4;
        String str;
        boolean z2;
        ye7 ye7Var2;
        d85 d85Var = this;
        ye7 ye7Var3 = (ye7) d85Var.c;
        TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) d85Var.d;
        boolean z3 = true;
        try {
            i = 0;
            ye7Var3.getUserConfig().y(0, ye7Var3.getUserConfig().m(0) + messages_dialogs.dialogs.size());
            message = null;
            int i5 = 0;
            while (true) {
                j = 1000;
                if (i5 >= messages_dialogs.messages.size()) {
                    break;
                }
                TLRPC.Message message2 = messages_dialogs.messages.get(i5);
                if (f21.a) {
                    fd4.b("search migrate id " + message2.id + " date " + nd6.D0().y0().format(message2.date * 1000));
                }
                if (message == null || message2.date < message.date) {
                    message = message2;
                }
                i5++;
            }
            if (f21.a) {
                fd4.b("migrate step with id " + message.id + " date " + nd6.D0().y0().format(message.date * 1000));
            }
            if (messages_dialogs.dialogs.size() >= 100) {
                i2 = message.id;
            } else {
                if (f21.a) {
                    fd4.b("migrate stop due to not 100 dialogs");
                }
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    ye7Var3.getUserConfig().w(i6, ConnectionsManager.DEFAULT_DATACENTER_ID, ye7Var3.getUserConfig().L, ye7Var3.getUserConfig().M, ye7Var3.getUserConfig().N, ye7Var3.getUserConfig().O, ye7Var3.getUserConfig().P);
                    i6++;
                    j = j;
                }
                i2 = -1;
            }
            j2 = j;
            StringBuilder sb = new StringBuilder(messages_dialogs.dialogs.size() * 12);
            zj6Var = new zj6();
            for (int i8 = 0; i8 < messages_dialogs.dialogs.size(); i8++) {
                TLRPC.Dialog dialog = messages_dialogs.dialogs.get(i8);
                fh3.w(dialog);
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(dialog.id);
                zj6Var.k(dialog.id, dialog);
            }
            SQLiteDatabase sQLiteDatabase = ye7Var3.getMessagesStorage().b;
            Locale locale = Locale.US;
            try {
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT did, folder_id FROM dialogs WHERE did IN (" + sb.toString() + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    long longValue = queryFinalized2.longValue(0);
                    int intValue = queryFinalized2.intValue(1);
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) zj6Var.f(longValue);
                    if (dialog2 != null) {
                        if (dialog2.folder_id == intValue) {
                            messages_dialogs.dialogs.remove(dialog2);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= messages_dialogs.messages.size()) {
                                    break;
                                }
                                TLRPC.Message message3 = messages_dialogs.messages.get(i9);
                                if (s67.B0(message3) == longValue) {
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
                    zj6Var.l(longValue);
                }
                queryFinalized2.dispose();
                if (f21.a) {
                    fd4.b("migrate found missing dialogs " + messages_dialogs.dialogs.size());
                }
                queryFinalized = ye7Var3.getMessagesStorage().b.queryFinalized("SELECT min(date) FROM dialogs WHERE date != 0 AND did >> 32 NOT IN (536870912, 1073741824)", new Object[0]);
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
                    i4 = d85Var.b;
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
                                ye7 ye7Var4 = ye7Var3;
                                try {
                                    ye7Var3.getUserConfig().w(i12, ye7Var3.getUserConfig().K, ye7Var3.getUserConfig().L, ye7Var3.getUserConfig().M, ye7Var3.getUserConfig().N, ye7Var4.getUserConfig().O, ye7Var4.getUserConfig().P);
                                    i11 = i12 + 1;
                                    ye7Var3 = ye7Var4;
                                    z3 = z;
                                } catch (Exception e3) {
                                    e = e3;
                                    ye7Var3 = ye7Var4;
                                    z3 = z;
                                    fd4.g(e, z3);
                                    hm.c3(new tc7(ye7Var3, (byte) 8));
                                    return;
                                }
                            }
                            z2 = z3;
                            ye7Var2 = ye7Var3;
                            if (f21.a) {
                                fd4.b("migrate stop due to reached loaded dialogs " + nd6.D0().y0().format(max * j2));
                            }
                            i2 = -1;
                        } else {
                            z2 = z3;
                            ye7Var2 = ye7Var3;
                        }
                        messages_dialogs.messages.remove(i10);
                        i10--;
                        long B0 = s67.B0(message4);
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) zj6Var.f(B0);
                        zj6Var.l(B0);
                        if (dialog3 != null) {
                            messages_dialogs.dialogs.remove(dialog3);
                        }
                    } else {
                        z2 = z3;
                        ye7Var2 = ye7Var3;
                    }
                    i10++;
                    d85Var = this;
                    ye7Var3 = ye7Var2;
                    z3 = z2;
                    i = 0;
                }
                z = z3;
                ye7Var = ye7Var3;
                if (message != null && message.date < max && i4 != -1) {
                    int i13 = 0;
                    while (i13 < 2) {
                        int i14 = i13;
                        ye7Var.getUserConfig().w(i14, ye7Var.getUserConfig().K, ye7Var.getUserConfig().L, ye7Var.getUserConfig().M, ye7Var.getUserConfig().N, ye7Var.getUserConfig().O, ye7Var.getUserConfig().P);
                        i13 = i14 + 1;
                        str = str;
                    }
                    String str2 = str;
                    if (f21.a) {
                        fd4.b(str2 + nd6.D0().y0().format(max * j2));
                    }
                    i3 = -1;
                    queryFinalized.dispose();
                    ye7Var.getUserConfig().L = message.date;
                    peer = message.peer_id;
                    if (peer.channel_id == 0) {
                        ye7Var.getUserConfig().O = message.peer_id.channel_id;
                        ye7Var.getUserConfig().N = 0L;
                        ye7Var.getUserConfig().M = 0L;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat = messages_dialogs.chats.get(i15);
                            if (chat.id == ye7Var.getUserConfig().O) {
                                ye7Var.getUserConfig().P = chat.access_hash;
                                break;
                            }
                            i15++;
                        }
                    } else if (peer.chat_id != 0) {
                        ye7Var.getUserConfig().N = message.peer_id.chat_id;
                        ye7Var.getUserConfig().O = 0L;
                        ye7Var.getUserConfig().M = 0L;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat2 = messages_dialogs.chats.get(i16);
                            if (chat2.id == ye7Var.getUserConfig().N) {
                                ye7Var.getUserConfig().P = chat2.access_hash;
                                break;
                            }
                            i16++;
                        }
                    } else if (peer.user_id != 0) {
                        ye7Var.getUserConfig().M = message.peer_id.user_id;
                        ye7Var.getUserConfig().N = 0L;
                        ye7Var.getUserConfig().O = 0L;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= messages_dialogs.users.size()) {
                                break;
                            }
                            TLRPC.User user = messages_dialogs.users.get(i17);
                            if (user.id == ye7Var.getUserConfig().M) {
                                ye7Var.getUserConfig().P = user.access_hash;
                                break;
                            }
                            i17++;
                        }
                    }
                    ye7Var3 = ye7Var;
                    ye7Var3.U3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
                    return;
                }
            } else {
                z = true;
                ye7Var = ye7Var3;
            }
            ye7Var3.U3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
            return;
        } catch (Exception e4) {
            e = e4;
            z3 = z;
            fd4.g(e, z3);
            hm.c3(new tc7(ye7Var3, (byte) 8));
            return;
        }
        i3 = i2;
        queryFinalized.dispose();
        ye7Var.getUserConfig().L = message.date;
        peer = message.peer_id;
        if (peer.channel_id == 0) {
        }
        ye7Var3 = ye7Var;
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
                db5 db5Var = (db5) this.c;
                ie[] ieVarArr = (ie[]) this.d;
                int i2 = this.b;
                ie ieVar = ieVarArr[0];
                if (ieVar != null) {
                    ieVar.setOnCancelListener(new gu0(db5Var, i2, (byte) 6));
                    ieVarArr[0].show();
                    return;
                }
                return;
            case 1:
                kf5 kf5Var = (kf5) this.c;
                int i3 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                ky9 ky9Var = kf5Var.d;
                lf5 lf5Var = kf5Var.x;
                if (i3 == kf5Var.n) {
                    kf5Var.h = false;
                    TLRPC.Chat chat = lf5Var.P1;
                    v5b v5bVar = lf5Var.t1;
                    if (!de2.T(chat)) {
                        zj6 zj6Var = ky9Var.h;
                        ArrayList arrayList2 = ky9Var.g;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        int size = arrayList.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            TLObject tLObject = (TLObject) arrayList.get(i4);
                            if (tLObject instanceof TLRPC.ChatParticipant) {
                                zj6Var.k(((TLRPC.ChatParticipant) tLObject).user_id, tLObject);
                            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                                zj6Var.k(s67.B1(((TLRPC.ChannelParticipant) tLObject).peer), tLObject);
                            }
                        }
                        ky9Var.i();
                    }
                    int i5 = kf5Var.f - 1;
                    boolean z = v5bVar.getVisibility() == 0;
                    kf5Var.f();
                    if (kf5Var.f > i5) {
                        lf5Var.K0(i5);
                    }
                    if (kf5Var.h || ky9Var.e() || !lf5Var.n1.U0()) {
                        return;
                    }
                    v5bVar.e(false, z);
                    return;
                }
                return;
            case 2:
                xg5 xg5Var = (xg5) this.c;
                int i6 = this.b;
                String str2 = (String) this.d;
                ArrayList arrayList3 = xg5Var.R;
                int i7 = xg5Var.Q;
                if (i6 == xg5Var.W) {
                    String str3 = (xg5Var.e0[0] ? "$" : "#") + xg5Var.b0;
                    n8b n8bVar = xg5Var.T;
                    if (n8bVar == null || !TextUtils.equals(n8bVar.C, str3)) {
                        xg5Var.T = new n8b(i7, null, str3);
                    }
                    if (xg5Var.T.i.size() <= 0) {
                        xg5Var.T.p(4, true);
                    }
                    xg5Var.S = true;
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    xg5Var.b0 = str2;
                    tL_channels_searchPosts.hashtag = str2;
                    tL_channels_searchPosts.limit = 10;
                    if (arrayList3.isEmpty()) {
                        tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        s67 s67Var = (s67) b10.g(1, arrayList3);
                        tL_channels_searchPosts.offset_rate = xg5Var.c0;
                        tL_channels_searchPosts.offset_peer = ye7.t1(i7).n1(s67Var.k.peer_id);
                    }
                    xg5Var.X = ConnectionsManager.getInstance(i7).sendRequest(tL_channels_searchPosts, new ld7((Object) xg5Var, i6, (Object) str3, (byte) 8));
                    return;
                }
                return;
            case 3:
                t06 t06Var = (t06) this.c;
                u11 u11Var = (u11) this.d;
                int i8 = this.b;
                if (t06Var.M0.getCurrentBrush() instanceof u11) {
                    t06Var.a1 = true;
                }
                t06Var.s(u11Var);
                xx7 xx7Var = t06Var.j1;
                int i9 = xx7Var.d + 1;
                xx7Var.a(i9);
                hm.L3(xx7Var.a[i9], i8);
                xx7Var.e = true;
                return;
            case 4:
                int i10 = this.b;
                int[] iArr = (int[]) this.c;
                hi5 hi5Var = (hi5) this.d;
                String str4 = LaunchActivity.C1;
                ConnectionsManager.getInstance(i10).cancelRequest(iArr[0], true);
                if (hi5Var != null) {
                    hi5Var.run();
                    return;
                }
                return;
            case 5:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i11 = this.b;
                z96 z96Var = (z96) this.d;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    ba6 ba6Var = (ba6) it.next();
                    if (!ba6Var.d) {
                        if (i11 != -1) {
                            ba6Var.b.b(i11);
                        }
                        ba6Var.c = true;
                        z96Var.invoke(ba6Var.a);
                    }
                }
                return;
            case 6:
                iu6 iu6Var = (iu6) this.c;
                int i12 = this.b;
                rfc rfcVar = (rfc) this.d;
                ArrayList arrayList4 = new ArrayList();
                try {
                    sQLiteCursor = iu6Var.getMessagesStorage().b.queryFinalized("SELECT data, date, hash FROM stickers_v2 WHERE id = " + (i12 + 1), new Object[0]);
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
                        j = iu6.s(arrayList4);
                    }
                } catch (Throwable th) {
                    try {
                        fd4.g(th, true);
                        break;
                    } catch (Throwable th2) {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        throw th2;
                    }
                }
                sQLiteCursor.dispose();
                iu6Var.B1(i12, arrayList4, true, i, j, new es3(rfcVar, arrayList4, (byte) 1));
                return;
            case 7:
                iu6 iu6Var2 = (iu6) this.c;
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = (TLRPC.TL_help_premiumPromo) this.d;
                int i14 = this.b;
                try {
                    if (tL_help_premiumPromo != null) {
                        iu6Var2.getMessagesStorage().b.executeFast("DELETE FROM premium_promo").stepThis().dispose();
                        SQLitePreparedStatement executeFast = iu6Var2.getMessagesStorage().b.executeFast("REPLACE INTO premium_promo VALUES(?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_help_premiumPromo.getObjectSize());
                        tL_help_premiumPromo.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i14);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = iu6Var2.getMessagesStorage().b.executeFast("UPDATE premium_promo SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i14);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 8:
                cu6 cu6Var = (cu6) this.c;
                cu6 cu6Var2 = (cu6) this.d;
                int i15 = this.b;
                SparseArray sparseArray = cu6Var.w.getMessagesStorage().h;
                ArrayList arrayList5 = (ArrayList) sparseArray.get(i15);
                if (arrayList5 != null) {
                    arrayList5.remove(cu6Var2);
                    if (arrayList5.isEmpty()) {
                        sparseArray.remove(i15);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                oq1 oq1Var = (oq1) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i16 = this.b;
                if (tLObject2 instanceof TLRPC.User) {
                    oq1Var.a = (TLRPC.User) tLObject2;
                    ye7.t1(i16).j4(oq1Var.a, false, false);
                }
                xl4 xl4Var = oq1Var.c;
                n86 n86Var = oq1Var.b;
                oq1Var.setEnabled(oq1Var.a != null);
                TLRPC.User user = oq1Var.a;
                if (user != null) {
                    n86Var.setText(hm.N2(nd6.a0(null, null, 2131748321, nec.r(user)), -1, 2, new ju((Object) oq1Var, user.id, (byte) 20), null));
                }
                n86Var.animate().alpha(1.0f).setDuration(220L).start();
                xl4Var.animate().alpha(0.0f).setDuration(220L).setListener(new kg4(xl4Var)).start();
                return;
            case 10:
                ye7 ye7Var = (ye7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i17 = this.b;
                if (tLObject3 != null) {
                    ye7Var.k2--;
                    TLRPC.TL_peerNotifySettings tL_peerNotifySettings = (TLRPC.TL_peerNotifySettings) tLObject3;
                    SharedPreferences.Editor edit = ye7Var.X3.edit();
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
                    ye7Var.getNotificationsController().h0.a(tL_peerNotifySettings.android_sound, edit, 0L, 0L, i17);
                    edit.apply();
                    if (ye7Var.k2 == 0) {
                        ye7Var.getUserConfig().T = true;
                        ye7Var.getUserConfig().u(false);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                a();
                return;
            case 12:
                ye7 ye7Var2 = (ye7) this.c;
                int i19 = this.b;
                e eVar = (e) this.d;
                ye7Var2.getConnectionsManager().cancelRequest(i19, true);
                eVar.setVisibleDialog(null);
                return;
            case 13:
                he7 he7Var = (he7) this.c;
                int i20 = this.b;
                HashMap hashMap = (HashMap) this.d;
                ArrayList arrayList6 = he7Var.b;
                arrayList6.clear();
                he7Var.f = -1;
                he7Var.g = -1;
                for (int i21 = 0; i21 < i20; i21++) {
                    arrayList6.add(null);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    arrayList6.set(((Integer) entry.getKey()).intValue(), (TLRPC.Photo) entry.getValue());
                }
                he7Var.h.getNotificationCenter().k(op7.f3, he7Var);
                he7Var.a(0, 80);
                return;
            case 14:
                ((nh7) this.c).getNotificationCenter().k(op7.r1, (Long) this.d, Integer.valueOf(this.b), Boolean.TRUE);
                return;
            case 15:
                ((NativeInstance) this.c).lambda$onEmitJoinPayload$3(this.b, (String) this.d);
                return;
            case 16:
                ((op7) this.c).k(this.b, (Object[]) this.d);
                return;
            case 17:
                nr7 nr7Var = (nr7) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                int i22 = this.b;
                nr7Var.w.addAll(0, arrayList7);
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
                qv7 qv7Var = (qv7) this.c;
                t45 t45Var = (t45) this.d;
                int i23 = this.b;
                qv7Var.run();
                hm.c3(new on0(hm.S2(nd6.a0(null, null, 2131749496, nv7.l(t45Var.b), nd6.x(i23, true))), c == true ? 1 : 0));
                return;
            case 19:
                OpusDred.lambda$download$7((TLObject) this.c, (TLRPC.TL_error) this.d, this.b);
                return;
            case 20:
                mz7 mz7Var = (mz7) this.c;
                u11 u11Var2 = (u11) this.d;
                int i24 = this.b;
                if (mz7Var.E0.getCurrentBrush() instanceof u11) {
                    mz7Var.S0 = true;
                }
                mz7Var.s(u11Var2);
                xx7 xx7Var2 = mz7Var.a1;
                int i25 = xx7Var2.d + 1;
                xx7Var2.a(i25);
                hm.L3(xx7Var2.a[i25], i24);
                xx7Var2.e = true;
                return;
            case 21:
                wz7 wz7Var = (wz7) this.c;
                wz7Var.e((mfa) this.d, this.b, wz7Var.h);
                wz7Var.h = null;
                return;
            case 22:
                p pVar = (p) this.c;
                int i26 = this.b;
                Intent intent2 = (Intent) this.d;
                if (i26 == -1) {
                    Parcelable.Creator<c48> creator = c48.CREATOR;
                    byte[] byteArrayExtra = intent2.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                    c48 c48Var = (c48) (byteArrayExtra != null ? n1f.a(byteArrayExtra, creator) : null);
                    if (c48Var == null || (str = c48Var.h) == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject("paymentMethodData");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenizationData");
                        jSONObject2.getString(TeXSymbolParser.TYPE_ATTR);
                        String string = jSONObject2.getString("token");
                        if (pVar.L0 == null && pVar.N0 == null) {
                            gq9 a = u3f.a(string);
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
                    } catch (JSONException e2) {
                        fd4.g(e2, true);
                    }
                } else if (i26 == 1) {
                    int i27 = n80.b;
                    Status status = intent2 != null ? (Status) intent2.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status") : null;
                    StringBuilder sb = new StringBuilder("android pay error ");
                    sb.append(status != null ? status.b : "");
                    fd4.d(sb.toString());
                }
                pVar.N0(true, false);
                pVar.J0(false);
                FrameLayout frameLayout = pVar.Q;
                if (frameLayout != null) {
                    frameLayout.setClickable(true);
                    return;
                }
                return;
            case 23:
                jf8 jf8Var = (jf8) this.c;
                Uri uri = (Uri) this.d;
                int i28 = this.b;
                jf8Var.getClass();
                try {
                    File file = new File(uri.getPath());
                    int i29 = aec.t0;
                    Point point = hm.q;
                    ln lnVar = new ln(file, true, 0L, 0, null, null, null, 0L, i29, false, point.x, point.y, null, 0, true);
                    Bitmap q = lnVar.q(0L, false);
                    lnVar.u();
                    hm.c3(new d85((Object) jf8Var, i28, (Object) q, (byte) 24));
                    return;
                } catch (Throwable th3) {
                    fd4.g(th3, true);
                    hm.c3(new z48(jf8Var, (byte) 21));
                    return;
                }
            case 24:
                jf8 jf8Var2 = (jf8) this.c;
                int i30 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                if (i30 == jf8Var2.a) {
                    jf8Var2.setImageBitmap(bitmap);
                    jf8Var2.c = true;
                    jf8Var2.b = false;
                    return;
                }
                return;
            case 25:
                vk8 vk8Var = (vk8) this.c;
                gm1 gm1Var = (gm1) this.d;
                int i31 = this.b;
                zv1 zv1Var = gm1Var.b;
                int i32 = zv1.Dd;
                zv1Var.Ua(i31);
                vk8Var.b(i31 == 1 || i31 == 13);
                return;
            case 26:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                String str5 = (String) this.d;
                int i33 = this.b;
                RectF rectF = ProfileActivity.e7;
                hm.g(str5);
                if (i33 == profileActivity.X2) {
                    d41.b0(profileActivity).i(nd6.M0(2131753682, null)).j();
                    return;
                } else {
                    d41.b0(profileActivity).i(nd6.M0(2131743815, null)).j();
                    return;
                }
            case 27:
                lu8 lu8Var = (lu8) this.c;
                xa9 xa9Var = (xa9) this.d;
                int i34 = this.b;
                if (xa9Var.b() == i34 && lu8Var.e.V2 == i34 && xa9Var.f == 2) {
                    lu8Var.t(xa9Var, i34);
                    return;
                }
                return;
            case 28:
                xia xiaVar = (xia) this.c;
                int i35 = this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                uza uzaVar = xiaVar.e;
                if (i35 != -1) {
                    int i36 = tL_starGiftCollection.collection_id;
                    int i37 = uzaVar.a;
                    int f = uzaVar.f(i36);
                    if (f != -1) {
                        TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) uzaVar.e.remove(f);
                        uzaVar.h.remove(Integer.valueOf(tL_starGiftCollection2.collection_id));
                        TL_stars.deleteStarGiftCollection deletestargiftcollection = new TL_stars.deleteStarGiftCollection();
                        deletestargiftcollection.peer = ye7.t1(i37).k1(uzaVar.b);
                        deletestargiftcollection.collection_id = tL_starGiftCollection2.collection_id;
                        ConnectionsManager.getInstance(i37).sendRequest(deletestargiftcollection, null);
                    }
                    xiaVar.f(true);
                    wlc wlcVar = xiaVar.n;
                    if (i35 < uzaVar.d().size()) {
                        i35++;
                    }
                    wlcVar.e(-1, i35);
                    xiaVar.o();
                    return;
                }
                return;
            default:
                y19.p((e) this.c, this.b + 1, (w19) this.d);
                return;
        }
    }

    public /* synthetic */ d85(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ d85(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
