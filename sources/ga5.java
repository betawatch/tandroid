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
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tlgen.TLMethod_channels_searchPosts;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ga5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ga5(int i, int[] iArr, ek5 ek5Var) {
        this.a = (byte) 5;
        this.b = i;
        this.c = iArr;
        this.d = ek5Var;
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
        kp6 kp6Var;
        boolean z;
        SQLiteCursor queryFinalized;
        pk7 pk7Var;
        int i3;
        TLRPC.Peer peer;
        int i4;
        String str;
        boolean z2;
        pk7 pk7Var2;
        ga5 ga5Var = this;
        pk7 pk7Var3 = (pk7) ga5Var.c;
        TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) ga5Var.d;
        boolean z3 = true;
        try {
            i = 0;
            pk7Var3.getUserConfig().y(0, pk7Var3.getUserConfig().m(0) + messages_dialogs.dialogs.size());
            message = null;
            int i5 = 0;
            while (true) {
                j = 1000;
                if (i5 >= messages_dialogs.messages.size()) {
                    break;
                }
                TLRPC.Message message2 = messages_dialogs.messages.get(i5);
                if (l21.a) {
                    zf4.b("search migrate id " + message2.id + " date " + wi6.D0().y0().format(message2.date * 1000));
                }
                if (message == null || message2.date < message.date) {
                    message = message2;
                }
                i5++;
            }
            if (l21.a) {
                zf4.b("migrate step with id " + message.id + " date " + wi6.D0().y0().format(message.date * 1000));
            }
            if (messages_dialogs.dialogs.size() >= 100) {
                i2 = message.id;
            } else {
                if (l21.a) {
                    zf4.b("migrate stop due to not 100 dialogs");
                }
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    pk7Var3.getUserConfig().w(i6, ConnectionsManager.DEFAULT_DATACENTER_ID, pk7Var3.getUserConfig().L, pk7Var3.getUserConfig().M, pk7Var3.getUserConfig().N, pk7Var3.getUserConfig().O, pk7Var3.getUserConfig().P);
                    i6++;
                    j = j;
                }
                i2 = -1;
            }
            j2 = j;
            StringBuilder sb = new StringBuilder(messages_dialogs.dialogs.size() * 12);
            kp6Var = new kp6();
            for (int i8 = 0; i8 < messages_dialogs.dialogs.size(); i8++) {
                TLRPC.Dialog dialog = messages_dialogs.dialogs.get(i8);
                qi3.w(dialog);
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(dialog.id);
                kp6Var.k(dialog.id, dialog);
            }
            SQLiteDatabase sQLiteDatabase = pk7Var3.getMessagesStorage().b;
            Locale locale = Locale.US;
            try {
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT did, folder_id FROM dialogs WHERE did IN (" + sb.toString() + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    long longValue = queryFinalized2.longValue(0);
                    int intValue = queryFinalized2.intValue(1);
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) kp6Var.f(longValue);
                    if (dialog2 != null) {
                        if (dialog2.folder_id == intValue) {
                            messages_dialogs.dialogs.remove(dialog2);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= messages_dialogs.messages.size()) {
                                    break;
                                }
                                TLRPC.Message message3 = messages_dialogs.messages.get(i9);
                                if (fc7.E0(message3) == longValue) {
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
                    kp6Var.l(longValue);
                }
                queryFinalized2.dispose();
                if (l21.a) {
                    zf4.b("migrate found missing dialogs " + messages_dialogs.dialogs.size());
                }
                queryFinalized = pk7Var3.getMessagesStorage().b.queryFinalized("SELECT min(date) FROM dialogs WHERE date != 0 AND did >> 32 NOT IN (536870912, 1073741824)", new Object[0]);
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
                    i4 = ga5Var.b;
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
                                pk7 pk7Var4 = pk7Var3;
                                try {
                                    pk7Var3.getUserConfig().w(i12, pk7Var3.getUserConfig().K, pk7Var3.getUserConfig().L, pk7Var3.getUserConfig().M, pk7Var3.getUserConfig().N, pk7Var4.getUserConfig().O, pk7Var4.getUserConfig().P);
                                    i11 = i12 + 1;
                                    pk7Var3 = pk7Var4;
                                    z3 = z;
                                } catch (Exception e3) {
                                    e = e3;
                                    pk7Var3 = pk7Var4;
                                    z3 = z;
                                    zf4.g(e, z3);
                                    bm.g3(new ai7(pk7Var3, (byte) 11));
                                    return;
                                }
                            }
                            z2 = z3;
                            pk7Var2 = pk7Var3;
                            if (l21.a) {
                                zf4.b("migrate stop due to reached loaded dialogs " + wi6.D0().y0().format(max * j2));
                            }
                            i2 = -1;
                        } else {
                            z2 = z3;
                            pk7Var2 = pk7Var3;
                        }
                        messages_dialogs.messages.remove(i10);
                        i10--;
                        long E0 = fc7.E0(message4);
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) kp6Var.f(E0);
                        kp6Var.l(E0);
                        if (dialog3 != null) {
                            messages_dialogs.dialogs.remove(dialog3);
                        }
                    } else {
                        z2 = z3;
                        pk7Var2 = pk7Var3;
                    }
                    i10++;
                    ga5Var = this;
                    pk7Var3 = pk7Var2;
                    z3 = z2;
                    i = 0;
                }
                z = z3;
                pk7Var = pk7Var3;
                if (message != null && message.date < max && i4 != -1) {
                    int i13 = 0;
                    while (i13 < 2) {
                        int i14 = i13;
                        pk7Var.getUserConfig().w(i14, pk7Var.getUserConfig().K, pk7Var.getUserConfig().L, pk7Var.getUserConfig().M, pk7Var.getUserConfig().N, pk7Var.getUserConfig().O, pk7Var.getUserConfig().P);
                        i13 = i14 + 1;
                        str = str;
                    }
                    String str2 = str;
                    if (l21.a) {
                        zf4.b(str2 + wi6.D0().y0().format(max * j2));
                    }
                    i3 = -1;
                    queryFinalized.dispose();
                    pk7Var.getUserConfig().L = message.date;
                    peer = message.peer_id;
                    if (peer.channel_id == 0) {
                        pk7Var.getUserConfig().O = message.peer_id.channel_id;
                        pk7Var.getUserConfig().N = 0L;
                        pk7Var.getUserConfig().M = 0L;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat = messages_dialogs.chats.get(i15);
                            if (chat.id == pk7Var.getUserConfig().O) {
                                pk7Var.getUserConfig().P = chat.access_hash;
                                break;
                            }
                            i15++;
                        }
                    } else if (peer.chat_id != 0) {
                        pk7Var.getUserConfig().N = message.peer_id.chat_id;
                        pk7Var.getUserConfig().O = 0L;
                        pk7Var.getUserConfig().M = 0L;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat2 = messages_dialogs.chats.get(i16);
                            if (chat2.id == pk7Var.getUserConfig().N) {
                                pk7Var.getUserConfig().P = chat2.access_hash;
                                break;
                            }
                            i16++;
                        }
                    } else if (peer.user_id != 0) {
                        pk7Var.getUserConfig().M = message.peer_id.user_id;
                        pk7Var.getUserConfig().N = 0L;
                        pk7Var.getUserConfig().O = 0L;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= messages_dialogs.users.size()) {
                                break;
                            }
                            TLRPC.User user = messages_dialogs.users.get(i17);
                            if (user.id == pk7Var.getUserConfig().M) {
                                pk7Var.getUserConfig().P = user.access_hash;
                                break;
                            }
                            i17++;
                        }
                    }
                    pk7Var3 = pk7Var;
                    pk7Var3.W3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
                    return;
                }
            } else {
                z = true;
                pk7Var = pk7Var3;
            }
            pk7Var3.W3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
            return;
        } catch (Exception e4) {
            e = e4;
            z3 = z;
            zf4.g(e, z3);
            bm.g3(new ai7(pk7Var3, (byte) 11));
            return;
        }
        i3 = i2;
        queryFinalized.dispose();
        pk7Var.getUserConfig().L = message.date;
        peer = message.peer_id;
        if (peer.channel_id == 0) {
        }
        pk7Var3 = pk7Var;
    }

    private final void b() {
        ws8 ws8Var = (ws8) this.c;
        zv1 zv1Var = ((lm1) this.d).b;
        int i = zv1.Sd;
        int i2 = this.b;
        zv1Var.Sa(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        ws8Var.b(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:270:0x0621, code lost:
    
        if (r8 == null) goto L220;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        long j = 0;
        byte b = 2;
        SQLiteCursor sQLiteCursor = null;
        r8 = null;
        SQLiteCursor sQLiteCursor2 = null;
        int i = 0;
        char c = 1;
        switch (this.a) {
            case 0:
                ha5 ha5Var = (ha5) this.c;
                cdd cddVar = (cdd) this.d;
                int i2 = this.b;
                ia5 ia5Var = ha5Var.c;
                if (ia5Var.c(cddVar, i2)) {
                    ia5Var.f("invalid streaming JSON");
                    return;
                }
                return;
            case 1:
                jg5 jg5Var = (jg5) this.c;
                de[] deVarArr = (de[]) this.d;
                int i3 = this.b;
                de deVar = deVarArr[0];
                if (deVar != null) {
                    deVar.setOnCancelListener(new lu0(jg5Var, i3, (byte) 6));
                    deVarArr[0].show();
                    return;
                }
                return;
            case 2:
                ok5 ok5Var = (ok5) this.c;
                int i4 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                m6a m6aVar = ok5Var.d;
                pk5 pk5Var = ok5Var.x;
                if (i4 == ok5Var.n) {
                    ok5Var.h = false;
                    TLRPC.Chat chat = pk5Var.L1;
                    teb tebVar = pk5Var.p1;
                    if (!bf2.T(chat)) {
                        kp6 kp6Var = m6aVar.h;
                        ArrayList arrayList2 = m6aVar.g;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        int size = arrayList.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            TLObject tLObject = (TLObject) arrayList.get(i5);
                            if (tLObject instanceof TLRPC.ChatParticipant) {
                                kp6Var.k(((TLRPC.ChatParticipant) tLObject).user_id, tLObject);
                            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                                kp6Var.k(fc7.F1(((TLRPC.ChannelParticipant) tLObject).peer), tLObject);
                            }
                        }
                        m6aVar.i();
                    }
                    int i6 = ok5Var.f - 1;
                    boolean z = tebVar.getVisibility() == 0;
                    ok5Var.f();
                    if (ok5Var.f > i6) {
                        pk5Var.F0(i6);
                    }
                    if (ok5Var.h || m6aVar.e() || !pk5Var.j1.Z0()) {
                        return;
                    }
                    tebVar.e(false, z);
                    return;
                }
                return;
            case 3:
                bm5 bm5Var = (bm5) this.c;
                int i7 = this.b;
                String str2 = (String) this.d;
                ArrayList arrayList3 = bm5Var.R;
                int i8 = bm5Var.Q;
                if (i7 == bm5Var.W) {
                    String str3 = (bm5Var.e0[0] ? "$" : "#") + bm5Var.b0;
                    mhb mhbVar = bm5Var.T;
                    if (mhbVar == null || !TextUtils.equals(mhbVar.C, str3)) {
                        bm5Var.T = new mhb(i8, null, str3);
                    }
                    if (bm5Var.T.i.size() <= 0) {
                        bm5Var.T.p(4, true);
                    }
                    bm5Var.S = true;
                    TLMethod_channels_searchPosts tLMethod_channels_searchPosts = new TLMethod_channels_searchPosts();
                    tLMethod_channels_searchPosts.flags |= 1;
                    bm5Var.b0 = str2;
                    tLMethod_channels_searchPosts.hashtag = str2;
                    tLMethod_channels_searchPosts.limit = 10;
                    if (arrayList3.isEmpty()) {
                        tLMethod_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        fc7 fc7Var = (fc7) o40.h(1, arrayList3);
                        tLMethod_channels_searchPosts.offset_rate = bm5Var.c0;
                        tLMethod_channels_searchPosts.offset_peer = pk7.u1(i8).o1(fc7Var.k.peer_id);
                    }
                    bm5Var.X = ConnectionsManager.getInstance(i8).sendRequest(tLMethod_channels_searchPosts, new aj7((Object) bm5Var, i7, (Object) str3, (byte) 8));
                    return;
                }
                return;
            case 4:
                y56 y56Var = (y56) this.c;
                a21 a21Var = (a21) this.d;
                int i9 = this.b;
                if (y56Var.x0.getCurrentBrush() instanceof a21) {
                    y56Var.L0 = true;
                }
                y56Var.s(a21Var);
                v58 v58Var = y56Var.U0;
                int i10 = v58Var.d + 1;
                v58Var.a(i10);
                bm.P3(v58Var.a[i10], i9);
                v58Var.e = true;
                return;
            case 5:
                int i11 = this.b;
                int[] iArr = (int[]) this.c;
                ek5 ek5Var = (ek5) this.d;
                String str4 = LaunchActivity.G1;
                ConnectionsManager.getInstance(i11).cancelRequest(iArr[0], true);
                if (ek5Var != null) {
                    ek5Var.run();
                    return;
                }
                return;
            case 6:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i12 = this.b;
                gf6 gf6Var = (gf6) this.d;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    if6 if6Var = (if6) it.next();
                    if (!if6Var.d) {
                        if (i12 != -1) {
                            if6Var.b.b(i12);
                        }
                        if6Var.c = true;
                        gf6Var.invoke(if6Var.a);
                    }
                }
                return;
            case 7:
                vv6 vv6Var = (vv6) this.c;
                nia niaVar = (nia) this.d;
                int i13 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                String str5 = vv6Var.b;
                if (str5 != null && !str5.isEmpty()) {
                    niaVar.b = vv6Var.b;
                    niaVar.M = true;
                    if (vv6Var.c != null) {
                        niaVar.N = new ArrayList();
                        while (true) {
                            int i14 = i + 1;
                            if (i14 < vv6Var.c.length) {
                                TLRPC.TL_transcriptionTimestamp tL_transcriptionTimestamp = new TLRPC.TL_transcriptionTimestamp();
                                int[] iArr2 = vv6Var.c;
                                tL_transcriptionTimestamp.offset = iArr2[i];
                                tL_transcriptionTimestamp.time_ms = iArr2[i14];
                                niaVar.N.add(tL_transcriptionTimestamp);
                                i += 2;
                            }
                        }
                    }
                }
                pia.B(i13).q0(niaVar);
                return;
            case 8:
                uz6 uz6Var = (uz6) this.c;
                int i15 = this.b;
                cqc cqcVar = (cqc) this.d;
                ArrayList arrayList4 = new ArrayList();
                try {
                    sQLiteCursor = uz6Var.getMessagesStorage().b.queryFinalized("SELECT data, date, hash FROM stickers_v2 WHERE id = " + (i15 + 1), new Object[0]);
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
                        j = uz6.t(arrayList4);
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
                uz6Var.C1(i15, arrayList4, true, i, j, new au3(cqcVar, arrayList4, (byte) 1));
                return;
            case 9:
                uz6 uz6Var2 = (uz6) this.c;
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = (TLRPC.TL_help_premiumPromo) this.d;
                int i17 = this.b;
                try {
                    if (tL_help_premiumPromo != null) {
                        uz6Var2.getMessagesStorage().b.executeFast("DELETE FROM premium_promo").stepThis().dispose();
                        SQLitePreparedStatement executeFast = uz6Var2.getMessagesStorage().b.executeFast("REPLACE INTO premium_promo VALUES(?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_help_premiumPromo.getObjectSize());
                        tL_help_premiumPromo.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i17);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = uz6Var2.getMessagesStorage().b.executeFast("UPDATE premium_promo SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i17);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 10:
                oz6 oz6Var = (oz6) this.c;
                oz6 oz6Var2 = (oz6) this.d;
                int i18 = this.b;
                SparseArray sparseArray = oz6Var.w.getMessagesStorage().h;
                ArrayList arrayList5 = (ArrayList) sparseArray.get(i18);
                if (arrayList5 != null) {
                    arrayList5.remove(oz6Var2);
                    if (arrayList5.isEmpty()) {
                        sparseArray.remove(i18);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                uq1 uq1Var = (uq1) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i19 = this.b;
                if (tLObject2 instanceof TLRPC.User) {
                    uq1Var.a = (TLRPC.User) tLObject2;
                    pk7.u1(i19).l4(uq1Var.a, false, false);
                }
                po4 po4Var = uq1Var.c;
                ud6 ud6Var = uq1Var.b;
                uq1Var.setEnabled(uq1Var.a != null);
                TLRPC.User user = uq1Var.a;
                if (user != null) {
                    ud6Var.setText(bm.R2(wi6.a0(null, null, 2131748268, moc.r(user)), -1, 2, new hu((Object) uq1Var, user.id, (byte) 21), null));
                }
                ud6Var.animate().alpha(1.0f).setDuration(220L).start();
                po4Var.animate().alpha(0.0f).setDuration(220L).setListener(new xk4(po4Var)).start();
                return;
            case 12:
                pk7 pk7Var = (pk7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i20 = this.b;
                if (tLObject3 != null) {
                    pk7Var.m2--;
                    TLRPC.TL_peerNotifySettings tL_peerNotifySettings = (TLRPC.TL_peerNotifySettings) tLObject3;
                    SharedPreferences.Editor edit = pk7Var.Z3.edit();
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
                    pk7Var.getNotificationsController().h0.a(tL_peerNotifySettings.android_sound, edit, 0L, 0L, i20);
                    edit.apply();
                    if (pk7Var.m2 == 0) {
                        pk7Var.getUserConfig().T = true;
                        pk7Var.getUserConfig().u(false);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                a();
                return;
            case 14:
                pk7 pk7Var2 = (pk7) this.c;
                int i22 = this.b;
                e eVar = (e) this.d;
                pk7Var2.getConnectionsManager().cancelRequest(i22, true);
                eVar.setVisibleDialog(null);
                return;
            case 15:
                yj7 yj7Var = (yj7) this.c;
                int i23 = this.b;
                HashMap hashMap = (HashMap) this.d;
                ArrayList arrayList6 = yj7Var.b;
                arrayList6.clear();
                yj7Var.f = -1;
                yj7Var.g = -1;
                for (int i24 = 0; i24 < i23; i24++) {
                    arrayList6.add(null);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    arrayList6.set(((Integer) entry.getKey()).intValue(), (TLRPC.Photo) entry.getValue());
                }
                yj7Var.h.getNotificationCenter().k(xw7.k3, yj7Var);
                yj7Var.a(0, 80);
                return;
            case 16:
                ((en7) this.c).getNotificationCenter().k(xw7.t1, (Long) this.d, Integer.valueOf(this.b), Boolean.TRUE);
                return;
            case 17:
                en7 en7Var = (en7) this.c;
                int i25 = this.b;
                r71 r71Var = (r71) this.d;
                zm7 zm7Var = new zm7();
                try {
                    try {
                        SQLiteCursor queryFinalized = en7Var.b.queryFinalized("SELECT offset_pos, read_pos, updated_at FROM news_feed_state WHERE feed_type = " + i25, new Object[0]);
                        try {
                            if (queryFinalized.next()) {
                                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    zm7Var.d = TL_feed.FeedPosition.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    byteBufferValue2.reuse();
                                }
                                NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(1);
                                if (byteBufferValue3 != null) {
                                    zm7Var.e = TL_feed.FeedPosition.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                    byteBufferValue3.reuse();
                                }
                                zm7Var.f = queryFinalized.longValue(2);
                            }
                            queryFinalized.dispose();
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            SQLiteCursor queryFinalized2 = en7Var.b.queryFinalized("SELECT data FROM news_feed_messages WHERE feed_type = " + i25 + " ORDER BY pos ASC", new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    NativeByteBuffer byteBufferValue4 = queryFinalized2.byteBufferValue(0);
                                    if (byteBufferValue4 != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                        byteBufferValue4.reuse();
                                        if (TLdeserialize != null && !(TLdeserialize instanceof TLRPC.TL_messageEmpty) && TLdeserialize.peer_id != null) {
                                            zm7Var.a.add(TLdeserialize);
                                            en7.b(TLdeserialize.peer_id, arrayList7, arrayList8);
                                            en7.d(TLdeserialize, arrayList7, arrayList8, null);
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLiteCursor2 = queryFinalized2;
                                    en7Var.p(e, true);
                                    bm.g3(new im7(r71Var, zm7Var, b));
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
                                en7Var.R(TextUtils.join(",", arrayList8), zm7Var.c);
                            }
                            if (!arrayList7.isEmpty()) {
                                en7Var.m0(arrayList7, zm7Var.b, false);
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
                    bm.g3(new im7(r71Var, zm7Var, b));
                    return;
                } catch (Throwable th4) {
                    th = th4;
                }
                break;
            case 18:
                ((NativeInstance) this.c).lambda$onEmitJoinPayload$3(this.b, (String) this.d);
                return;
            case 19:
                ((xw7) this.c).k(this.b, (Object[]) this.d);
                return;
            case 20:
                vy7 vy7Var = (vy7) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i26 = this.b;
                vy7Var.w.addAll(0, arrayList9);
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
                o38 o38Var = (o38) this.c;
                h95 h95Var = (h95) this.d;
                int i27 = this.b;
                o38Var.run();
                bm.g3(new vn0(bm.W2(wi6.a0(null, null, 2131749458, l38.n(h95Var.b), wi6.x(i27, true))), c == true ? 1 : 0));
                return;
            case 22:
                OpusDred.lambda$download$7((TLObject) this.c, (TLRPC.TL_error) this.d, this.b);
                return;
            case 23:
                l78 l78Var = (l78) this.c;
                a21 a21Var2 = (a21) this.d;
                int i28 = this.b;
                if (l78Var.p0.getCurrentBrush() instanceof a21) {
                    l78Var.D0 = true;
                }
                l78Var.s(a21Var2);
                v58 v58Var2 = l78Var.L0;
                int i29 = v58Var2.d + 1;
                v58Var2.a(i29);
                bm.P3(v58Var2.a[i29], i28);
                v58Var2.e = true;
                return;
            case 24:
                v78 v78Var = (v78) this.c;
                v78Var.e((coa) this.d, this.b, v78Var.h);
                v78Var.h = null;
                return;
            case 25:
                p pVar = (p) this.c;
                int i30 = this.b;
                Intent intent2 = (Intent) this.d;
                if (i30 == -1) {
                    Parcelable.Creator<cc8> creator = cc8.CREATOR;
                    byte[] byteArrayExtra = intent2.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                    cc8 cc8Var = (cc8) (byteArrayExtra != null ? xcf.a(byteArrayExtra, creator) : null);
                    if (cc8Var == null || (str = cc8Var.h) == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject("paymentMethodData");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenizationData");
                        jSONObject2.getString(TeXSymbolParser.TYPE_ATTR);
                        String string = jSONObject2.getString("token");
                        if (pVar.L0 == null && pVar.N0 == null) {
                            on9 a = cff.a(string);
                            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) a.c, (String) a.b);
                            je1 je1Var = (je1) a.d;
                            pVar.y0 = je1Var.c() + " *" + je1Var.d();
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
                ln8 ln8Var = (ln8) this.c;
                Uri uri = (Uri) this.d;
                int i32 = this.b;
                ln8Var.getClass();
                try {
                    File file = new File(uri.getPath());
                    int i33 = znc.t0;
                    Point point = bm.q;
                    fn fnVar = new fn(file, true, 0L, 0, null, null, null, 0L, i33, false, point.x, point.y, null, 0, true);
                    Bitmap q = fnVar.q(0L, false);
                    fnVar.u();
                    bm.g3(new ga5((Object) ln8Var, i32, (Object) q, (byte) 27));
                    return;
                } catch (Throwable th5) {
                    zf4.g(th5, true);
                    bm.g3(new zm8(ln8Var, b));
                    return;
                }
            case 27:
                ln8 ln8Var2 = (ln8) this.c;
                int i34 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                if (i34 == ln8Var2.a) {
                    ln8Var2.setImageBitmap(bitmap);
                    ln8Var2.c = true;
                    ln8Var2.b = false;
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
                RectF rectF = ProfileActivity.g7;
                bm.g(str6);
                if (i35 == profileActivity.X2) {
                    j41.b0(profileActivity).i(wi6.M0(2131753707, null)).j();
                    return;
                } else {
                    j41.b0(profileActivity).i(wi6.M0(2131743671, null)).j();
                    return;
                }
        }
    }

    public /* synthetic */ ga5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ ga5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
