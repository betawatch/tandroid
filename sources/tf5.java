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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tf5(int i, int[] iArr, mc6 mc6Var) {
        this.a = (byte) 5;
        this.b = i;
        this.c = iArr;
        this.d = mc6Var;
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
        jv6 jv6Var;
        boolean z;
        SQLiteCursor queryFinalized;
        cq7 cq7Var;
        int i3;
        TLRPC.Peer peer;
        int i4;
        String str;
        boolean z2;
        cq7 cq7Var2;
        tf5 tf5Var = this;
        cq7 cq7Var3 = (cq7) tf5Var.c;
        TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) tf5Var.d;
        boolean z3 = true;
        try {
            i = 0;
            cq7Var3.getUserConfig().y(0, cq7Var3.getUserConfig().m(0) + messages_dialogs.dialogs.size());
            message = null;
            int i5 = 0;
            while (true) {
                j = 1000;
                if (i5 >= messages_dialogs.messages.size()) {
                    break;
                }
                TLRPC.Message message2 = messages_dialogs.messages.get(i5);
                if (e41.a) {
                    rk4.b("search migrate id " + message2.id + " date " + uo6.D0().y0().format(message2.date * 1000));
                }
                if (message == null || message2.date < message.date) {
                    message = message2;
                }
                i5++;
            }
            if (e41.a) {
                rk4.b("migrate step with id " + message.id + " date " + uo6.D0().y0().format(message.date * 1000));
            }
            if (messages_dialogs.dialogs.size() >= 100) {
                i2 = message.id;
            } else {
                if (e41.a) {
                    rk4.b("migrate stop due to not 100 dialogs");
                }
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    cq7Var3.getUserConfig().w(i6, ConnectionsManager.DEFAULT_DATACENTER_ID, cq7Var3.getUserConfig().O, cq7Var3.getUserConfig().P, cq7Var3.getUserConfig().Q, cq7Var3.getUserConfig().R, cq7Var3.getUserConfig().S);
                    i6++;
                    j = j;
                }
                i2 = -1;
            }
            j2 = j;
            StringBuilder sb = new StringBuilder(messages_dialogs.dialogs.size() * 12);
            jv6Var = new jv6();
            for (int i8 = 0; i8 < messages_dialogs.dialogs.size(); i8++) {
                TLRPC.Dialog dialog = messages_dialogs.dialogs.get(i8);
                im3.w(dialog);
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(dialog.id);
                jv6Var.k(dialog.id, dialog);
            }
            SQLiteDatabase sQLiteDatabase = cq7Var3.getMessagesStorage().b;
            Locale locale = Locale.US;
            try {
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT did, folder_id FROM dialogs WHERE did IN (" + sb.toString() + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    long longValue = queryFinalized2.longValue(0);
                    int intValue = queryFinalized2.intValue(1);
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) jv6Var.f(longValue);
                    if (dialog2 != null) {
                        if (dialog2.folder_id == intValue) {
                            messages_dialogs.dialogs.remove(dialog2);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= messages_dialogs.messages.size()) {
                                    break;
                                }
                                TLRPC.Message message3 = messages_dialogs.messages.get(i9);
                                if (qh7.E0(message3) == longValue) {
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
                    jv6Var.l(longValue);
                }
                queryFinalized2.dispose();
                if (e41.a) {
                    rk4.b("migrate found missing dialogs " + messages_dialogs.dialogs.size());
                }
                queryFinalized = cq7Var3.getMessagesStorage().b.queryFinalized("SELECT min(date) FROM dialogs WHERE date != 0 AND did >> 32 NOT IN (536870912, 1073741824)", new Object[0]);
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
                    i4 = tf5Var.b;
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
                                cq7 cq7Var4 = cq7Var3;
                                try {
                                    cq7Var3.getUserConfig().w(i12, cq7Var3.getUserConfig().N, cq7Var3.getUserConfig().O, cq7Var3.getUserConfig().P, cq7Var3.getUserConfig().Q, cq7Var4.getUserConfig().R, cq7Var4.getUserConfig().S);
                                    i11 = i12 + 1;
                                    cq7Var3 = cq7Var4;
                                    z3 = z;
                                } catch (Exception e3) {
                                    e = e3;
                                    cq7Var3 = cq7Var4;
                                    z3 = z;
                                    rk4.g(e, z3);
                                    cn.g3(new on7(cq7Var3, (byte) 11));
                                    return;
                                }
                            }
                            z2 = z3;
                            cq7Var2 = cq7Var3;
                            if (e41.a) {
                                rk4.b("migrate stop due to reached loaded dialogs " + uo6.D0().y0().format(max * j2));
                            }
                            i2 = -1;
                        } else {
                            z2 = z3;
                            cq7Var2 = cq7Var3;
                        }
                        messages_dialogs.messages.remove(i10);
                        i10--;
                        long E0 = qh7.E0(message4);
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) jv6Var.f(E0);
                        jv6Var.l(E0);
                        if (dialog3 != null) {
                            messages_dialogs.dialogs.remove(dialog3);
                        }
                    } else {
                        z2 = z3;
                        cq7Var2 = cq7Var3;
                    }
                    i10++;
                    tf5Var = this;
                    cq7Var3 = cq7Var2;
                    z3 = z2;
                    i = 0;
                }
                z = z3;
                cq7Var = cq7Var3;
                if (message != null && message.date < max && i4 != -1) {
                    int i13 = 0;
                    while (i13 < 2) {
                        int i14 = i13;
                        cq7Var.getUserConfig().w(i14, cq7Var.getUserConfig().N, cq7Var.getUserConfig().O, cq7Var.getUserConfig().P, cq7Var.getUserConfig().Q, cq7Var.getUserConfig().R, cq7Var.getUserConfig().S);
                        i13 = i14 + 1;
                        str = str;
                    }
                    String str2 = str;
                    if (e41.a) {
                        rk4.b(str2 + uo6.D0().y0().format(max * j2));
                    }
                    i3 = -1;
                    queryFinalized.dispose();
                    cq7Var.getUserConfig().O = message.date;
                    peer = message.peer_id;
                    if (peer.channel_id == 0) {
                        cq7Var.getUserConfig().R = message.peer_id.channel_id;
                        cq7Var.getUserConfig().Q = 0L;
                        cq7Var.getUserConfig().P = 0L;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat = messages_dialogs.chats.get(i15);
                            if (chat.id == cq7Var.getUserConfig().R) {
                                cq7Var.getUserConfig().S = chat.access_hash;
                                break;
                            }
                            i15++;
                        }
                    } else if (peer.chat_id != 0) {
                        cq7Var.getUserConfig().Q = message.peer_id.chat_id;
                        cq7Var.getUserConfig().R = 0L;
                        cq7Var.getUserConfig().P = 0L;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat2 = messages_dialogs.chats.get(i16);
                            if (chat2.id == cq7Var.getUserConfig().Q) {
                                cq7Var.getUserConfig().S = chat2.access_hash;
                                break;
                            }
                            i16++;
                        }
                    } else if (peer.user_id != 0) {
                        cq7Var.getUserConfig().P = message.peer_id.user_id;
                        cq7Var.getUserConfig().Q = 0L;
                        cq7Var.getUserConfig().R = 0L;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= messages_dialogs.users.size()) {
                                break;
                            }
                            TLRPC.User user = messages_dialogs.users.get(i17);
                            if (user.id == cq7Var.getUserConfig().P) {
                                cq7Var.getUserConfig().S = user.access_hash;
                                break;
                            }
                            i17++;
                        }
                    }
                    cq7Var3 = cq7Var;
                    cq7Var3.Z3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
                    return;
                }
            } else {
                z = true;
                cq7Var = cq7Var3;
            }
            cq7Var3.Z3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
            return;
        } catch (Exception e4) {
            e = e4;
            z3 = z;
            rk4.g(e, z3);
            cn.g3(new on7(cq7Var3, (byte) 11));
            return;
        }
        i3 = i2;
        queryFinalized.dispose();
        cq7Var.getUserConfig().O = message.date;
        peer = message.peer_id;
        if (peer.channel_id == 0) {
        }
        cq7Var3 = cq7Var;
    }

    private final void b() {
        ky8 ky8Var = (ky8) this.c;
        wx1 wx1Var = ((go1) this.d).b;
        int i = wx1.Xd;
        int i2 = this.b;
        wx1Var.bb(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        ky8Var.b(z);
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
                uf5 uf5Var = (uf5) this.c;
                lld lldVar = (lld) this.d;
                int i2 = this.b;
                vf5 vf5Var = uf5Var.c;
                if (vf5Var.c(lldVar, i2)) {
                    vf5Var.f("invalid streaming JSON");
                    return;
                }
                return;
            case 1:
                ul5 ul5Var = (ul5) this.c;
                ef[] efVarArr = (ef[]) this.d;
                int i3 = this.b;
                ef efVar = efVarArr[0];
                if (efVar != null) {
                    efVar.setOnCancelListener(new bw0(ul5Var, i3, (byte) 6));
                    efVarArr[0].show();
                    return;
                }
                return;
            case 2:
                yp5 yp5Var = (yp5) this.c;
                int i4 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                wca wcaVar = yp5Var.d;
                zp5 zp5Var = yp5Var.x;
                if (i4 == yp5Var.n) {
                    yp5Var.h = false;
                    TLRPC.Chat chat = zp5Var.O1;
                    plb plbVar = zp5Var.s1;
                    if (!fh2.T(chat)) {
                        jv6 jv6Var = wcaVar.h;
                        ArrayList arrayList2 = wcaVar.g;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        int size = arrayList.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            TLObject tLObject = (TLObject) arrayList.get(i5);
                            if (tLObject instanceof TLRPC.ChatParticipant) {
                                jv6Var.k(((TLRPC.ChatParticipant) tLObject).user_id, tLObject);
                            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                                jv6Var.k(qh7.F1(((TLRPC.ChannelParticipant) tLObject).peer), tLObject);
                            }
                        }
                        wcaVar.i();
                    }
                    int i6 = yp5Var.f - 1;
                    boolean z = plbVar.getVisibility() == 0;
                    yp5Var.f();
                    if (yp5Var.f > i6) {
                        zp5Var.F0(i6);
                    }
                    if (yp5Var.h || wcaVar.e() || !zp5Var.m1.Z0()) {
                        return;
                    }
                    plbVar.e(false, z);
                    return;
                }
                return;
            case 3:
                lr5 lr5Var = (lr5) this.c;
                int i7 = this.b;
                String str2 = (String) this.d;
                ArrayList arrayList3 = lr5Var.U;
                int i8 = lr5Var.T;
                if (i7 == lr5Var.Z) {
                    String str3 = (lr5Var.h0[0] ? "$" : "#") + lr5Var.e0;
                    iob iobVar = lr5Var.W;
                    if (iobVar == null || !TextUtils.equals(iobVar.C, str3)) {
                        lr5Var.W = new iob(i8, null, str3);
                    }
                    if (lr5Var.W.i.size() <= 0) {
                        lr5Var.W.p(4, true);
                    }
                    lr5Var.V = true;
                    TLMethod_channels_searchPosts tLMethod_channels_searchPosts = new TLMethod_channels_searchPosts();
                    tLMethod_channels_searchPosts.flags |= 1;
                    lr5Var.e0 = str2;
                    tLMethod_channels_searchPosts.hashtag = str2;
                    tLMethod_channels_searchPosts.limit = 10;
                    if (arrayList3.isEmpty()) {
                        tLMethod_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        qh7 qh7Var = (qh7) y50.g(1, arrayList3);
                        tLMethod_channels_searchPosts.offset_rate = lr5Var.f0;
                        tLMethod_channels_searchPosts.offset_peer = cq7.w1(i8).q1(qh7Var.k.peer_id);
                    }
                    lr5Var.a0 = ConnectionsManager.getInstance(i8).sendRequest(tLMethod_channels_searchPosts, new no7((Object) lr5Var, i7, (Object) str3, (byte) 8));
                    return;
                }
                return;
            case 4:
                wb6 wb6Var = (wb6) this.c;
                s31 s31Var = (s31) this.d;
                int i9 = this.b;
                if (wb6Var.A0.getCurrentBrush() instanceof s31) {
                    wb6Var.O0 = true;
                }
                wb6Var.s(s31Var);
                ib8 ib8Var = wb6Var.X0;
                int i10 = ib8Var.d + 1;
                ib8Var.a(i10);
                cn.P3(ib8Var.a[i10], i9);
                ib8Var.e = true;
                return;
            case 5:
                int i11 = this.b;
                int[] iArr = (int[]) this.c;
                mc6 mc6Var = (mc6) this.d;
                String str4 = LaunchActivity.I1;
                ConnectionsManager.getInstance(i11).cancelRequest(iArr[0], true);
                if (mc6Var != null) {
                    mc6Var.run();
                    return;
                }
                return;
            case 6:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i12 = this.b;
                fl6 fl6Var = (fl6) this.d;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    hl6 hl6Var = (hl6) it.next();
                    if (!hl6Var.d) {
                        if (i12 != -1) {
                            hl6Var.b.b(i12);
                        }
                        hl6Var.c = true;
                        fl6Var.invoke(hl6Var.a);
                    }
                }
                return;
            case 7:
                j17 j17Var = (j17) this.c;
                cpa cpaVar = (cpa) this.d;
                int i13 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                String str5 = j17Var.b;
                if (str5 != null && !str5.isEmpty()) {
                    cpaVar.b = j17Var.b;
                    cpaVar.M = true;
                    if (j17Var.c != null) {
                        cpaVar.N = new ArrayList();
                        while (true) {
                            int i14 = i + 1;
                            if (i14 < j17Var.c.length) {
                                TLRPC.TL_transcriptionTimestamp tL_transcriptionTimestamp = new TLRPC.TL_transcriptionTimestamp();
                                int[] iArr2 = j17Var.c;
                                tL_transcriptionTimestamp.offset = iArr2[i];
                                tL_transcriptionTimestamp.time_ms = iArr2[i14];
                                cpaVar.N.add(tL_transcriptionTimestamp);
                                i += 2;
                            }
                        }
                    }
                }
                epa.B(i13).q0(cpaVar);
                return;
            case 8:
                i57 i57Var = (i57) this.c;
                int i15 = this.b;
                cxc cxcVar = (cxc) this.d;
                ArrayList arrayList4 = new ArrayList();
                try {
                    sQLiteCursor = i57Var.getMessagesStorage().b.queryFinalized("SELECT data, date, hash FROM stickers_v2 WHERE id = " + (i15 + 1), new Object[0]);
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
                        j = i57.t(arrayList4);
                    }
                } catch (Throwable th) {
                    try {
                        rk4.g(th, true);
                        break;
                    } finally {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                    }
                }
                sQLiteCursor.dispose();
                i57Var.C1(i15, arrayList4, true, i, j, new sx3(cxcVar, arrayList4, (byte) 1));
                return;
            case 9:
                i57 i57Var2 = (i57) this.c;
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = (TLRPC.TL_help_premiumPromo) this.d;
                int i17 = this.b;
                try {
                    if (tL_help_premiumPromo != null) {
                        i57Var2.getMessagesStorage().b.executeFast("DELETE FROM premium_promo").stepThis().dispose();
                        SQLitePreparedStatement executeFast = i57Var2.getMessagesStorage().b.executeFast("REPLACE INTO premium_promo VALUES(?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_help_premiumPromo.getObjectSize());
                        tL_help_premiumPromo.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i17);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = i57Var2.getMessagesStorage().b.executeFast("UPDATE premium_promo SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i17);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 10:
                c57 c57Var = (c57) this.c;
                c57 c57Var2 = (c57) this.d;
                int i18 = this.b;
                SparseArray sparseArray = c57Var.w.getMessagesStorage().h;
                ArrayList arrayList5 = (ArrayList) sparseArray.get(i18);
                if (arrayList5 != null) {
                    arrayList5.remove(c57Var2);
                    if (arrayList5.isEmpty()) {
                        sparseArray.remove(i18);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                qs1 qs1Var = (qs1) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i19 = this.b;
                if (tLObject2 instanceof TLRPC.User) {
                    qs1Var.a = (TLRPC.User) tLObject2;
                    cq7.w1(i19).o4(qs1Var.a, false, false);
                }
                nt4 nt4Var = qs1Var.c;
                tj6 tj6Var = qs1Var.b;
                qs1Var.setEnabled(qs1Var.a != null);
                TLRPC.User user = qs1Var.a;
                if (user != null) {
                    tj6Var.setText(cn.R2(uo6.a0(null, null, 2131748238, lvc.r(user)), -1, 2, new jv((Object) qs1Var, user.id, (byte) 21), null));
                }
                tj6Var.animate().alpha(1.0f).setDuration(220L).start();
                nt4Var.animate().alpha(0.0f).setDuration(220L).setListener(new wp4(nt4Var)).start();
                return;
            case 12:
                cq7 cq7Var = (cq7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i20 = this.b;
                if (tLObject3 != null) {
                    cq7Var.p2--;
                    TLRPC.TL_peerNotifySettings tL_peerNotifySettings = (TLRPC.TL_peerNotifySettings) tLObject3;
                    SharedPreferences.Editor edit = cq7Var.c4.edit();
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
                    cq7Var.getNotificationsController().k0.a(tL_peerNotifySettings.android_sound, edit, 0L, 0L, i20);
                    edit.apply();
                    if (cq7Var.p2 == 0) {
                        cq7Var.getUserConfig().W = true;
                        cq7Var.getUserConfig().u(false);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                a();
                return;
            case 14:
                cq7 cq7Var2 = (cq7) this.c;
                int i22 = this.b;
                e eVar = (e) this.d;
                cq7Var2.getConnectionsManager().cancelRequest(i22, true);
                eVar.setVisibleDialog(null);
                return;
            case 15:
                lp7 lp7Var = (lp7) this.c;
                int i23 = this.b;
                HashMap hashMap = (HashMap) this.d;
                ArrayList arrayList6 = lp7Var.b;
                arrayList6.clear();
                lp7Var.f = -1;
                lp7Var.g = -1;
                for (int i24 = 0; i24 < i23; i24++) {
                    arrayList6.add(null);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    arrayList6.set(((Integer) entry.getKey()).intValue(), (TLRPC.Photo) entry.getValue());
                }
                lp7Var.h.getNotificationCenter().k(v28.k3, lp7Var);
                lp7Var.a(0, 80);
                return;
            case 16:
                ((qs7) this.c).getNotificationCenter().k(v28.t1, (Long) this.d, Integer.valueOf(this.b), Boolean.TRUE);
                return;
            case 17:
                qs7 qs7Var = (qs7) this.c;
                int i25 = this.b;
                j91 j91Var = (j91) this.d;
                ls7 ls7Var = new ls7();
                try {
                    try {
                        SQLiteCursor queryFinalized = qs7Var.b.queryFinalized("SELECT offset_pos, read_pos, updated_at FROM news_feed_state WHERE feed_type = " + i25, new Object[0]);
                        try {
                            if (queryFinalized.next()) {
                                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    ls7Var.d = TL_feed.FeedPosition.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    byteBufferValue2.reuse();
                                }
                                NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(1);
                                if (byteBufferValue3 != null) {
                                    ls7Var.e = TL_feed.FeedPosition.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                    byteBufferValue3.reuse();
                                }
                                ls7Var.f = queryFinalized.longValue(2);
                            }
                            queryFinalized.dispose();
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            SQLiteCursor queryFinalized2 = qs7Var.b.queryFinalized("SELECT data FROM news_feed_messages WHERE feed_type = " + i25 + " ORDER BY pos ASC", new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    NativeByteBuffer byteBufferValue4 = queryFinalized2.byteBufferValue(0);
                                    if (byteBufferValue4 != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                        byteBufferValue4.reuse();
                                        if (TLdeserialize != null && !(TLdeserialize instanceof TLRPC.TL_messageEmpty) && TLdeserialize.peer_id != null) {
                                            ls7Var.a.add(TLdeserialize);
                                            qs7.b(TLdeserialize.peer_id, arrayList7, arrayList8);
                                            qs7.d(TLdeserialize, arrayList7, arrayList8, null);
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLiteCursor3 = queryFinalized2;
                                    qs7Var.p(e, true);
                                    cn.g3(new wq7(j91Var, ls7Var, b));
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
                                qs7Var.R(TextUtils.join(",", arrayList8), ls7Var.c);
                            }
                            if (!arrayList7.isEmpty()) {
                                qs7Var.m0(arrayList7, ls7Var.b, false);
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
                cn.g3(new wq7(j91Var, ls7Var, b));
                return;
            case 18:
                ((NativeInstance) this.c).lambda$onEmitJoinPayload$3(this.b, (String) this.d);
                return;
            case 19:
                ((v28) this.c).k(this.b, (Object[]) this.d);
                return;
            case 20:
                t48 t48Var = (t48) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i26 = this.b;
                t48Var.w.addAll(0, arrayList9);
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
                e98 e98Var = (e98) this.c;
                se5 se5Var = (se5) this.d;
                int i27 = this.b;
                e98Var.run();
                cn.g3(new np0(cn.W2(uo6.a0(null, null, 2131749428, b98.n(se5Var.b), uo6.x(i27, true))), c == true ? 1 : 0));
                return;
            case 22:
                OpusDred.lambda$download$7((TLObject) this.c, (TLRPC.TL_error) this.d, this.b);
                return;
            case 23:
                xc8 xc8Var = (xc8) this.c;
                s31 s31Var2 = (s31) this.d;
                int i28 = this.b;
                if (xc8Var.s0.getCurrentBrush() instanceof s31) {
                    xc8Var.G0 = true;
                }
                xc8Var.s(s31Var2);
                ib8 ib8Var2 = xc8Var.O0;
                int i29 = ib8Var2.d + 1;
                ib8Var2.a(i29);
                cn.P3(ib8Var2.a[i29], i28);
                ib8Var2.e = true;
                return;
            case 24:
                hd8 hd8Var = (hd8) this.c;
                hd8Var.e((sua) this.d, this.b, hd8Var.h);
                hd8Var.h = null;
                return;
            case 25:
                p pVar = (p) this.c;
                int i30 = this.b;
                Intent intent2 = (Intent) this.d;
                if (i30 == -1) {
                    Parcelable.Creator<qh8> creator = qh8.CREATOR;
                    byte[] byteArrayExtra = intent2.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                    qh8 qh8Var = (qh8) (byteArrayExtra != null ? olf.a(byteArrayExtra, creator) : null);
                    if (qh8Var == null || (str = qh8Var.h) == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject("paymentMethodData");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenizationData");
                        jSONObject2.getString(TeXSymbolParser.TYPE_ATTR);
                        String string = jSONObject2.getString("token");
                        if (pVar.O0 == null && pVar.Q0 == null) {
                            xg8 a = uof.a(string);
                            pVar.A0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) a.c, (String) a.b);
                            cg1 cg1Var = (cg1) a.d;
                            pVar.B0 = cg1Var.c() + " *" + cg1Var.d();
                        } else {
                            TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay = new TLRPC.TL_inputPaymentCredentialsGooglePay();
                            pVar.N0 = tL_inputPaymentCredentialsGooglePay;
                            tL_inputPaymentCredentialsGooglePay.payment_token = new TLRPC.TL_dataJSON();
                            pVar.N0.payment_token.data = jSONObject2.toString();
                            String optString = jSONObject.optString("description");
                            if (TextUtils.isEmpty(optString)) {
                                pVar.B0 = "Android Pay";
                            } else {
                                pVar.B0 = optString;
                            }
                        }
                        pVar.p0();
                    } catch (JSONException e5) {
                        rk4.g(e5, true);
                    }
                } else if (i30 == 1) {
                    int i31 = ha0.b;
                    Status status = intent2 != null ? (Status) intent2.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status") : null;
                    StringBuilder sb = new StringBuilder("android pay error ");
                    sb.append(status != null ? status.b : "");
                    rk4.d(sb.toString());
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
                xs8 xs8Var = (xs8) this.c;
                Uri uri = (Uri) this.d;
                int i32 = this.b;
                xs8Var.getClass();
                try {
                    File file = new File(uri.getPath());
                    int i33 = yuc.w0;
                    Point point = cn.q;
                    ho hoVar = new ho(file, true, 0L, 0, null, null, null, 0L, i33, false, point.x, point.y, null, 0, true);
                    Bitmap q = hoVar.q(0L, false);
                    hoVar.u();
                    cn.g3(new tf5((Object) xs8Var, i32, (Object) q, (byte) 27));
                    return;
                } catch (Throwable th5) {
                    rk4.g(th5, true);
                    cn.g3(new uo8(xs8Var, (byte) 12));
                    return;
                }
            case 27:
                xs8 xs8Var2 = (xs8) this.c;
                int i34 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                if (i34 == xs8Var2.a) {
                    xs8Var2.setImageBitmap(bitmap);
                    xs8Var2.c = true;
                    xs8Var2.b = false;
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
                cn.g(str6);
                if (i35 == profileActivity.a3) {
                    b61.b0(profileActivity).i(uo6.M0(2131753675, null)).j();
                    return;
                } else {
                    b61.b0(profileActivity).i(uo6.M0(2131743643, null)).j();
                    return;
                }
        }
    }

    public /* synthetic */ tf5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ tf5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
