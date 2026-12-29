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
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class nb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nb5(int i, int[] iArr, m66 m66Var) {
        this.a = (byte) 5;
        this.b = i;
        this.c = iArr;
        this.d = m66Var;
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
        sp6 sp6Var;
        boolean z;
        SQLiteCursor queryFinalized;
        mk7 mk7Var;
        int i3;
        ukc ukcVar;
        int i4;
        String str;
        boolean z2;
        mk7 mk7Var2;
        nb5 nb5Var = this;
        mk7 mk7Var3 = (mk7) nb5Var.c;
        ydd yddVar = (ydd) nb5Var.d;
        boolean z3 = true;
        try {
            i = 0;
            mk7Var3.getUserConfig().y(0, mk7Var3.getUserConfig().m(0) + yddVar.dialogs.size());
            message = null;
            int i5 = 0;
            while (true) {
                j = 1000;
                if (i5 >= yddVar.messages.size()) {
                    break;
                }
                TLRPC.Message message2 = yddVar.messages.get(i5);
                if (z21.a) {
                    ug4.b("search migrate id " + message2.id + " date " + fj6.D0().y0().format(message2.date * 1000));
                }
                if (message == null || message2.date < message.date) {
                    message = message2;
                }
                i5++;
            }
            if (z21.a) {
                ug4.b("migrate step with id " + message.id + " date " + fj6.D0().y0().format(message.date * 1000));
            }
            if (yddVar.dialogs.size() >= 100) {
                i2 = message.id;
            } else {
                if (z21.a) {
                    ug4.b("migrate stop due to not 100 dialogs");
                }
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    mk7Var3.getUserConfig().w(i6, ConnectionsManager.DEFAULT_DATACENTER_ID, mk7Var3.getUserConfig().O, mk7Var3.getUserConfig().P, mk7Var3.getUserConfig().Q, mk7Var3.getUserConfig().R, mk7Var3.getUserConfig().S);
                    i6++;
                    j = j;
                }
                i2 = -1;
            }
            j2 = j;
            StringBuilder sb = new StringBuilder(yddVar.dialogs.size() * 12);
            sp6Var = new sp6();
            for (int i8 = 0; i8 < yddVar.dialogs.size(); i8++) {
                g0c g0cVar = yddVar.dialogs.get(i8);
                gj3.w(g0cVar);
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(g0cVar.id);
                sp6Var.k(g0cVar.id, g0cVar);
            }
            SQLiteDatabase sQLiteDatabase = mk7Var3.getMessagesStorage().b;
            Locale locale = Locale.US;
            try {
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT did, folder_id FROM dialogs WHERE did IN (" + sb.toString() + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    long longValue = queryFinalized2.longValue(0);
                    int intValue = queryFinalized2.intValue(1);
                    g0c g0cVar2 = (g0c) sp6Var.f(longValue);
                    if (g0cVar2 != null) {
                        if (g0cVar2.folder_id == intValue) {
                            yddVar.dialogs.remove(g0cVar2);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= yddVar.messages.size()) {
                                    break;
                                }
                                TLRPC.Message message3 = yddVar.messages.get(i9);
                                if (dc7.E0(message3) == longValue) {
                                    yddVar.messages.remove(i9);
                                    i9--;
                                    if (message3.id == g0cVar2.top_message) {
                                        g0cVar2.top_message = 0;
                                        break;
                                    }
                                }
                                i9++;
                            }
                        }
                    }
                    sp6Var.l(longValue);
                }
                queryFinalized2.dispose();
                if (z21.a) {
                    ug4.b("migrate found missing dialogs " + yddVar.dialogs.size());
                }
                queryFinalized = mk7Var3.getMessagesStorage().b.queryFinalized("SELECT min(date) FROM dialogs WHERE date != 0 AND did >> 32 NOT IN (536870912, 1073741824)", new Object[0]);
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
                    int size = yddVar.messages.size();
                    i4 = nb5Var.b;
                    str = "migrate stop due to reached loaded dialogs ";
                    if (i10 >= size) {
                        break;
                    }
                    TLRPC.Message message4 = yddVar.messages.get(i10);
                    if (message4.date < max) {
                        if (i4 != -1) {
                            int i11 = i;
                            while (i11 < 2) {
                                int i12 = i11;
                                z = z3;
                                mk7 mk7Var4 = mk7Var3;
                                try {
                                    mk7Var3.getUserConfig().w(i12, mk7Var3.getUserConfig().N, mk7Var3.getUserConfig().O, mk7Var3.getUserConfig().P, mk7Var3.getUserConfig().Q, mk7Var4.getUserConfig().R, mk7Var4.getUserConfig().S);
                                    i11 = i12 + 1;
                                    mk7Var3 = mk7Var4;
                                    z3 = z;
                                } catch (Exception e3) {
                                    e = e3;
                                    mk7Var3 = mk7Var4;
                                    z3 = z;
                                    ug4.g(e, z3);
                                    nm.h3(new ei7(mk7Var3, (byte) 8));
                                    return;
                                }
                            }
                            z2 = z3;
                            mk7Var2 = mk7Var3;
                            if (z21.a) {
                                ug4.b("migrate stop due to reached loaded dialogs " + fj6.D0().y0().format(max * j2));
                            }
                            i2 = -1;
                        } else {
                            z2 = z3;
                            mk7Var2 = mk7Var3;
                        }
                        yddVar.messages.remove(i10);
                        i10--;
                        long E0 = dc7.E0(message4);
                        g0c g0cVar3 = (g0c) sp6Var.f(E0);
                        sp6Var.l(E0);
                        if (g0cVar3 != null) {
                            yddVar.dialogs.remove(g0cVar3);
                        }
                    } else {
                        z2 = z3;
                        mk7Var2 = mk7Var3;
                    }
                    i10++;
                    nb5Var = this;
                    mk7Var3 = mk7Var2;
                    z3 = z2;
                    i = 0;
                }
                z = z3;
                mk7Var = mk7Var3;
                if (message != null && message.date < max && i4 != -1) {
                    int i13 = 0;
                    while (i13 < 2) {
                        int i14 = i13;
                        mk7Var.getUserConfig().w(i14, mk7Var.getUserConfig().N, mk7Var.getUserConfig().O, mk7Var.getUserConfig().P, mk7Var.getUserConfig().Q, mk7Var.getUserConfig().R, mk7Var.getUserConfig().S);
                        i13 = i14 + 1;
                        str = str;
                    }
                    String str2 = str;
                    if (z21.a) {
                        ug4.b(str2 + fj6.D0().y0().format(max * j2));
                    }
                    i3 = -1;
                    queryFinalized.dispose();
                    mk7Var.getUserConfig().O = message.date;
                    ukcVar = message.peer_id;
                    if (ukcVar.channel_id == 0) {
                        mk7Var.getUserConfig().R = message.peer_id.channel_id;
                        mk7Var.getUserConfig().Q = 0L;
                        mk7Var.getUserConfig().P = 0L;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= yddVar.chats.size()) {
                                break;
                            }
                            bxb bxbVar = yddVar.chats.get(i15);
                            if (bxbVar.id == mk7Var.getUserConfig().R) {
                                mk7Var.getUserConfig().S = bxbVar.access_hash;
                                break;
                            }
                            i15++;
                        }
                    } else if (ukcVar.chat_id != 0) {
                        mk7Var.getUserConfig().Q = message.peer_id.chat_id;
                        mk7Var.getUserConfig().R = 0L;
                        mk7Var.getUserConfig().P = 0L;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= yddVar.chats.size()) {
                                break;
                            }
                            bxb bxbVar2 = yddVar.chats.get(i16);
                            if (bxbVar2.id == mk7Var.getUserConfig().Q) {
                                mk7Var.getUserConfig().S = bxbVar2.access_hash;
                                break;
                            }
                            i16++;
                        }
                    } else if (ukcVar.user_id != 0) {
                        mk7Var.getUserConfig().P = message.peer_id.user_id;
                        mk7Var.getUserConfig().Q = 0L;
                        mk7Var.getUserConfig().R = 0L;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= yddVar.users.size()) {
                                break;
                            }
                            k2d k2dVar = yddVar.users.get(i17);
                            if (k2dVar.id == mk7Var.getUserConfig().P) {
                                mk7Var.getUserConfig().S = k2dVar.access_hash;
                                break;
                            }
                            i17++;
                        }
                    }
                    mk7Var3 = mk7Var;
                    mk7Var3.Y3(yddVar, null, null, 0, i3, 0, 0, false, true, false);
                    return;
                }
            } else {
                z = true;
                mk7Var = mk7Var3;
            }
            mk7Var3.Y3(yddVar, null, null, 0, i3, 0, 0, false, true, false);
            return;
        } catch (Exception e4) {
            e = e4;
            z3 = z;
            ug4.g(e, z3);
            nm.h3(new ei7(mk7Var3, (byte) 8));
            return;
        }
        i3 = i2;
        queryFinalized.dispose();
        mk7Var.getUserConfig().O = message.date;
        ukcVar = message.peer_id;
        if (ukcVar.channel_id == 0) {
        }
        mk7Var3 = mk7Var;
    }

    private final void b() {
        ns8 ns8Var = (ns8) this.c;
        yv1 yv1Var = ((sm1) this.d).b;
        int i = yv1.Yd;
        int i2 = this.b;
        yv1Var.eb(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        ns8Var.b(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:269:0x0625, code lost:
    
        if (r8 == null) goto L220;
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
        char c = 1;
        switch (this.a) {
            case 0:
                ob5 ob5Var = (ob5) this.c;
                e0g e0gVar = (e0g) this.d;
                int i2 = this.b;
                pb5 pb5Var = ob5Var.c;
                if (pb5Var.c(e0gVar, i2)) {
                    pb5Var.f("invalid streaming JSON");
                    return;
                }
                return;
            case 1:
                og5 og5Var = (og5) this.c;
                ze[] zeVarArr = (ze[]) this.d;
                int i3 = this.b;
                ze zeVar = zeVarArr[0];
                if (zeVar != null) {
                    zeVar.setOnCancelListener(new xu0(og5Var, i3, (byte) 6));
                    zeVarArr[0].show();
                    return;
                }
                return;
            case 2:
                hk5 hk5Var = (hk5) this.c;
                int i4 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                q5a q5aVar = hk5Var.d;
                ik5 ik5Var = hk5Var.x;
                if (i4 == hk5Var.n) {
                    hk5Var.h = false;
                    bxb bxbVar = ik5Var.O1;
                    scb scbVar = ik5Var.s1;
                    if (!qe2.T(bxbVar)) {
                        sp6 sp6Var = q5aVar.h;
                        ArrayList arrayList2 = q5aVar.g;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        int size = arrayList.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            TLObject tLObject = (TLObject) arrayList.get(i5);
                            if (tLObject instanceof TLRPC.ChatParticipant) {
                                sp6Var.k(((TLRPC.ChatParticipant) tLObject).user_id, tLObject);
                            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                                sp6Var.k(dc7.G1(((TLRPC.ChannelParticipant) tLObject).peer), tLObject);
                            }
                        }
                        q5aVar.i();
                    }
                    int i6 = hk5Var.f - 1;
                    boolean z = scbVar.getVisibility() == 0;
                    hk5Var.f();
                    if (hk5Var.f > i6) {
                        ik5Var.F0(i6);
                    }
                    if (hk5Var.h || q5aVar.e() || !ik5Var.m1.Z0()) {
                        return;
                    }
                    scbVar.e(false, z);
                    return;
                }
                return;
            case 3:
                ul5 ul5Var = (ul5) this.c;
                int i7 = this.b;
                String str2 = (String) this.d;
                ArrayList arrayList3 = ul5Var.U;
                int i8 = ul5Var.T;
                if (i7 == ul5Var.Z) {
                    String str3 = (ul5Var.h0[0] ? "$" : "#") + ul5Var.e0;
                    kfb kfbVar = ul5Var.W;
                    if (kfbVar == null || !TextUtils.equals(kfbVar.C, str3)) {
                        ul5Var.W = new kfb(i8, null, str3);
                    }
                    if (ul5Var.W.i.size() <= 0) {
                        ul5Var.W.p(4, true);
                    }
                    ul5Var.V = true;
                    fud fudVar = new fud();
                    fudVar.flags |= 1;
                    ul5Var.e0 = str2;
                    fudVar.hashtag = str2;
                    fudVar.limit = 10;
                    if (arrayList3.isEmpty()) {
                        fudVar.offset_peer = new o8c();
                    } else {
                        dc7 dc7Var = (dc7) h50.g(1, arrayList3);
                        fudVar.offset_rate = ul5Var.f0;
                        fudVar.offset_peer = mk7.w1(i8).p1(dc7Var.k.peer_id);
                    }
                    ul5Var.a0 = ConnectionsManager.getInstance(i8).sendRequest(fudVar, new zi7((Object) ul5Var, i7, (Object) str3, (byte) 8));
                    return;
                }
                return;
            case 4:
                u56 u56Var = (u56) this.c;
                n21 n21Var = (n21) this.d;
                int i9 = this.b;
                if (u56Var.A0.getCurrentBrush() instanceof n21) {
                    u56Var.O0 = true;
                }
                u56Var.s(n21Var);
                c68 c68Var = u56Var.X0;
                int i10 = c68Var.d + 1;
                c68Var.a(i10);
                nm.Q3(c68Var.a[i10], i9);
                c68Var.e = true;
                return;
            case 5:
                int i11 = this.b;
                int[] iArr = (int[]) this.c;
                m66 m66Var = (m66) this.d;
                String str4 = LaunchActivity.I1;
                ConnectionsManager.getInstance(i11).cancelRequest(iArr[0], true);
                if (m66Var != null) {
                    m66Var.run();
                    return;
                }
                return;
            case 6:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i12 = this.b;
                af6 af6Var = (af6) this.d;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    cf6 cf6Var = (cf6) it.next();
                    if (!cf6Var.d) {
                        if (i12 != -1) {
                            cf6Var.b.c(i12);
                        }
                        cf6Var.c = true;
                        af6Var.invoke(cf6Var.a);
                    }
                }
                return;
            case 7:
                tm4 tm4Var = (tm4) this.c;
                mha mhaVar = (mha) this.d;
                int i13 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                String str5 = (String) tm4Var.c;
                if (str5 != null && !str5.isEmpty()) {
                    mhaVar.b = (String) tm4Var.c;
                    mhaVar.M = true;
                    if (((int[]) tm4Var.e) != null) {
                        mhaVar.N = new ArrayList();
                        while (true) {
                            int i14 = i + 1;
                            if (i14 < ((int[]) tm4Var.e).length) {
                                qvc qvcVar = new qvc();
                                int[] iArr2 = (int[]) tm4Var.e;
                                qvcVar.offset = iArr2[i];
                                qvcVar.time_ms = iArr2[i14];
                                mhaVar.N.add(qvcVar);
                                i += 2;
                            }
                        }
                    }
                }
                oha.B(i13).q0(mhaVar);
                return;
            case 8:
                zz6 zz6Var = (zz6) this.c;
                int i15 = this.b;
                ubf ubfVar = (ubf) this.d;
                ArrayList arrayList4 = new ArrayList();
                try {
                    sQLiteCursor = zz6Var.getMessagesStorage().b.queryFinalized("SELECT data, date, hash FROM stickers_v2 WHERE id = " + (i15 + 1), new Object[0]);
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
                        j = zz6.t(arrayList4);
                    }
                } catch (Throwable th) {
                    try {
                        ug4.g(th, true);
                        break;
                    } finally {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                    }
                }
                sQLiteCursor.dispose();
                zz6Var.C1(i15, arrayList4, true, i, j, new nu3(ubfVar, arrayList4, (byte) 1));
                return;
            case 9:
                zz6 zz6Var2 = (zz6) this.c;
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = (TLRPC.TL_help_premiumPromo) this.d;
                int i17 = this.b;
                try {
                    if (tL_help_premiumPromo != null) {
                        zz6Var2.getMessagesStorage().b.executeFast("DELETE FROM premium_promo").stepThis().dispose();
                        SQLitePreparedStatement executeFast = zz6Var2.getMessagesStorage().b.executeFast("REPLACE INTO premium_promo VALUES(?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_help_premiumPromo.getObjectSize());
                        tL_help_premiumPromo.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i17);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = zz6Var2.getMessagesStorage().b.executeFast("UPDATE premium_promo SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i17);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 10:
                tz6 tz6Var = (tz6) this.c;
                tz6 tz6Var2 = (tz6) this.d;
                int i18 = this.b;
                SparseArray sparseArray = tz6Var.w.getMessagesStorage().h;
                ArrayList arrayList5 = (ArrayList) sparseArray.get(i18);
                if (arrayList5 != null) {
                    arrayList5.remove(tz6Var2);
                    if (arrayList5.isEmpty()) {
                        sparseArray.remove(i18);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                dr1 dr1Var = (dr1) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i19 = this.b;
                if (tLObject2 instanceof k2d) {
                    dr1Var.a = (k2d) tLObject2;
                    mk7.w1(i19).n4(dr1Var.a, false, false);
                }
                lp4 lp4Var = dr1Var.c;
                od6 od6Var = dr1Var.b;
                dr1Var.setEnabled(dr1Var.a != null);
                k2d k2dVar = dr1Var.a;
                if (k2dVar != null) {
                    od6Var.setText(nm.S2(fj6.a0(null, null, 2131748205, faf.r(k2dVar)), -1, 2, new tu((Object) dr1Var, k2dVar.id, (byte) 20), null));
                }
                od6Var.animate().alpha(1.0f).setDuration(220L).start();
                lp4Var.animate().alpha(0.0f).setDuration(220L).setListener(new wl4(lp4Var)).start();
                return;
            case 12:
                mk7 mk7Var = (mk7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i20 = this.b;
                if (tLObject3 != null) {
                    mk7Var.p2--;
                    zkc zkcVar = (zkc) tLObject3;
                    SharedPreferences.Editor edit = mk7Var.c4.edit();
                    int i21 = zkcVar.flags & 1;
                    if (i20 == 0) {
                        if (i21 != 0) {
                            edit.putBoolean("EnablePreviewGroup", zkcVar.show_previews);
                        }
                        if ((zkcVar.flags & 4) != 0) {
                            edit.putInt("EnableGroup2", zkcVar.mute_until);
                        }
                    } else if (i20 == 1) {
                        if (i21 != 0) {
                            edit.putBoolean("EnablePreviewAll", zkcVar.show_previews);
                        }
                        if ((zkcVar.flags & 64) != 0) {
                            edit.putBoolean("EnableAllStories", !zkcVar.stories_muted);
                        }
                        if ((zkcVar.flags & 128) != 0) {
                            edit.putBoolean("EnableHideStoriesSenders", zkcVar.stories_hide_sender);
                        }
                        if ((zkcVar.flags & 4) != 0) {
                            edit.putInt("EnableAll2", zkcVar.mute_until);
                        }
                        if ((zkcVar.flags & 64) != 0) {
                            edit.putBoolean("EnableAllStories", !zkcVar.stories_muted);
                        }
                    } else {
                        if (i21 != 0) {
                            edit.putBoolean("EnablePreviewChannel", zkcVar.show_previews);
                        }
                        if ((zkcVar.flags & 4) != 0) {
                            edit.putInt("EnableChannel2", zkcVar.mute_until);
                        }
                    }
                    mk7Var.getNotificationsController().k0.a(zkcVar.android_sound, edit, 0L, 0L, i20);
                    edit.apply();
                    if (mk7Var.p2 == 0) {
                        mk7Var.getUserConfig().W = true;
                        mk7Var.getUserConfig().u(false);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                a();
                return;
            case 14:
                mk7 mk7Var2 = (mk7) this.c;
                int i22 = this.b;
                e eVar = (e) this.d;
                mk7Var2.getConnectionsManager().cancelRequest(i22, true);
                eVar.setVisibleDialog(null);
                return;
            case 15:
                vj7 vj7Var = (vj7) this.c;
                int i23 = this.b;
                HashMap hashMap = (HashMap) this.d;
                ArrayList arrayList6 = vj7Var.b;
                arrayList6.clear();
                vj7Var.f = -1;
                vj7Var.g = -1;
                for (int i24 = 0; i24 < i23; i24++) {
                    arrayList6.add(null);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    arrayList6.set(((Integer) entry.getKey()).intValue(), (TLRPC.Photo) entry.getValue());
                }
                vj7Var.h.getNotificationCenter().k(ex7.k3, vj7Var);
                vj7Var.a(0, 80);
                return;
            case 16:
                ((cn7) this.c).getNotificationCenter().k(ex7.t1, (Long) this.d, Integer.valueOf(this.b), Boolean.TRUE);
                return;
            case 17:
                cn7 cn7Var = (cn7) this.c;
                int i25 = this.b;
                b81 b81Var = (b81) this.d;
                xm7 xm7Var = new xm7();
                try {
                    try {
                        SQLiteCursor queryFinalized = cn7Var.b.queryFinalized("SELECT offset_pos, read_pos, updated_at FROM news_feed_state WHERE feed_type = " + i25, new Object[0]);
                        try {
                            if (queryFinalized.next()) {
                                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    xm7Var.d = c3c.a(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    byteBufferValue2.reuse();
                                }
                                NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(1);
                                if (byteBufferValue3 != null) {
                                    xm7Var.e = c3c.a(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                    byteBufferValue3.reuse();
                                }
                                xm7Var.f = queryFinalized.longValue(2);
                            }
                            queryFinalized.dispose();
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            SQLiteCursor queryFinalized2 = cn7Var.b.queryFinalized("SELECT data FROM news_feed_messages WHERE feed_type = " + i25 + " ORDER BY pos ASC", new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    NativeByteBuffer byteBufferValue4 = queryFinalized2.byteBufferValue(0);
                                    if (byteBufferValue4 != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                        byteBufferValue4.reuse();
                                        if (TLdeserialize != null && !(TLdeserialize instanceof TLRPC.TL_messageEmpty) && TLdeserialize.peer_id != null) {
                                            xm7Var.a.add(TLdeserialize);
                                            cn7.b(TLdeserialize.peer_id, arrayList7, arrayList8);
                                            cn7.d(TLdeserialize, arrayList7, arrayList8, null);
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLiteCursor3 = queryFinalized2;
                                    cn7Var.p(e, true);
                                    nm.h3(new fk7(b81Var, xm7Var, (byte) 13));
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
                                cn7Var.T(TextUtils.join(",", arrayList8), xm7Var.c);
                            }
                            if (!arrayList7.isEmpty()) {
                                cn7Var.o0(arrayList7, xm7Var.b, false);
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
                nm.h3(new fk7(b81Var, xm7Var, (byte) 13));
                return;
            case 18:
                ((NativeInstance) this.c).lambda$onEmitJoinPayload$3(this.b, (String) this.d);
                return;
            case 19:
                ((ex7) this.c).k(this.b, (Object[]) this.d);
                return;
            case 20:
                dz7 dz7Var = (dz7) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i26 = this.b;
                dz7Var.w.addAll(0, arrayList9);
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
                y38 y38Var = (y38) this.c;
                na5 na5Var = (na5) this.d;
                int i27 = this.b;
                y38Var.run();
                nm.h3(new oo0(nm.X2(fj6.a0(null, null, 2131749428, v38.n(na5Var.b), fj6.x(i27, true))), c == true ? 1 : 0));
                return;
            case 22:
                OpusDred.lambda$download$7((TLObject) this.c, (TLRPC.TL_error) this.d, this.b);
                return;
            case 23:
                q78 q78Var = (q78) this.c;
                n21 n21Var2 = (n21) this.d;
                int i28 = this.b;
                if (q78Var.s0.getCurrentBrush() instanceof n21) {
                    q78Var.G0 = true;
                }
                q78Var.s(n21Var2);
                c68 c68Var2 = q78Var.O0;
                int i29 = c68Var2.d + 1;
                c68Var2.a(i29);
                nm.Q3(c68Var2.a[i29], i28);
                c68Var2.e = true;
                return;
            case 24:
                a88 a88Var = (a88) this.c;
                a88Var.e((vma) this.d, this.b, a88Var.h);
                a88Var.h = null;
                return;
            case 25:
                m mVar = (m) this.c;
                int i30 = this.b;
                Intent intent2 = (Intent) this.d;
                if (i30 == -1) {
                    Parcelable.Creator<fc8> creator = fc8.CREATOR;
                    byte[] byteArrayExtra = intent2.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                    fc8 fc8Var = (fc8) (byteArrayExtra != null ? p0i.a(byteArrayExtra, creator) : null);
                    if (fc8Var == null || (str = fc8Var.h) == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject("paymentMethodData");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenizationData");
                        jSONObject2.getString(TeXSymbolParser.TYPE_ATTR);
                        String string = jSONObject2.getString("token");
                        if (mVar.O0 == null && mVar.Q0 == null) {
                            cc7 a = c4i.a(string);
                            mVar.A0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) a.c, (String) a.b);
                            qe1 qe1Var = (qe1) a.d;
                            mVar.B0 = qe1Var.c() + " *" + qe1Var.d();
                        } else {
                            e8c e8cVar = new e8c();
                            mVar.N0 = e8cVar;
                            e8cVar.payment_token = new d0c();
                            mVar.N0.payment_token.data = jSONObject2.toString();
                            String optString = jSONObject.optString("description");
                            if (TextUtils.isEmpty(optString)) {
                                mVar.B0 = "Android Pay";
                            } else {
                                mVar.B0 = optString;
                            }
                        }
                        mVar.q0();
                    } catch (JSONException e5) {
                        ug4.g(e5, true);
                    }
                } else if (i30 == 1) {
                    int i31 = p90.b;
                    Status status = intent2 != null ? (Status) intent2.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status") : null;
                    StringBuilder sb = new StringBuilder("android pay error ");
                    sb.append(status != null ? status.b : "");
                    ug4.d(sb.toString());
                }
                mVar.V0(true, false);
                mVar.R0(false);
                FrameLayout frameLayout = mVar.T;
                if (frameLayout != null) {
                    frameLayout.setClickable(true);
                    return;
                }
                return;
            case 26:
                an8 an8Var = (an8) this.c;
                Uri uri = (Uri) this.d;
                int i32 = this.b;
                an8Var.getClass();
                try {
                    File file = new File(uri.getPath());
                    int i33 = t9f.w0;
                    Point point = nm.q;
                    rn rnVar = new rn(file, true, 0L, 0, null, null, null, 0L, i33, false, point.x, point.y, null, 0, true);
                    Bitmap q = rnVar.q(0L, false);
                    rnVar.u();
                    nm.h3(new nb5((Object) an8Var, i32, (Object) q, (byte) 27));
                    return;
                } catch (Throwable th5) {
                    ug4.g(th5, true);
                    nm.h3(new zh8(an8Var, (byte) 14));
                    return;
                }
            case 27:
                an8 an8Var2 = (an8) this.c;
                int i34 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                if (i34 == an8Var2.a) {
                    an8Var2.setImageBitmap(bitmap);
                    an8Var2.c = true;
                    an8Var2.b = false;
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
                nm.g(str6);
                if (i35 == profileActivity.a3) {
                    v41.b0(profileActivity).i(fj6.M0(2131753675, null)).j();
                    return;
                } else {
                    v41.b0(profileActivity).i(fj6.M0(2131743609, null)).j();
                    return;
                }
        }
    }

    public /* synthetic */ nb5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ nb5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
