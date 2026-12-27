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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nf5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nf5(int i, int[] iArr, fc6 fc6Var) {
        this.a = (byte) 5;
        this.b = i;
        this.c = iArr;
        this.d = fc6Var;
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
        dv6 dv6Var;
        boolean z;
        SQLiteCursor queryFinalized;
        wp7 wp7Var;
        int i3;
        TLRPC.Peer peer;
        int i4;
        String str;
        boolean z2;
        wp7 wp7Var2;
        nf5 nf5Var = this;
        wp7 wp7Var3 = (wp7) nf5Var.c;
        TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) nf5Var.d;
        boolean z3 = true;
        try {
            i = 0;
            wp7Var3.getUserConfig().y(0, wp7Var3.getUserConfig().m(0) + messages_dialogs.dialogs.size());
            message = null;
            int i5 = 0;
            while (true) {
                j = 1000;
                if (i5 >= messages_dialogs.messages.size()) {
                    break;
                }
                TLRPC.Message message2 = messages_dialogs.messages.get(i5);
                if (z31.a) {
                    lk4.b("search migrate id " + message2.id + " date " + oo6.D0().y0().format(message2.date * 1000));
                }
                if (message == null || message2.date < message.date) {
                    message = message2;
                }
                i5++;
            }
            if (z31.a) {
                lk4.b("migrate step with id " + message.id + " date " + oo6.D0().y0().format(message.date * 1000));
            }
            if (messages_dialogs.dialogs.size() >= 100) {
                i2 = message.id;
            } else {
                if (z31.a) {
                    lk4.b("migrate stop due to not 100 dialogs");
                }
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    wp7Var3.getUserConfig().w(i6, ConnectionsManager.DEFAULT_DATACENTER_ID, wp7Var3.getUserConfig().O, wp7Var3.getUserConfig().P, wp7Var3.getUserConfig().Q, wp7Var3.getUserConfig().R, wp7Var3.getUserConfig().S);
                    i6++;
                    j = j;
                }
                i2 = -1;
            }
            j2 = j;
            StringBuilder sb = new StringBuilder(messages_dialogs.dialogs.size() * 12);
            dv6Var = new dv6();
            for (int i8 = 0; i8 < messages_dialogs.dialogs.size(); i8++) {
                TLRPC.Dialog dialog = messages_dialogs.dialogs.get(i8);
                cm3.w(dialog);
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(dialog.id);
                dv6Var.k(dialog.id, dialog);
            }
            SQLiteDatabase sQLiteDatabase = wp7Var3.getMessagesStorage().b;
            Locale locale = Locale.US;
            try {
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT did, folder_id FROM dialogs WHERE did IN (" + sb.toString() + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    long longValue = queryFinalized2.longValue(0);
                    int intValue = queryFinalized2.intValue(1);
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) dv6Var.f(longValue);
                    if (dialog2 != null) {
                        if (dialog2.folder_id == intValue) {
                            messages_dialogs.dialogs.remove(dialog2);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= messages_dialogs.messages.size()) {
                                    break;
                                }
                                TLRPC.Message message3 = messages_dialogs.messages.get(i9);
                                if (hh7.E0(message3) == longValue) {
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
                    dv6Var.l(longValue);
                }
                queryFinalized2.dispose();
                if (z31.a) {
                    lk4.b("migrate found missing dialogs " + messages_dialogs.dialogs.size());
                }
                queryFinalized = wp7Var3.getMessagesStorage().b.queryFinalized("SELECT min(date) FROM dialogs WHERE date != 0 AND did >> 32 NOT IN (536870912, 1073741824)", new Object[0]);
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
                    i4 = nf5Var.b;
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
                                wp7 wp7Var4 = wp7Var3;
                                try {
                                    wp7Var3.getUserConfig().w(i12, wp7Var3.getUserConfig().N, wp7Var3.getUserConfig().O, wp7Var3.getUserConfig().P, wp7Var3.getUserConfig().Q, wp7Var4.getUserConfig().R, wp7Var4.getUserConfig().S);
                                    i11 = i12 + 1;
                                    wp7Var3 = wp7Var4;
                                    z3 = z;
                                } catch (Exception e3) {
                                    e = e3;
                                    wp7Var3 = wp7Var4;
                                    z3 = z;
                                    lk4.g(e, z3);
                                    an.h3(new in7(wp7Var3, (byte) 11));
                                    return;
                                }
                            }
                            z2 = z3;
                            wp7Var2 = wp7Var3;
                            if (z31.a) {
                                lk4.b("migrate stop due to reached loaded dialogs " + oo6.D0().y0().format(max * j2));
                            }
                            i2 = -1;
                        } else {
                            z2 = z3;
                            wp7Var2 = wp7Var3;
                        }
                        messages_dialogs.messages.remove(i10);
                        i10--;
                        long E0 = hh7.E0(message4);
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) dv6Var.f(E0);
                        dv6Var.l(E0);
                        if (dialog3 != null) {
                            messages_dialogs.dialogs.remove(dialog3);
                        }
                    } else {
                        z2 = z3;
                        wp7Var2 = wp7Var3;
                    }
                    i10++;
                    nf5Var = this;
                    wp7Var3 = wp7Var2;
                    z3 = z2;
                    i = 0;
                }
                z = z3;
                wp7Var = wp7Var3;
                if (message != null && message.date < max && i4 != -1) {
                    int i13 = 0;
                    while (i13 < 2) {
                        int i14 = i13;
                        wp7Var.getUserConfig().w(i14, wp7Var.getUserConfig().N, wp7Var.getUserConfig().O, wp7Var.getUserConfig().P, wp7Var.getUserConfig().Q, wp7Var.getUserConfig().R, wp7Var.getUserConfig().S);
                        i13 = i14 + 1;
                        str = str;
                    }
                    String str2 = str;
                    if (z31.a) {
                        lk4.b(str2 + oo6.D0().y0().format(max * j2));
                    }
                    i3 = -1;
                    queryFinalized.dispose();
                    wp7Var.getUserConfig().O = message.date;
                    peer = message.peer_id;
                    if (peer.channel_id == 0) {
                        wp7Var.getUserConfig().R = message.peer_id.channel_id;
                        wp7Var.getUserConfig().Q = 0L;
                        wp7Var.getUserConfig().P = 0L;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat = messages_dialogs.chats.get(i15);
                            if (chat.id == wp7Var.getUserConfig().R) {
                                wp7Var.getUserConfig().S = chat.access_hash;
                                break;
                            }
                            i15++;
                        }
                    } else if (peer.chat_id != 0) {
                        wp7Var.getUserConfig().Q = message.peer_id.chat_id;
                        wp7Var.getUserConfig().R = 0L;
                        wp7Var.getUserConfig().P = 0L;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat2 = messages_dialogs.chats.get(i16);
                            if (chat2.id == wp7Var.getUserConfig().Q) {
                                wp7Var.getUserConfig().S = chat2.access_hash;
                                break;
                            }
                            i16++;
                        }
                    } else if (peer.user_id != 0) {
                        wp7Var.getUserConfig().P = message.peer_id.user_id;
                        wp7Var.getUserConfig().Q = 0L;
                        wp7Var.getUserConfig().R = 0L;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= messages_dialogs.users.size()) {
                                break;
                            }
                            TLRPC.User user = messages_dialogs.users.get(i17);
                            if (user.id == wp7Var.getUserConfig().P) {
                                wp7Var.getUserConfig().S = user.access_hash;
                                break;
                            }
                            i17++;
                        }
                    }
                    wp7Var3 = wp7Var;
                    wp7Var3.a4(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
                    return;
                }
            } else {
                z = true;
                wp7Var = wp7Var3;
            }
            wp7Var3.a4(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
            return;
        } catch (Exception e4) {
            e = e4;
            z3 = z;
            lk4.g(e, z3);
            an.h3(new in7(wp7Var3, (byte) 11));
            return;
        }
        i3 = i2;
        queryFinalized.dispose();
        wp7Var.getUserConfig().O = message.date;
        peer = message.peer_id;
        if (peer.channel_id == 0) {
        }
        wp7Var3 = wp7Var;
    }

    private final void b() {
        fy8 fy8Var = (fy8) this.c;
        qx1 qx1Var = ((bo1) this.d).b;
        int i = qx1.Yd;
        int i2 = this.b;
        qx1Var.eb(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        fy8Var.b(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:270:0x0624, code lost:
    
        if (r9 == null) goto L220;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        long j = 0;
        byte b = 10;
        SQLiteCursor sQLiteCursor = null;
        r9 = null;
        SQLiteCursor sQLiteCursor2 = null;
        int i = 0;
        char c = 1;
        switch (this.a) {
            case 0:
                of5 of5Var = (of5) this.c;
                k4f k4fVar = (k4f) this.d;
                int i2 = this.b;
                pf5 pf5Var = of5Var.c;
                if (pf5Var.c(k4fVar, i2)) {
                    pf5Var.f("invalid streaming JSON");
                    return;
                }
                return;
            case 1:
                nl5 nl5Var = (nl5) this.c;
                df[] dfVarArr = (df[]) this.d;
                int i3 = this.b;
                df dfVar = dfVarArr[0];
                if (dfVar != null) {
                    dfVar.setOnCancelListener(new xv0(nl5Var, i3, (byte) 6));
                    dfVarArr[0].show();
                    return;
                }
                return;
            case 2:
                rp5 rp5Var = (rp5) this.c;
                int i4 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                pca pcaVar = rp5Var.d;
                sp5 sp5Var = rp5Var.x;
                if (i4 == rp5Var.n) {
                    rp5Var.h = false;
                    TLRPC.Chat chat = sp5Var.O1;
                    ilb ilbVar = sp5Var.s1;
                    if (!xg2.T(chat)) {
                        dv6 dv6Var = pcaVar.h;
                        ArrayList arrayList2 = pcaVar.g;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        int size = arrayList.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            TLObject tLObject = (TLObject) arrayList.get(i5);
                            if (tLObject instanceof TLRPC.ChatParticipant) {
                                dv6Var.k(((TLRPC.ChatParticipant) tLObject).user_id, tLObject);
                            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                                dv6Var.k(hh7.F1(((TLRPC.ChannelParticipant) tLObject).peer), tLObject);
                            }
                        }
                        pcaVar.i();
                    }
                    int i6 = rp5Var.f - 1;
                    boolean z = ilbVar.getVisibility() == 0;
                    rp5Var.f();
                    if (rp5Var.f > i6) {
                        sp5Var.F0(i6);
                    }
                    if (rp5Var.h || pcaVar.e() || !sp5Var.m1.Z0()) {
                        return;
                    }
                    ilbVar.e(false, z);
                    return;
                }
                return;
            case 3:
                er5 er5Var = (er5) this.c;
                int i7 = this.b;
                String str2 = (String) this.d;
                ArrayList arrayList3 = er5Var.U;
                int i8 = er5Var.T;
                if (i7 == er5Var.Z) {
                    String str3 = (er5Var.h0[0] ? "$" : "#") + er5Var.e0;
                    bob bobVar = er5Var.W;
                    if (bobVar == null || !TextUtils.equals(bobVar.C, str3)) {
                        er5Var.W = new bob(i8, null, str3);
                    }
                    if (er5Var.W.i.size() <= 0) {
                        er5Var.W.p(4, true);
                    }
                    er5Var.V = true;
                    zxc zxcVar = new zxc();
                    zxcVar.flags |= 1;
                    er5Var.e0 = str2;
                    zxcVar.hashtag = str2;
                    zxcVar.limit = 10;
                    if (arrayList3.isEmpty()) {
                        zxcVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        hh7 hh7Var = (hh7) w50.g(1, arrayList3);
                        zxcVar.offset_rate = er5Var.f0;
                        zxcVar.offset_peer = wp7.w1(i8).q1(hh7Var.k.peer_id);
                    }
                    er5Var.a0 = ConnectionsManager.getInstance(i8).sendRequest(zxcVar, new io7((Object) er5Var, i7, (Object) str3, (byte) 8));
                    return;
                }
                return;
            case 4:
                pb6 pb6Var = (pb6) this.c;
                n31 n31Var = (n31) this.d;
                int i9 = this.b;
                if (pb6Var.A0.getCurrentBrush() instanceof n31) {
                    pb6Var.O0 = true;
                }
                pb6Var.s(n31Var);
                db8 db8Var = pb6Var.X0;
                int i10 = db8Var.d + 1;
                db8Var.a(i10);
                an.Q3(db8Var.a[i10], i9);
                db8Var.e = true;
                return;
            case 5:
                int i11 = this.b;
                int[] iArr = (int[]) this.c;
                fc6 fc6Var = (fc6) this.d;
                String str4 = LaunchActivity.I1;
                ConnectionsManager.getInstance(i11).cancelRequest(iArr[0], true);
                if (fc6Var != null) {
                    fc6Var.run();
                    return;
                }
                return;
            case 6:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i12 = this.b;
                zk6 zk6Var = (zk6) this.d;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    bl6 bl6Var = (bl6) it.next();
                    if (!bl6Var.d) {
                        if (i12 != -1) {
                            bl6Var.b.b(i12);
                        }
                        bl6Var.c = true;
                        zk6Var.invoke(bl6Var.a);
                    }
                }
                return;
            case 7:
                d17 d17Var = (d17) this.c;
                voa voaVar = (voa) this.d;
                int i13 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                String str5 = d17Var.b;
                if (str5 != null && !str5.isEmpty()) {
                    voaVar.b = d17Var.b;
                    voaVar.M = true;
                    if (d17Var.c != null) {
                        voaVar.N = new ArrayList();
                        while (true) {
                            int i14 = i + 1;
                            if (i14 < d17Var.c.length) {
                                TLRPC.TL_transcriptionTimestamp tL_transcriptionTimestamp = new TLRPC.TL_transcriptionTimestamp();
                                int[] iArr2 = d17Var.c;
                                tL_transcriptionTimestamp.offset = iArr2[i];
                                tL_transcriptionTimestamp.time_ms = iArr2[i14];
                                voaVar.N.add(tL_transcriptionTimestamp);
                                i += 2;
                            }
                        }
                    }
                }
                xoa.B(i13).q0(voaVar);
                return;
            case 8:
                c57 c57Var = (c57) this.c;
                int i15 = this.b;
                ege egeVar = (ege) this.d;
                ArrayList arrayList4 = new ArrayList();
                try {
                    sQLiteCursor = c57Var.getMessagesStorage().b.queryFinalized("SELECT data, date, hash FROM stickers_v2 WHERE id = " + (i15 + 1), new Object[0]);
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
                        j = c57.t(arrayList4);
                    }
                } catch (Throwable th) {
                    try {
                        lk4.g(th, true);
                        break;
                    } finally {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                    }
                }
                sQLiteCursor.dispose();
                c57Var.C1(i15, arrayList4, true, i, j, new nx3(egeVar, arrayList4, (byte) 1));
                return;
            case 9:
                c57 c57Var2 = (c57) this.c;
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = (TLRPC.TL_help_premiumPromo) this.d;
                int i17 = this.b;
                try {
                    if (tL_help_premiumPromo != null) {
                        c57Var2.getMessagesStorage().b.executeFast("DELETE FROM premium_promo").stepThis().dispose();
                        SQLitePreparedStatement executeFast = c57Var2.getMessagesStorage().b.executeFast("REPLACE INTO premium_promo VALUES(?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_help_premiumPromo.getObjectSize());
                        tL_help_premiumPromo.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i17);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = c57Var2.getMessagesStorage().b.executeFast("UPDATE premium_promo SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i17);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 10:
                w47 w47Var = (w47) this.c;
                w47 w47Var2 = (w47) this.d;
                int i18 = this.b;
                SparseArray sparseArray = w47Var.w.getMessagesStorage().h;
                ArrayList arrayList5 = (ArrayList) sparseArray.get(i18);
                if (arrayList5 != null) {
                    arrayList5.remove(w47Var2);
                    if (arrayList5.isEmpty()) {
                        sparseArray.remove(i18);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ls1 ls1Var = (ls1) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i19 = this.b;
                if (tLObject2 instanceof TLRPC.User) {
                    ls1Var.a = (TLRPC.User) tLObject2;
                    wp7.w1(i19).p4(ls1Var.a, false, false);
                }
                ht4 ht4Var = ls1Var.c;
                nj6 nj6Var = ls1Var.b;
                ls1Var.setEnabled(ls1Var.a != null);
                TLRPC.User user = ls1Var.a;
                if (user != null) {
                    nj6Var.setText(an.S2(oo6.a0(null, null, 2131748238, nee.r(user)), -1, 2, new hv((Object) ls1Var, user.id, (byte) 20), null));
                }
                nj6Var.animate().alpha(1.0f).setDuration(220L).start();
                ht4Var.animate().alpha(0.0f).setDuration(220L).setListener(new op4(ht4Var)).start();
                return;
            case 12:
                wp7 wp7Var = (wp7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i20 = this.b;
                if (tLObject3 != null) {
                    wp7Var.p2--;
                    TLRPC.TL_peerNotifySettings tL_peerNotifySettings = (TLRPC.TL_peerNotifySettings) tLObject3;
                    SharedPreferences.Editor edit = wp7Var.c4.edit();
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
                    wp7Var.getNotificationsController().k0.a(tL_peerNotifySettings.android_sound, edit, 0L, 0L, i20);
                    edit.apply();
                    if (wp7Var.p2 == 0) {
                        wp7Var.getUserConfig().W = true;
                        wp7Var.getUserConfig().u(false);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                a();
                return;
            case 14:
                wp7 wp7Var2 = (wp7) this.c;
                int i22 = this.b;
                e eVar = (e) this.d;
                wp7Var2.getConnectionsManager().cancelRequest(i22, true);
                eVar.setVisibleDialog(null);
                return;
            case 15:
                fp7 fp7Var = (fp7) this.c;
                int i23 = this.b;
                HashMap hashMap = (HashMap) this.d;
                ArrayList arrayList6 = fp7Var.b;
                arrayList6.clear();
                fp7Var.f = -1;
                fp7Var.g = -1;
                for (int i24 = 0; i24 < i23; i24++) {
                    arrayList6.add(null);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    arrayList6.set(((Integer) entry.getKey()).intValue(), (TLRPC.Photo) entry.getValue());
                }
                fp7Var.h.getNotificationCenter().k(q28.k3, fp7Var);
                fp7Var.a(0, 80);
                return;
            case 16:
                ((ms7) this.c).getNotificationCenter().k(q28.t1, (Long) this.d, Integer.valueOf(this.b), Boolean.TRUE);
                return;
            case 17:
                ms7 ms7Var = (ms7) this.c;
                int i25 = this.b;
                e91 e91Var = (e91) this.d;
                hs7 hs7Var = new hs7();
                try {
                    try {
                        SQLiteCursor queryFinalized = ms7Var.b.queryFinalized("SELECT offset_pos, read_pos, updated_at FROM news_feed_state WHERE feed_type = " + i25, new Object[0]);
                        try {
                            if (queryFinalized.next()) {
                                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    hs7Var.d = a2c.a(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    byteBufferValue2.reuse();
                                }
                                NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(1);
                                if (byteBufferValue3 != null) {
                                    hs7Var.e = a2c.a(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                    byteBufferValue3.reuse();
                                }
                                hs7Var.f = queryFinalized.longValue(2);
                            }
                            queryFinalized.dispose();
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            SQLiteCursor queryFinalized2 = ms7Var.b.queryFinalized("SELECT data FROM news_feed_messages WHERE feed_type = " + i25 + " ORDER BY pos ASC", new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    NativeByteBuffer byteBufferValue4 = queryFinalized2.byteBufferValue(0);
                                    if (byteBufferValue4 != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                        byteBufferValue4.reuse();
                                        if (TLdeserialize != null && !(TLdeserialize instanceof TLRPC.TL_messageEmpty) && TLdeserialize.peer_id != null) {
                                            hs7Var.a.add(TLdeserialize);
                                            ms7.b(TLdeserialize.peer_id, arrayList7, arrayList8);
                                            ms7.d(TLdeserialize, arrayList7, arrayList8, null);
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLiteCursor2 = queryFinalized2;
                                    ms7Var.p(e, true);
                                    an.h3(new qq7(e91Var, hs7Var, b));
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
                                ms7Var.S(TextUtils.join(",", arrayList8), hs7Var.c);
                            }
                            if (!arrayList7.isEmpty()) {
                                ms7Var.n0(arrayList7, hs7Var.b, false);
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
                    an.h3(new qq7(e91Var, hs7Var, b));
                    return;
                } catch (Throwable th4) {
                    th = th4;
                }
                break;
            case 18:
                ((NativeInstance) this.c).lambda$onEmitJoinPayload$3(this.b, (String) this.d);
                return;
            case 19:
                ((q28) this.c).k(this.b, (Object[]) this.d);
                return;
            case 20:
                o48 o48Var = (o48) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i26 = this.b;
                o48Var.w.addAll(0, arrayList9);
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
                z88 z88Var = (z88) this.c;
                oe5 oe5Var = (oe5) this.d;
                int i27 = this.b;
                z88Var.run();
                an.h3(new kp0(an.X2(oo6.a0(null, null, 2131749428, w88.n(oe5Var.b), oo6.x(i27, true))), c == true ? 1 : 0));
                return;
            case 22:
                OpusDred.lambda$download$7((TLObject) this.c, (TLRPC.TL_error) this.d, this.b);
                return;
            case 23:
                sc8 sc8Var = (sc8) this.c;
                n31 n31Var2 = (n31) this.d;
                int i28 = this.b;
                if (sc8Var.s0.getCurrentBrush() instanceof n31) {
                    sc8Var.G0 = true;
                }
                sc8Var.s(n31Var2);
                db8 db8Var2 = sc8Var.O0;
                int i29 = db8Var2.d + 1;
                db8Var2.a(i29);
                an.Q3(db8Var2.a[i29], i28);
                db8Var2.e = true;
                return;
            case 24:
                cd8 cd8Var = (cd8) this.c;
                cd8Var.e((kua) this.d, this.b, cd8Var.h);
                cd8Var.h = null;
                return;
            case 25:
                p pVar = (p) this.c;
                int i30 = this.b;
                Intent intent2 = (Intent) this.d;
                if (i30 == -1) {
                    Parcelable.Creator<lh8> creator = lh8.CREATOR;
                    byte[] byteArrayExtra = intent2.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                    lh8 lh8Var = (lh8) (byteArrayExtra != null ? t4h.a(byteArrayExtra, creator) : null);
                    if (lh8Var == null || (str = lh8Var.h) == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject("paymentMethodData");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenizationData");
                        jSONObject2.getString(TeXSymbolParser.TYPE_ATTR);
                        String string = jSONObject2.getString("token");
                        if (pVar.O0 == null && pVar.Q0 == null) {
                            sg8 a = b8h.a(string);
                            pVar.A0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) a.c, (String) a.b);
                            xf1 xf1Var = (xf1) a.d;
                            pVar.B0 = xf1Var.c() + " *" + xf1Var.d();
                        } else {
                            TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay = new TLRPC.TL_inputPaymentCredentialsGooglePay();
                            pVar.N0 = tL_inputPaymentCredentialsGooglePay;
                            tL_inputPaymentCredentialsGooglePay.payment_token = new e1c();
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
                        lk4.g(e5, true);
                    }
                } else if (i30 == 1) {
                    int i31 = fa0.b;
                    Status status = intent2 != null ? (Status) intent2.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status") : null;
                    StringBuilder sb = new StringBuilder("android pay error ");
                    sb.append(status != null ? status.b : "");
                    lk4.d(sb.toString());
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
                ts8 ts8Var = (ts8) this.c;
                Uri uri = (Uri) this.d;
                int i32 = this.b;
                ts8Var.getClass();
                try {
                    File file = new File(uri.getPath());
                    int i33 = aee.w0;
                    Point point = an.q;
                    fo foVar = new fo(file, true, 0L, 0, null, null, null, 0L, i33, false, point.x, point.y, null, 0, true);
                    Bitmap q = foVar.q(0L, false);
                    foVar.u();
                    an.h3(new nf5((Object) ts8Var, i32, (Object) q, (byte) 27));
                    return;
                } catch (Throwable th5) {
                    lk4.g(th5, true);
                    an.h3(new vo8(ts8Var, b));
                    return;
                }
            case 27:
                ts8 ts8Var2 = (ts8) this.c;
                int i34 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                if (i34 == ts8Var2.a) {
                    ts8Var2.setImageBitmap(bitmap);
                    ts8Var2.c = true;
                    ts8Var2.b = false;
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
                    w51.b0(profileActivity).i(oo6.M0(2131753675, null)).j();
                    return;
                } else {
                    w51.b0(profileActivity).i(oo6.M0(2131743643, null)).j();
                    return;
                }
        }
    }

    public /* synthetic */ nf5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ nf5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
