// default package

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.FrameLayout;
import com.google.android.gms.common.api.Status;
import j$.util.concurrent.ConcurrentHashMap;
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
import org.telegram.messenger.MediaController;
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
import org.telegram.ui.p;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rh5(int i, int[] iArr, xb6 xb6Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = xb6Var;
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
        cu6 cu6Var;
        boolean z;
        SQLiteCursor queryFinalized;
        ep7 ep7Var;
        int i3;
        TLRPC.Peer peer;
        int i4;
        String str;
        boolean z2;
        ep7 ep7Var2;
        rh5 rh5Var = this;
        ep7 ep7Var3 = (ep7) rh5Var.c;
        TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) rh5Var.d;
        boolean z3 = true;
        try {
            i = 0;
            ep7Var3.getUserConfig().y(0, ep7Var3.getUserConfig().m(0) + messages_dialogs.dialogs.size());
            message = null;
            int i5 = 0;
            while (true) {
                j = 1000;
                if (i5 >= messages_dialogs.messages.size()) {
                    break;
                }
                TLRPC.Message message2 = messages_dialogs.messages.get(i5);
                if (g31.a) {
                    pj4.b("search migrate id " + message2.id + " date " + on6.D0().y0().format(message2.date * 1000));
                }
                if (message == null || message2.date < message.date) {
                    message = message2;
                }
                i5++;
            }
            if (g31.a) {
                pj4.b("migrate step with id " + message.id + " date " + on6.D0().y0().format(message.date * 1000));
            }
            if (messages_dialogs.dialogs.size() >= 100) {
                i2 = message.id;
            } else {
                if (g31.a) {
                    pj4.b("migrate stop due to not 100 dialogs");
                }
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    ep7Var3.getUserConfig().w(i6, ConnectionsManager.DEFAULT_DATACENTER_ID, ep7Var3.getUserConfig().O, ep7Var3.getUserConfig().P, ep7Var3.getUserConfig().Q, ep7Var3.getUserConfig().R, ep7Var3.getUserConfig().S);
                    i6++;
                    j = j;
                }
                i2 = -1;
            }
            j2 = j;
            StringBuilder sb = new StringBuilder(messages_dialogs.dialogs.size() * 12);
            cu6Var = new cu6();
            for (int i8 = 0; i8 < messages_dialogs.dialogs.size(); i8++) {
                TLRPC.Dialog dialog = messages_dialogs.dialogs.get(i8);
                gl3.w(dialog);
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(dialog.id);
                cu6Var.k(dialog.id, dialog);
            }
            SQLiteDatabase sQLiteDatabase = ep7Var3.getMessagesStorage().b;
            Locale locale = Locale.US;
            try {
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT did, folder_id FROM dialogs WHERE did IN (" + sb.toString() + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    long longValue = queryFinalized2.longValue(0);
                    int intValue = queryFinalized2.intValue(1);
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) cu6Var.f(longValue);
                    if (dialog2 != null) {
                        if (dialog2.folder_id == intValue) {
                            messages_dialogs.dialogs.remove(dialog2);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= messages_dialogs.messages.size()) {
                                    break;
                                }
                                TLRPC.Message message3 = messages_dialogs.messages.get(i9);
                                if (ug7.B0(message3) == longValue) {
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
                    cu6Var.l(longValue);
                }
                queryFinalized2.dispose();
                if (g31.a) {
                    pj4.b("migrate found missing dialogs " + messages_dialogs.dialogs.size());
                }
                queryFinalized = ep7Var3.getMessagesStorage().b.queryFinalized("SELECT min(date) FROM dialogs WHERE date != 0 AND did >> 32 NOT IN (536870912, 1073741824)", new Object[0]);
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
                    i4 = rh5Var.b;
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
                                ep7 ep7Var4 = ep7Var3;
                                try {
                                    ep7Var3.getUserConfig().w(i12, ep7Var3.getUserConfig().N, ep7Var3.getUserConfig().O, ep7Var3.getUserConfig().P, ep7Var3.getUserConfig().Q, ep7Var4.getUserConfig().R, ep7Var4.getUserConfig().S);
                                    i11 = i12 + 1;
                                    ep7Var3 = ep7Var4;
                                    z3 = z;
                                } catch (Exception e3) {
                                    e = e3;
                                    ep7Var3 = ep7Var4;
                                    z3 = z;
                                    pj4.g(e, z3);
                                    cm.f3(new pm7(ep7Var3, (byte) 10));
                                    return;
                                }
                            }
                            z2 = z3;
                            ep7Var2 = ep7Var3;
                            if (g31.a) {
                                pj4.b("migrate stop due to reached loaded dialogs " + on6.D0().y0().format(max * j2));
                            }
                            i2 = -1;
                        } else {
                            z2 = z3;
                            ep7Var2 = ep7Var3;
                        }
                        messages_dialogs.messages.remove(i10);
                        i10--;
                        long B0 = ug7.B0(message4);
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) cu6Var.f(B0);
                        cu6Var.l(B0);
                        if (dialog3 != null) {
                            messages_dialogs.dialogs.remove(dialog3);
                        }
                    } else {
                        z2 = z3;
                        ep7Var2 = ep7Var3;
                    }
                    i10++;
                    rh5Var = this;
                    ep7Var3 = ep7Var2;
                    z3 = z2;
                    i = 0;
                }
                z = z3;
                ep7Var = ep7Var3;
                if (message != null && message.date < max && i4 != -1) {
                    int i13 = 0;
                    while (i13 < 2) {
                        int i14 = i13;
                        ep7Var.getUserConfig().w(i14, ep7Var.getUserConfig().N, ep7Var.getUserConfig().O, ep7Var.getUserConfig().P, ep7Var.getUserConfig().Q, ep7Var.getUserConfig().R, ep7Var.getUserConfig().S);
                        i13 = i14 + 1;
                        str = str;
                    }
                    String str2 = str;
                    if (g31.a) {
                        pj4.b(str2 + on6.D0().y0().format(max * j2));
                    }
                    i3 = -1;
                    queryFinalized.dispose();
                    ep7Var.getUserConfig().O = message.date;
                    peer = message.peer_id;
                    if (peer.channel_id == 0) {
                        ep7Var.getUserConfig().R = message.peer_id.channel_id;
                        ep7Var.getUserConfig().Q = 0L;
                        ep7Var.getUserConfig().P = 0L;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat = messages_dialogs.chats.get(i15);
                            if (chat.id == ep7Var.getUserConfig().R) {
                                ep7Var.getUserConfig().S = chat.access_hash;
                                break;
                            }
                            i15++;
                        }
                    } else if (peer.chat_id != 0) {
                        ep7Var.getUserConfig().Q = message.peer_id.chat_id;
                        ep7Var.getUserConfig().R = 0L;
                        ep7Var.getUserConfig().P = 0L;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat2 = messages_dialogs.chats.get(i16);
                            if (chat2.id == ep7Var.getUserConfig().Q) {
                                ep7Var.getUserConfig().S = chat2.access_hash;
                                break;
                            }
                            i16++;
                        }
                    } else if (peer.user_id != 0) {
                        ep7Var.getUserConfig().P = message.peer_id.user_id;
                        ep7Var.getUserConfig().Q = 0L;
                        ep7Var.getUserConfig().R = 0L;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= messages_dialogs.users.size()) {
                                break;
                            }
                            TLRPC.User user = messages_dialogs.users.get(i17);
                            if (user.id == ep7Var.getUserConfig().P) {
                                ep7Var.getUserConfig().S = user.access_hash;
                                break;
                            }
                            i17++;
                        }
                    }
                    ep7Var3 = ep7Var;
                    ep7Var3.U3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
                    return;
                }
            } else {
                z = true;
                ep7Var = ep7Var3;
            }
            ep7Var3.U3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
            return;
        } catch (Exception e4) {
            e = e4;
            z3 = z;
            pj4.g(e, z3);
            cm.f3(new pm7(ep7Var3, (byte) 10));
            return;
        }
        i3 = i2;
        queryFinalized.dispose();
        ep7Var.getUserConfig().O = message.date;
        peer = message.peer_id;
        if (peer.channel_id == 0) {
        }
        ep7Var3 = ep7Var;
    }

    private final void b() {
        ks8 ks8Var = (ks8) this.c;
        Uri uri = (Uri) this.d;
        int i = this.b;
        ks8Var.getClass();
        try {
            File file = new File(uri.getPath());
            int i2 = ztc.w0;
            Point point = cm.q;
            gn gnVar = new gn(file, true, 0L, 0, null, null, null, 0L, i2, false, point.x, point.y, null, 0, true);
            Bitmap q = gnVar.q(0L, false);
            gnVar.u();
            cm.f3(new rh5((Object) ks8Var, i, (Object) q, (byte) 28));
        } catch (Throwable th) {
            pj4.g(th, true);
            cm.f3(new pr8(ks8Var, (byte) 4));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:278:0x062d, code lost:
    
        if (r7 == null) goto L229;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        byte b = 8;
        SQLiteCursor sQLiteCursor = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        int i = 0;
        int i2 = 0;
        r8 = 0;
        int i3 = 0;
        char c = 1;
        switch (this.a) {
            case 0:
                rk5 rk5Var = (rk5) this.c;
                ee[] eeVarArr = (ee[]) this.d;
                int i4 = this.b;
                ee eeVar = eeVarArr[0];
                if (eeVar != null) {
                    eeVar.setOnCancelListener(new dv0(rk5Var, i4, (byte) 6));
                    eeVarArr[0].show();
                    return;
                }
                return;
            case 1:
                vo5 vo5Var = (vo5) this.c;
                int i5 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                ica icaVar = vo5Var.d;
                wo5 wo5Var = vo5Var.x;
                if (i5 == vo5Var.n) {
                    vo5Var.h = false;
                    TLRPC.Chat chat = wo5Var.O1;
                    rkb rkbVar = wo5Var.s1;
                    if (!dg2.T(chat)) {
                        cu6 cu6Var = icaVar.h;
                        ArrayList arrayList2 = icaVar.g;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            TLObject tLObject = (TLObject) arrayList.get(i6);
                            if (tLObject instanceof TLRPC.ChatParticipant) {
                                cu6Var.k(((TLRPC.ChatParticipant) tLObject).user_id, tLObject);
                            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                                cu6Var.k(ug7.C1(((TLRPC.ChannelParticipant) tLObject).peer), tLObject);
                            }
                        }
                        icaVar.i();
                    }
                    int i7 = vo5Var.f - 1;
                    boolean z = rkbVar.getVisibility() == 0;
                    vo5Var.f();
                    if (vo5Var.f > i7) {
                        wo5Var.E0(i7);
                    }
                    if (vo5Var.h || icaVar.e() || !wo5Var.m1.Y0()) {
                        return;
                    }
                    rkbVar.e(false, z);
                    return;
                }
                return;
            case 2:
                iq5 iq5Var = (iq5) this.c;
                int i8 = this.b;
                String str2 = (String) this.d;
                ArrayList arrayList3 = iq5Var.U;
                int i9 = iq5Var.T;
                if (i8 == iq5Var.Z) {
                    String str3 = (iq5Var.h0[0] ? "$" : "#") + iq5Var.e0;
                    jnb jnbVar = iq5Var.W;
                    if (jnbVar == null || !TextUtils.equals(jnbVar.C, str3)) {
                        iq5Var.W = new jnb(i9, null, str3);
                    }
                    if (iq5Var.W.i.size() <= 0) {
                        iq5Var.W.p(4, true);
                    }
                    iq5Var.V = true;
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    iq5Var.e0 = str2;
                    tL_channels_searchPosts.hashtag = str2;
                    tL_channels_searchPosts.limit = 10;
                    if (arrayList3.isEmpty()) {
                        tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        ug7 ug7Var = (ug7) y40.g(1, arrayList3);
                        tL_channels_searchPosts.offset_rate = iq5Var.f0;
                        tL_channels_searchPosts.offset_peer = ep7.s1(i9).m1(ug7Var.k.peer_id);
                    }
                    iq5Var.a0 = ConnectionsManager.getInstance(i9).sendRequest(tL_channels_searchPosts, new qn7(iq5Var, i8, str3, b));
                    return;
                }
                return;
            case 3:
                ra6 ra6Var = (ra6) this.c;
                u21 u21Var = (u21) this.d;
                int i10 = this.b;
                if (ra6Var.A0.getCurrentBrush() instanceof u21) {
                    ra6Var.O0 = true;
                }
                ra6Var.s(u21Var);
                ta8 ta8Var = ra6Var.X0;
                int i11 = ta8Var.d + 1;
                ta8Var.a(i11);
                cm.O3(ta8Var.a[i11], i10);
                ta8Var.e = true;
                return;
            case 4:
                int i12 = this.b;
                int[] iArr = (int[]) this.c;
                xb6 xb6Var = (xb6) this.d;
                String str4 = LaunchActivity.G1;
                ConnectionsManager.getInstance(i12).cancelRequest(iArr[0], true);
                if (xb6Var != null) {
                    xb6Var.run();
                    return;
                }
                return;
            case 5:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i13 = this.b;
                yj6 yj6Var = (yj6) this.d;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    ak6 ak6Var = (ak6) it.next();
                    if (!ak6Var.d) {
                        if (i13 != -1) {
                            ak6Var.b.b(i13);
                        }
                        ak6Var.c = true;
                        yj6Var.invoke(ak6Var.a);
                    }
                }
                return;
            case 6:
                n07 n07Var = (n07) this.c;
                loa loaVar = (loa) this.d;
                int i14 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                String str5 = n07Var.b;
                if (str5 != null && !str5.isEmpty()) {
                    loaVar.b = n07Var.b;
                    loaVar.M = true;
                    if (n07Var.c != null) {
                        loaVar.N = new ArrayList();
                        while (true) {
                            int i15 = i + 1;
                            if (i15 < n07Var.c.length) {
                                TLRPC.TL_transcriptionTimestamp tL_transcriptionTimestamp = new TLRPC.TL_transcriptionTimestamp();
                                int[] iArr2 = n07Var.c;
                                tL_transcriptionTimestamp.offset = iArr2[i];
                                tL_transcriptionTimestamp.time_ms = iArr2[i15];
                                loaVar.N.add(tL_transcriptionTimestamp);
                                i += 2;
                            }
                        }
                    }
                }
                noa.B(i14).q0(loaVar);
                return;
            case 7:
                l47 l47Var = (l47) this.c;
                int i16 = this.b;
                yvc yvcVar = (yvc) this.d;
                ArrayList arrayList4 = new ArrayList();
                long j = 0;
                try {
                    sQLiteCursor = l47Var.getMessagesStorage().b.queryFinalized("SELECT data, date, hash FROM stickers_v2 WHERE id = " + (i16 + 1), new Object[0]);
                    if (sQLiteCursor.next()) {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            int readInt32 = byteBufferValue.readInt32(false);
                            for (int i17 = 0; i17 < readInt32; i17++) {
                                arrayList4.add(TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false));
                            }
                            byteBufferValue.reuse();
                        }
                        i3 = sQLiteCursor.intValue(1);
                        j = l47.s(arrayList4);
                    }
                } catch (Throwable th) {
                    try {
                        pj4.g(th, true);
                        break;
                    } finally {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                    }
                }
                sQLiteCursor.dispose();
                l47Var.B1(i16, arrayList4, true, i3, j, new nw3(yvcVar, arrayList4, (byte) 1));
                return;
            case 8:
                l47 l47Var2 = (l47) this.c;
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = (TLRPC.TL_help_premiumPromo) this.d;
                int i18 = this.b;
                try {
                    if (tL_help_premiumPromo != null) {
                        l47Var2.getMessagesStorage().b.executeFast("DELETE FROM premium_promo").stepThis().dispose();
                        SQLitePreparedStatement executeFast = l47Var2.getMessagesStorage().b.executeFast("REPLACE INTO premium_promo VALUES(?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_help_premiumPromo.getObjectSize());
                        tL_help_premiumPromo.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i18);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = l47Var2.getMessagesStorage().b.executeFast("UPDATE premium_promo SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i18);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 9:
                f47 f47Var = (f47) this.c;
                f47 f47Var2 = (f47) this.d;
                int i19 = this.b;
                SparseArray sparseArray = f47Var.w.getMessagesStorage().h;
                ArrayList arrayList5 = (ArrayList) sparseArray.get(i19);
                if (arrayList5 != null) {
                    arrayList5.remove(f47Var2);
                    if (arrayList5.isEmpty()) {
                        sparseArray.remove(i19);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                tr1 tr1Var = (tr1) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i20 = this.b;
                if (tLObject2 instanceof TLRPC.User) {
                    tr1Var.a = (TLRPC.User) tLObject2;
                    ep7.s1(i20).j4(tr1Var.a, false, false);
                }
                js4 js4Var = tr1Var.c;
                mi6 mi6Var = tr1Var.b;
                tr1Var.setEnabled(tr1Var.a != null);
                TLRPC.User user = tr1Var.a;
                if (user != null) {
                    mi6Var.setText(cm.Q2(on6.a0(null, null, 2131748281, muc.r(user)), -1, 2, new ju((Object) tr1Var, user.id, (byte) 21), null));
                }
                mi6Var.animate().alpha(1.0f).setDuration(220L).start();
                js4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ro4(js4Var)).start();
                return;
            case 11:
                ep7 ep7Var = (ep7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i21 = this.b;
                if (tLObject3 != null) {
                    ep7Var.p2--;
                    TLRPC.TL_peerNotifySettings tL_peerNotifySettings = (TLRPC.TL_peerNotifySettings) tLObject3;
                    SharedPreferences.Editor edit = ep7Var.c4.edit();
                    int i22 = tL_peerNotifySettings.flags & 1;
                    if (i21 == 0) {
                        if (i22 != 0) {
                            edit.putBoolean("EnablePreviewGroup", tL_peerNotifySettings.show_previews);
                        }
                        if ((tL_peerNotifySettings.flags & 4) != 0) {
                            edit.putInt("EnableGroup2", tL_peerNotifySettings.mute_until);
                        }
                    } else if (i21 == 1) {
                        if (i22 != 0) {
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
                        if (i22 != 0) {
                            edit.putBoolean("EnablePreviewChannel", tL_peerNotifySettings.show_previews);
                        }
                        if ((tL_peerNotifySettings.flags & 4) != 0) {
                            edit.putInt("EnableChannel2", tL_peerNotifySettings.mute_until);
                        }
                    }
                    ep7Var.getNotificationsController().k0.a(tL_peerNotifySettings.android_sound, edit, 0L, 0L, i21);
                    edit.apply();
                    if (ep7Var.p2 == 0) {
                        ep7Var.getUserConfig().W = true;
                        ep7Var.getUserConfig().u(false);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                a();
                return;
            case 13:
                ep7 ep7Var2 = (ep7) this.c;
                int i23 = this.b;
                e eVar = (e) this.d;
                ep7Var2.getConnectionsManager().cancelRequest(i23, true);
                eVar.setVisibleDialog(null);
                return;
            case 14:
                no7 no7Var = (no7) this.c;
                int i24 = this.b;
                HashMap hashMap = (HashMap) this.d;
                ArrayList arrayList6 = no7Var.b;
                arrayList6.clear();
                no7Var.f = -1;
                no7Var.g = -1;
                for (int i25 = 0; i25 < i24; i25++) {
                    arrayList6.add(null);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    arrayList6.set(((Integer) entry.getKey()).intValue(), (TLRPC.Photo) entry.getValue());
                }
                no7Var.h.getNotificationCenter().k(v18.h3, no7Var);
                no7Var.a(0, 80);
                return;
            case 15:
                ((sr7) this.c).getNotificationCenter().k(v18.t1, (Long) this.d, Integer.valueOf(this.b), Boolean.TRUE);
                return;
            case 16:
                sr7 sr7Var = (sr7) this.c;
                int i26 = this.b;
                is0 is0Var = (is0) this.d;
                nr7 nr7Var = new nr7();
                try {
                    try {
                        SQLiteCursor queryFinalized = sr7Var.b.queryFinalized("SELECT offset_pos, read_pos, updated_at FROM news_feed_state WHERE feed_type = " + i26, new Object[0]);
                        try {
                            if (queryFinalized.next()) {
                                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    nr7Var.d = TL_feed.FeedPosition.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    byteBufferValue2.reuse();
                                }
                                NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(1);
                                if (byteBufferValue3 != null) {
                                    nr7Var.e = TL_feed.FeedPosition.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                    byteBufferValue3.reuse();
                                }
                                queryFinalized.longValue(2);
                            }
                            queryFinalized.dispose();
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            SQLiteCursor queryFinalized2 = sr7Var.b.queryFinalized("SELECT data FROM news_feed_messages WHERE feed_type = " + i26 + " ORDER BY pos ASC", new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    NativeByteBuffer byteBufferValue4 = queryFinalized2.byteBufferValue(0);
                                    if (byteBufferValue4 != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                        byteBufferValue4.reuse();
                                        if (TLdeserialize != null && !(TLdeserialize instanceof TLRPC.TL_messageEmpty) && TLdeserialize.peer_id != null) {
                                            nr7Var.a.add(TLdeserialize);
                                            sr7.b(TLdeserialize.peer_id, arrayList7, arrayList8);
                                            sr7.d(TLdeserialize, arrayList7, arrayList8, null);
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLiteCursor3 = queryFinalized2;
                                    sr7Var.p(e, true);
                                    cm.f3(new dq7(is0Var, nr7Var, b));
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
                                sr7Var.R(TextUtils.join(",", arrayList8), nr7Var.c);
                            }
                            if (!arrayList7.isEmpty()) {
                                sr7Var.m0(arrayList7, nr7Var.b, false);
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
                cm.f3(new dq7(is0Var, nr7Var, b));
                return;
            case 17:
                ((NativeInstance) this.c).lambda$onEmitJoinPayload$3(this.b, (String) this.d);
                return;
            case 18:
                nr7 nr7Var2 = (nr7) this.c;
                int i27 = this.b;
                pp4 pp4Var = (pp4) this.d;
                HashMap hashMap2 = new HashMap();
                HashMap hashMap3 = new HashMap();
                ArrayList arrayList9 = nr7Var2.b;
                ArrayList arrayList10 = nr7Var2.a;
                int size2 = arrayList9.size();
                int i28 = 0;
                while (i28 < size2) {
                    Object obj = arrayList9.get(i28);
                    i28++;
                    TLRPC.User user2 = (TLRPC.User) obj;
                    hashMap2.put(Long.valueOf(user2.id), user2);
                }
                ArrayList arrayList11 = nr7Var2.c;
                int size3 = arrayList11.size();
                int i29 = 0;
                while (i29 < size3) {
                    Object obj2 = arrayList11.get(i29);
                    i29++;
                    TLRPC.Chat chat2 = (TLRPC.Chat) obj2;
                    hashMap3.put(Long.valueOf(chat2.id), chat2);
                }
                ArrayList arrayList12 = new ArrayList(arrayList10.size());
                int size4 = arrayList10.size();
                while (i2 < size4) {
                    Object obj3 = arrayList10.get(i2);
                    i2++;
                    arrayList12.add(new ug7(i27, (TLRPC.Message) obj3, (AbstractMap) hashMap2, (AbstractMap) hashMap3, false, false));
                }
                cm.f3(new uf6(i27, pp4Var, nr7Var2, arrayList12));
                return;
            case 19:
                ((pz7) this.c).v0(this.b, (pp4) this.d);
                return;
            case 20:
                ((v18) this.c).k(this.b, (Object[]) this.d);
                return;
            case 21:
                t38 t38Var = (t38) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                int i30 = this.b;
                t38Var.w.addAll(0, arrayList13);
                if (a.x || !a.w) {
                    if (i30 == 3 || ((i30 == 1 && a.w) || (i30 == 2 && !a.w))) {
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
            case 22:
                m88 m88Var = (m88) this.c;
                nd5 nd5Var = (nd5) this.d;
                int i31 = this.b;
                m88Var.run();
                cm.f3(new oo0(cm.V2(on6.a0(null, null, 2131749471, j88.n(nd5Var.b), on6.x(i31, true))), c == true ? 1 : 0));
                return;
            case 23:
                OpusDred.lambda$download$7((TLObject) this.c, (TLRPC.TL_error) this.d, this.b);
                return;
            case 24:
                ic8 ic8Var = (ic8) this.c;
                u21 u21Var2 = (u21) this.d;
                int i32 = this.b;
                if (ic8Var.s0.getCurrentBrush() instanceof u21) {
                    ic8Var.G0 = true;
                }
                ic8Var.s(u21Var2);
                ta8 ta8Var2 = ic8Var.O0;
                int i33 = ta8Var2.d + 1;
                ta8Var2.a(i33);
                cm.O3(ta8Var2.a[i33], i32);
                ta8Var2.e = true;
                return;
            case 25:
                sc8 sc8Var = (sc8) this.c;
                sc8Var.e((cua) this.d, this.b, sc8Var.h);
                sc8Var.h = null;
                return;
            case 26:
                p pVar = (p) this.c;
                int i34 = this.b;
                Intent intent2 = (Intent) this.d;
                if (i34 == -1) {
                    Parcelable.Creator<eh8> creator = eh8.CREATOR;
                    byte[] byteArrayExtra = intent2.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                    eh8 eh8Var = (eh8) (byteArrayExtra != null ? jkf.a(byteArrayExtra, creator) : null);
                    if (eh8Var == null || (str = eh8Var.h) == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject("paymentMethodData");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenizationData");
                        jSONObject2.getString(TeXSymbolParser.TYPE_ATTR);
                        String string = jSONObject2.getString("token");
                        if (pVar.O0 == null && pVar.Q0 == null) {
                            e29 a = nnf.a(string);
                            pVar.A0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) a.c, (String) a.b);
                            ef1 ef1Var = (ef1) a.d;
                            pVar.B0 = ef1Var.c() + " *" + ef1Var.d();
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
                        pj4.g(e5, true);
                    }
                } else if (i34 == 1) {
                    int i35 = h90.b;
                    Status status = intent2 != null ? (Status) intent2.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status") : null;
                    StringBuilder sb = new StringBuilder("android pay error ");
                    sb.append(status != null ? status.b : "");
                    pj4.d(sb.toString());
                }
                pVar.V0(true, false);
                pVar.R0(false);
                FrameLayout frameLayout = pVar.T;
                if (frameLayout != null) {
                    frameLayout.setClickable(true);
                    return;
                }
                return;
            case 27:
                b();
                return;
            case 28:
                ks8 ks8Var = (ks8) this.c;
                int i36 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                if (i36 == ks8Var.a) {
                    ks8Var.setImageBitmap(bitmap);
                    ks8Var.c = true;
                    ks8Var.b = false;
                    return;
                }
                return;
            default:
                xx8 xx8Var = (xx8) this.c;
                kn1 kn1Var = (kn1) this.d;
                int i37 = this.b;
                zw1 zw1Var = kn1Var.b;
                int i38 = zw1.Td;
                zw1Var.Xa(i37);
                xx8Var.b(i37 == 1 || i37 == 13);
                return;
        }
    }

    public /* synthetic */ rh5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ rh5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
