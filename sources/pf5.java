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
import j$.util.concurrent.ConcurrentHashMap;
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
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pf5(int i, int[] iArr, hc6 hc6Var) {
        this.a = (byte) 5;
        this.b = i;
        this.c = iArr;
        this.d = hc6Var;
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
        fv6 fv6Var;
        boolean z;
        SQLiteCursor queryFinalized;
        kq7 kq7Var;
        int i3;
        TLRPC.Peer peer;
        int i4;
        String str;
        boolean z2;
        kq7 kq7Var2;
        pf5 pf5Var = this;
        kq7 kq7Var3 = (kq7) pf5Var.c;
        TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) pf5Var.d;
        boolean z3 = true;
        try {
            i = 0;
            kq7Var3.getUserConfig().y(0, kq7Var3.getUserConfig().m(0) + messages_dialogs.dialogs.size());
            message = null;
            int i5 = 0;
            while (true) {
                j = 1000;
                if (i5 >= messages_dialogs.messages.size()) {
                    break;
                }
                TLRPC.Message message2 = messages_dialogs.messages.get(i5);
                if (a41.a) {
                    mk4.b("search migrate id " + message2.id + " date " + qo6.D0().y0().format(message2.date * 1000));
                }
                if (message == null || message2.date < message.date) {
                    message = message2;
                }
                i5++;
            }
            if (a41.a) {
                mk4.b("migrate step with id " + message.id + " date " + qo6.D0().y0().format(message.date * 1000));
            }
            if (messages_dialogs.dialogs.size() >= 100) {
                i2 = message.id;
            } else {
                if (a41.a) {
                    mk4.b("migrate stop due to not 100 dialogs");
                }
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    kq7Var3.getUserConfig().w(i6, ConnectionsManager.DEFAULT_DATACENTER_ID, kq7Var3.getUserConfig().O, kq7Var3.getUserConfig().P, kq7Var3.getUserConfig().Q, kq7Var3.getUserConfig().R, kq7Var3.getUserConfig().S);
                    i6++;
                    j = j;
                }
                i2 = -1;
            }
            j2 = j;
            StringBuilder sb = new StringBuilder(messages_dialogs.dialogs.size() * 12);
            fv6Var = new fv6();
            for (int i8 = 0; i8 < messages_dialogs.dialogs.size(); i8++) {
                TLRPC.Dialog dialog = messages_dialogs.dialogs.get(i8);
                dm3.w(dialog);
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(dialog.id);
                fv6Var.k(dialog.id, dialog);
            }
            SQLiteDatabase sQLiteDatabase = kq7Var3.getMessagesStorage().b;
            Locale locale = Locale.US;
            try {
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT did, folder_id FROM dialogs WHERE did IN (" + sb.toString() + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    long longValue = queryFinalized2.longValue(0);
                    int intValue = queryFinalized2.intValue(1);
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) fv6Var.f(longValue);
                    if (dialog2 != null) {
                        if (dialog2.folder_id == intValue) {
                            messages_dialogs.dialogs.remove(dialog2);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= messages_dialogs.messages.size()) {
                                    break;
                                }
                                TLRPC.Message message3 = messages_dialogs.messages.get(i9);
                                if (vh7.E0(message3) == longValue) {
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
                    fv6Var.l(longValue);
                }
                queryFinalized2.dispose();
                if (a41.a) {
                    mk4.b("migrate found missing dialogs " + messages_dialogs.dialogs.size());
                }
                queryFinalized = kq7Var3.getMessagesStorage().b.queryFinalized("SELECT min(date) FROM dialogs WHERE date != 0 AND did >> 32 NOT IN (536870912, 1073741824)", new Object[0]);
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
                    i4 = pf5Var.b;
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
                                kq7 kq7Var4 = kq7Var3;
                                try {
                                    kq7Var3.getUserConfig().w(i12, kq7Var3.getUserConfig().N, kq7Var3.getUserConfig().O, kq7Var3.getUserConfig().P, kq7Var3.getUserConfig().Q, kq7Var4.getUserConfig().R, kq7Var4.getUserConfig().S);
                                    i11 = i12 + 1;
                                    kq7Var3 = kq7Var4;
                                    z3 = z;
                                } catch (Exception e3) {
                                    e = e3;
                                    kq7Var3 = kq7Var4;
                                    z3 = z;
                                    mk4.g(e, z3);
                                    an.h3(new xn7(kq7Var3, (byte) 11));
                                    return;
                                }
                            }
                            z2 = z3;
                            kq7Var2 = kq7Var3;
                            if (a41.a) {
                                mk4.b("migrate stop due to reached loaded dialogs " + qo6.D0().y0().format(max * j2));
                            }
                            i2 = -1;
                        } else {
                            z2 = z3;
                            kq7Var2 = kq7Var3;
                        }
                        messages_dialogs.messages.remove(i10);
                        i10--;
                        long E0 = vh7.E0(message4);
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) fv6Var.f(E0);
                        fv6Var.l(E0);
                        if (dialog3 != null) {
                            messages_dialogs.dialogs.remove(dialog3);
                        }
                    } else {
                        z2 = z3;
                        kq7Var2 = kq7Var3;
                    }
                    i10++;
                    pf5Var = this;
                    kq7Var3 = kq7Var2;
                    z3 = z2;
                    i = 0;
                }
                z = z3;
                kq7Var = kq7Var3;
                if (message != null && message.date < max && i4 != -1) {
                    int i13 = 0;
                    while (i13 < 2) {
                        int i14 = i13;
                        kq7Var.getUserConfig().w(i14, kq7Var.getUserConfig().N, kq7Var.getUserConfig().O, kq7Var.getUserConfig().P, kq7Var.getUserConfig().Q, kq7Var.getUserConfig().R, kq7Var.getUserConfig().S);
                        i13 = i14 + 1;
                        str = str;
                    }
                    String str2 = str;
                    if (a41.a) {
                        mk4.b(str2 + qo6.D0().y0().format(max * j2));
                    }
                    i3 = -1;
                    queryFinalized.dispose();
                    kq7Var.getUserConfig().O = message.date;
                    peer = message.peer_id;
                    if (peer.channel_id == 0) {
                        kq7Var.getUserConfig().R = message.peer_id.channel_id;
                        kq7Var.getUserConfig().Q = 0L;
                        kq7Var.getUserConfig().P = 0L;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat = messages_dialogs.chats.get(i15);
                            if (chat.id == kq7Var.getUserConfig().R) {
                                kq7Var.getUserConfig().S = chat.access_hash;
                                break;
                            }
                            i15++;
                        }
                    } else if (peer.chat_id != 0) {
                        kq7Var.getUserConfig().Q = message.peer_id.chat_id;
                        kq7Var.getUserConfig().R = 0L;
                        kq7Var.getUserConfig().P = 0L;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat2 = messages_dialogs.chats.get(i16);
                            if (chat2.id == kq7Var.getUserConfig().Q) {
                                kq7Var.getUserConfig().S = chat2.access_hash;
                                break;
                            }
                            i16++;
                        }
                    } else if (peer.user_id != 0) {
                        kq7Var.getUserConfig().P = message.peer_id.user_id;
                        kq7Var.getUserConfig().Q = 0L;
                        kq7Var.getUserConfig().R = 0L;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= messages_dialogs.users.size()) {
                                break;
                            }
                            TLRPC.User user = messages_dialogs.users.get(i17);
                            if (user.id == kq7Var.getUserConfig().P) {
                                kq7Var.getUserConfig().S = user.access_hash;
                                break;
                            }
                            i17++;
                        }
                    }
                    kq7Var3 = kq7Var;
                    kq7Var3.a4(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
                    return;
                }
            } else {
                z = true;
                kq7Var = kq7Var3;
            }
            kq7Var3.a4(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
            return;
        } catch (Exception e4) {
            e = e4;
            z3 = z;
            mk4.g(e, z3);
            an.h3(new xn7(kq7Var3, (byte) 11));
            return;
        }
        i3 = i2;
        queryFinalized.dispose();
        kq7Var.getUserConfig().O = message.date;
        peer = message.peer_id;
        if (peer.channel_id == 0) {
        }
        kq7Var3 = kq7Var;
    }

    private final void b() {
        fz8 fz8Var = (fz8) this.c;
        rx1 rx1Var = ((co1) this.d).b;
        int i = rx1.Yd;
        int i2 = this.b;
        rx1Var.eb(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        fz8Var.b(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:269:0x0626, code lost:
    
        if (r9 == null) goto L220;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        byte b = 10;
        long j = 0;
        SQLiteCursor sQLiteCursor = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        int i = 0;
        char c = 1;
        switch (this.a) {
            case 0:
                qf5 qf5Var = (qf5) this.c;
                z5f z5fVar = (z5f) this.d;
                int i2 = this.b;
                rf5 rf5Var = qf5Var.c;
                if (rf5Var.c(z5fVar, i2)) {
                    rf5Var.f("invalid streaming JSON");
                    return;
                }
                return;
            case 1:
                pl5 pl5Var = (pl5) this.c;
                df[] dfVarArr = (df[]) this.d;
                int i3 = this.b;
                df dfVar = dfVarArr[0];
                if (dfVar != null) {
                    dfVar.setOnCancelListener(new xv0(pl5Var, i3, (byte) 6));
                    dfVarArr[0].show();
                    return;
                }
                return;
            case 2:
                tp5 tp5Var = (tp5) this.c;
                int i4 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                oda odaVar = tp5Var.d;
                up5 up5Var = tp5Var.x;
                if (i4 == tp5Var.n) {
                    tp5Var.h = false;
                    TLRPC.Chat chat = up5Var.O1;
                    hmb hmbVar = up5Var.s1;
                    if (!yg2.T(chat)) {
                        fv6 fv6Var = odaVar.h;
                        ArrayList arrayList2 = odaVar.g;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        int size = arrayList.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            TLObject tLObject = (TLObject) arrayList.get(i5);
                            if (tLObject instanceof TLRPC.ChatParticipant) {
                                fv6Var.k(((TLRPC.ChatParticipant) tLObject).user_id, tLObject);
                            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                                fv6Var.k(vh7.F1(((TLRPC.ChannelParticipant) tLObject).peer), tLObject);
                            }
                        }
                        odaVar.i();
                    }
                    int i6 = tp5Var.f - 1;
                    boolean z = hmbVar.getVisibility() == 0;
                    tp5Var.f();
                    if (tp5Var.f > i6) {
                        up5Var.F0(i6);
                    }
                    if (tp5Var.h || odaVar.e() || !up5Var.m1.Z0()) {
                        return;
                    }
                    hmbVar.e(false, z);
                    return;
                }
                return;
            case 3:
                gr5 gr5Var = (gr5) this.c;
                int i7 = this.b;
                String str2 = (String) this.d;
                ArrayList arrayList3 = gr5Var.U;
                int i8 = gr5Var.T;
                if (i7 == gr5Var.Z) {
                    String str3 = (gr5Var.h0[0] ? "$" : "#") + gr5Var.e0;
                    apb apbVar = gr5Var.W;
                    if (apbVar == null || !TextUtils.equals(apbVar.C, str3)) {
                        gr5Var.W = new apb(i8, null, str3);
                    }
                    if (gr5Var.W.i.size() <= 0) {
                        gr5Var.W.p(4, true);
                    }
                    gr5Var.V = true;
                    hzc hzcVar = new hzc();
                    hzcVar.flags |= 1;
                    gr5Var.e0 = str2;
                    hzcVar.hashtag = str2;
                    hzcVar.limit = 10;
                    if (arrayList3.isEmpty()) {
                        hzcVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        vh7 vh7Var = (vh7) w50.g(1, arrayList3);
                        hzcVar.offset_rate = gr5Var.f0;
                        hzcVar.offset_peer = kq7.w1(i8).q1(vh7Var.k.peer_id);
                    }
                    gr5Var.a0 = ConnectionsManager.getInstance(i8).sendRequest(hzcVar, new wo7((Object) gr5Var, i7, (Object) str3, (byte) 8));
                    return;
                }
                return;
            case 4:
                rb6 rb6Var = (rb6) this.c;
                o31 o31Var = (o31) this.d;
                int i9 = this.b;
                if (rb6Var.A0.getCurrentBrush() instanceof o31) {
                    rb6Var.O0 = true;
                }
                rb6Var.s(o31Var);
                dc8 dc8Var = rb6Var.X0;
                int i10 = dc8Var.d + 1;
                dc8Var.a(i10);
                an.Q3(dc8Var.a[i10], i9);
                dc8Var.e = true;
                return;
            case 5:
                int i11 = this.b;
                int[] iArr = (int[]) this.c;
                hc6 hc6Var = (hc6) this.d;
                String str4 = LaunchActivity.I1;
                ConnectionsManager.getInstance(i11).cancelRequest(iArr[0], true);
                if (hc6Var != null) {
                    hc6Var.run();
                    return;
                }
                return;
            case 6:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i12 = this.b;
                bl6 bl6Var = (bl6) this.d;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    dl6 dl6Var = (dl6) it.next();
                    if (!dl6Var.d) {
                        if (i12 != -1) {
                            dl6Var.b.b(i12);
                        }
                        dl6Var.c = true;
                        bl6Var.invoke(dl6Var.a);
                    }
                }
                return;
            case 7:
                r17 r17Var = (r17) this.c;
                upa upaVar = (upa) this.d;
                int i13 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                String str5 = r17Var.b;
                if (str5 != null && !str5.isEmpty()) {
                    upaVar.b = r17Var.b;
                    upaVar.M = true;
                    if (r17Var.c != null) {
                        upaVar.N = new ArrayList();
                        while (true) {
                            int i14 = i + 1;
                            if (i14 < r17Var.c.length) {
                                TLRPC.TL_transcriptionTimestamp tL_transcriptionTimestamp = new TLRPC.TL_transcriptionTimestamp();
                                int[] iArr2 = r17Var.c;
                                tL_transcriptionTimestamp.offset = iArr2[i];
                                tL_transcriptionTimestamp.time_ms = iArr2[i14];
                                upaVar.N.add(tL_transcriptionTimestamp);
                                i += 2;
                            }
                        }
                    }
                }
                wpa.B(i13).q0(upaVar);
                return;
            case 8:
                q57 q57Var = (q57) this.c;
                int i15 = this.b;
                qhe qheVar = (qhe) this.d;
                ArrayList arrayList4 = new ArrayList();
                try {
                    sQLiteCursor = q57Var.getMessagesStorage().b.queryFinalized("SELECT data, date, hash FROM stickers_v2 WHERE id = " + (i15 + 1), new Object[0]);
                    if (sQLiteCursor.next()) {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            int readInt32 = byteBufferValue.readInt32(false);
                            for (int i16 = 0; i16 < readInt32; i16++) {
                                arrayList4.add(TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false));
                            }
                            byteBufferValue.reuse();
                        }
                        i = sQLiteCursor.intValue(1);
                        j = q57.t(arrayList4);
                    }
                } catch (Throwable th) {
                    try {
                        mk4.g(th, true);
                        break;
                    } finally {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                    }
                }
                sQLiteCursor.dispose();
                q57Var.C1(i15, arrayList4, true, i, j, new ox3(qheVar, arrayList4, (byte) 1));
                return;
            case 9:
                q57 q57Var2 = (q57) this.c;
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = (TLRPC.TL_help_premiumPromo) this.d;
                int i17 = this.b;
                try {
                    if (tL_help_premiumPromo != null) {
                        q57Var2.getMessagesStorage().b.executeFast("DELETE FROM premium_promo").stepThis().dispose();
                        SQLitePreparedStatement executeFast = q57Var2.getMessagesStorage().b.executeFast("REPLACE INTO premium_promo VALUES(?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_help_premiumPromo.getObjectSize());
                        tL_help_premiumPromo.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i17);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = q57Var2.getMessagesStorage().b.executeFast("UPDATE premium_promo SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i17);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 10:
                k57 k57Var = (k57) this.c;
                k57 k57Var2 = (k57) this.d;
                int i18 = this.b;
                SparseArray sparseArray = k57Var.w.getMessagesStorage().h;
                ArrayList arrayList5 = (ArrayList) sparseArray.get(i18);
                if (arrayList5 != null) {
                    arrayList5.remove(k57Var2);
                    if (arrayList5.isEmpty()) {
                        sparseArray.remove(i18);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ms1 ms1Var = (ms1) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i19 = this.b;
                if (tLObject2 instanceof TLRPC.User) {
                    ms1Var.a = (TLRPC.User) tLObject2;
                    kq7.w1(i19).p4(ms1Var.a, false, false);
                }
                it4 it4Var = ms1Var.c;
                pj6 pj6Var = ms1Var.b;
                ms1Var.setEnabled(ms1Var.a != null);
                TLRPC.User user = ms1Var.a;
                if (user != null) {
                    pj6Var.setText(an.S2(qo6.a0(null, null, 2131748238, zfe.r(user)), -1, 2, new hv((Object) ms1Var, user.id, (byte) 20), null));
                }
                pj6Var.animate().alpha(1.0f).setDuration(220L).start();
                it4Var.animate().alpha(0.0f).setDuration(220L).setListener(new pp4(it4Var)).start();
                return;
            case 12:
                kq7 kq7Var = (kq7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i20 = this.b;
                if (tLObject3 != null) {
                    kq7Var.p2--;
                    TLRPC.TL_peerNotifySettings tL_peerNotifySettings = (TLRPC.TL_peerNotifySettings) tLObject3;
                    SharedPreferences.Editor edit = kq7Var.c4.edit();
                    int i21 = tL_peerNotifySettings.flags & 1;
                    if (i20 == 0) {
                        if (i21 != 0) {
                            edit.putBoolean("EnablePreviewGroup", tL_peerNotifySettings.show_previews);
                        }
                        if ((tL_peerNotifySettings.flags & 4) != 0) {
                            edit.putInt("EnableGroup2", tL_peerNotifySettings.mute_until);
                        }
                    } else if (i20 == 1) {
                        if (i21 != 0) {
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
                        if (i21 != 0) {
                            edit.putBoolean("EnablePreviewChannel", tL_peerNotifySettings.show_previews);
                        }
                        if ((tL_peerNotifySettings.flags & 4) != 0) {
                            edit.putInt("EnableChannel2", tL_peerNotifySettings.mute_until);
                        }
                    }
                    kq7Var.getNotificationsController().k0.a(tL_peerNotifySettings.android_sound, edit, 0L, 0L, i20);
                    edit.apply();
                    if (kq7Var.p2 == 0) {
                        kq7Var.getUserConfig().W = true;
                        kq7Var.getUserConfig().u(false);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                a();
                return;
            case 14:
                kq7 kq7Var2 = (kq7) this.c;
                int i22 = this.b;
                e eVar = (e) this.d;
                kq7Var2.getConnectionsManager().cancelRequest(i22, true);
                eVar.setVisibleDialog(null);
                return;
            case 15:
                tp7 tp7Var = (tp7) this.c;
                int i23 = this.b;
                HashMap hashMap = (HashMap) this.d;
                ArrayList arrayList6 = tp7Var.b;
                arrayList6.clear();
                tp7Var.f = -1;
                tp7Var.g = -1;
                for (int i24 = 0; i24 < i23; i24++) {
                    arrayList6.add(null);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    arrayList6.set(((Integer) entry.getKey()).intValue(), (TLRPC.Photo) entry.getValue());
                }
                tp7Var.h.getNotificationCenter().k(e38.k3, tp7Var);
                tp7Var.a(0, 80);
                return;
            case 16:
                ((at7) this.c).getNotificationCenter().k(e38.t1, (Long) this.d, Integer.valueOf(this.b), Boolean.TRUE);
                return;
            case 17:
                at7 at7Var = (at7) this.c;
                int i25 = this.b;
                f91 f91Var = (f91) this.d;
                vs7 vs7Var = new vs7();
                try {
                    try {
                        SQLiteCursor queryFinalized = at7Var.b.queryFinalized("SELECT offset_pos, read_pos, updated_at FROM news_feed_state WHERE feed_type = " + i25, new Object[0]);
                        try {
                            if (queryFinalized.next()) {
                                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    vs7Var.d = h3c.a(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    byteBufferValue2.reuse();
                                }
                                NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(1);
                                if (byteBufferValue3 != null) {
                                    vs7Var.e = h3c.a(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                    byteBufferValue3.reuse();
                                }
                                vs7Var.f = queryFinalized.longValue(2);
                            }
                            queryFinalized.dispose();
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            SQLiteCursor queryFinalized2 = at7Var.b.queryFinalized("SELECT data FROM news_feed_messages WHERE feed_type = " + i25 + " ORDER BY pos ASC", new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    NativeByteBuffer byteBufferValue4 = queryFinalized2.byteBufferValue(0);
                                    if (byteBufferValue4 != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                        byteBufferValue4.reuse();
                                        if (TLdeserialize != null && !(TLdeserialize instanceof TLRPC.TL_messageEmpty) && TLdeserialize.peer_id != null) {
                                            vs7Var.a.add(TLdeserialize);
                                            at7.b(TLdeserialize.peer_id, arrayList7, arrayList8);
                                            at7.d(TLdeserialize, arrayList7, arrayList8, null);
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLiteCursor3 = queryFinalized2;
                                    at7Var.p(e, true);
                                    an.h3(new vq7(f91Var, vs7Var, (byte) 11));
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
                                at7Var.S(TextUtils.join(",", arrayList8), vs7Var.c);
                            }
                            if (!arrayList7.isEmpty()) {
                                at7Var.n0(arrayList7, vs7Var.b, false);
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
                an.h3(new vq7(f91Var, vs7Var, (byte) 11));
                return;
            case 18:
                ((NativeInstance) this.c).lambda$onEmitJoinPayload$3(this.b, (String) this.d);
                return;
            case 19:
                ((e38) this.c).k(this.b, (Object[]) this.d);
                return;
            case 20:
                c58 c58Var = (c58) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i26 = this.b;
                c58Var.w.addAll(0, arrayList9);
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
                x98 x98Var = (x98) this.c;
                pe5 pe5Var = (pe5) this.d;
                int i27 = this.b;
                x98Var.run();
                an.h3(new kp0(an.X2(qo6.a0(null, null, 2131749428, u98.n(pe5Var.b), qo6.x(i27, true))), c == true ? 1 : 0));
                return;
            case 22:
                OpusDred.lambda$download$7((TLObject) this.c, (TLRPC.TL_error) this.d, this.b);
                return;
            case 23:
                sd8 sd8Var = (sd8) this.c;
                o31 o31Var2 = (o31) this.d;
                int i28 = this.b;
                if (sd8Var.s0.getCurrentBrush() instanceof o31) {
                    sd8Var.G0 = true;
                }
                sd8Var.s(o31Var2);
                dc8 dc8Var2 = sd8Var.O0;
                int i29 = dc8Var2.d + 1;
                dc8Var2.a(i29);
                an.Q3(dc8Var2.a[i29], i28);
                dc8Var2.e = true;
                return;
            case 24:
                ce8 ce8Var = (ce8) this.c;
                ce8Var.e((kva) this.d, this.b, ce8Var.h);
                ce8Var.h = null;
                return;
            case 25:
                p pVar = (p) this.c;
                int i30 = this.b;
                Intent intent2 = (Intent) this.d;
                if (i30 == -1) {
                    Parcelable.Creator<li8> creator = li8.CREATOR;
                    byte[] byteArrayExtra = intent2.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                    li8 li8Var = (li8) (byteArrayExtra != null ? h6h.a(byteArrayExtra, creator) : null);
                    if (li8Var == null || (str = li8Var.h) == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject("paymentMethodData");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenizationData");
                        jSONObject2.getString(TeXSymbolParser.TYPE_ATTR);
                        String string = jSONObject2.getString("token");
                        if (pVar.O0 == null && pVar.Q0 == null) {
                            sh8 a = o9h.a(string);
                            pVar.A0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) a.c, (String) a.b);
                            yf1 yf1Var = (yf1) a.d;
                            pVar.B0 = yf1Var.c() + " *" + yf1Var.d();
                        } else {
                            TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay = new TLRPC.TL_inputPaymentCredentialsGooglePay();
                            pVar.N0 = tL_inputPaymentCredentialsGooglePay;
                            tL_inputPaymentCredentialsGooglePay.payment_token = new l2c();
                            pVar.N0.payment_token.data = jSONObject2.toString();
                            String optString = jSONObject.optString("description");
                            if (TextUtils.isEmpty(optString)) {
                                pVar.B0 = "Android Pay";
                            } else {
                                pVar.B0 = optString;
                            }
                        }
                        pVar.q0();
                    } catch (JSONException e5) {
                        mk4.g(e5, true);
                    }
                } else if (i30 == 1) {
                    int i31 = fa0.b;
                    Status status = intent2 != null ? (Status) intent2.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status") : null;
                    StringBuilder sb = new StringBuilder("android pay error ");
                    sb.append(status != null ? status.b : "");
                    mk4.d(sb.toString());
                }
                pVar.V0(true, false);
                pVar.R0(false);
                FrameLayout frameLayout = pVar.T;
                if (frameLayout != null) {
                    frameLayout.setClickable(true);
                    return;
                }
                return;
            case 26:
                tt8 tt8Var = (tt8) this.c;
                Uri uri = (Uri) this.d;
                int i32 = this.b;
                tt8Var.getClass();
                try {
                    File file = new File(uri.getPath());
                    int i33 = mfe.w0;
                    Point point = an.q;
                    fo foVar = new fo(file, true, 0L, 0, null, null, null, 0L, i33, false, point.x, point.y, null, 0, true);
                    Bitmap q = foVar.q(0L, false);
                    foVar.u();
                    an.h3(new pf5((Object) tt8Var, i32, (Object) q, (byte) 27));
                    return;
                } catch (Throwable th5) {
                    mk4.g(th5, true);
                    an.h3(new vp8(tt8Var, b));
                    return;
                }
            case 27:
                tt8 tt8Var2 = (tt8) this.c;
                int i34 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                if (i34 == tt8Var2.a) {
                    tt8Var2.setImageBitmap(bitmap);
                    tt8Var2.c = true;
                    tt8Var2.b = false;
                    return;
                }
                return;
            case 28:
                b();
                return;
            default:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                String str6 = (String) this.d;
                int i35 = this.b;
                RectF rectF = ProfileActivity.o7;
                an.g(str6);
                if (i35 == profileActivity.a3) {
                    x51.b0(profileActivity).i(qo6.M0(2131753675, null)).j();
                    return;
                } else {
                    x51.b0(profileActivity).i(qo6.M0(2131743643, null)).j();
                    return;
                }
        }
    }

    public /* synthetic */ pf5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ pf5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
