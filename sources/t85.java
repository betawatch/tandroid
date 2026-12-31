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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class t85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ t85(int i, int[] iArr, b36 b36Var) {
        this.a = (byte) 5;
        this.b = i;
        this.c = iArr;
        this.d = b36Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0348 A[Catch: Exception -> 0x0425, TryCatch #2 {Exception -> 0x0425, blocks: (B:84:0x0232, B:92:0x0256, B:94:0x025e, B:96:0x0285, B:98:0x029b, B:100:0x02a5, B:108:0x02b6, B:115:0x02c1, B:117:0x0301, B:119:0x0307, B:121:0x0333, B:123:0x0348, B:124:0x035f, B:126:0x0367, B:130:0x037b, B:128:0x0385, B:138:0x0388, B:140:0x038e, B:141:0x03a5, B:143:0x03ad, B:147:0x03c1, B:145:0x03ca, B:149:0x03cd, B:151:0x03d3, B:152:0x03ea, B:154:0x03f2, B:158:0x0406), top: B:83:0x0232 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0388 A[Catch: Exception -> 0x0425, TryCatch #2 {Exception -> 0x0425, blocks: (B:84:0x0232, B:92:0x0256, B:94:0x025e, B:96:0x0285, B:98:0x029b, B:100:0x02a5, B:108:0x02b6, B:115:0x02c1, B:117:0x0301, B:119:0x0307, B:121:0x0333, B:123:0x0348, B:124:0x035f, B:126:0x0367, B:130:0x037b, B:128:0x0385, B:138:0x0388, B:140:0x038e, B:141:0x03a5, B:143:0x03ad, B:147:0x03c1, B:145:0x03ca, B:149:0x03cd, B:151:0x03d3, B:152:0x03ea, B:154:0x03f2, B:158:0x0406), top: B:83:0x0232 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        int i;
        fac facVar;
        long j;
        int i2;
        long j2;
        bm6 bm6Var;
        boolean z;
        SQLiteCursor queryFinalized;
        gg7 gg7Var;
        int i3;
        bnc bncVar;
        int i4;
        String str;
        boolean z2;
        gg7 gg7Var2;
        t85 t85Var = this;
        gg7 gg7Var3 = (gg7) t85Var.c;
        fmd fmdVar = (fmd) t85Var.d;
        boolean z3 = true;
        try {
            i = 0;
            gg7Var3.getUserConfig().y(0, gg7Var3.getUserConfig().m(0) + fmdVar.dialogs.size());
            facVar = null;
            int i5 = 0;
            while (true) {
                j = 1000;
                if (i5 >= fmdVar.messages.size()) {
                    break;
                }
                fac facVar2 = fmdVar.messages.get(i5);
                if (n21.a) {
                    qe4.b("search migrate id " + facVar2.id + " date " + rf6.D0().y0().format(facVar2.date * 1000));
                }
                if (facVar == null || facVar2.date < facVar.date) {
                    facVar = facVar2;
                }
                i5++;
            }
            if (n21.a) {
                qe4.b("migrate step with id " + facVar.id + " date " + rf6.D0().y0().format(facVar.date * 1000));
            }
            if (fmdVar.dialogs.size() >= 100) {
                i2 = facVar.id;
            } else {
                if (n21.a) {
                    qe4.b("migrate stop due to not 100 dialogs");
                }
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    gg7Var3.getUserConfig().w(i6, ConnectionsManager.DEFAULT_DATACENTER_ID, gg7Var3.getUserConfig().O, gg7Var3.getUserConfig().P, gg7Var3.getUserConfig().Q, gg7Var3.getUserConfig().R, gg7Var3.getUserConfig().S);
                    i6++;
                    j = j;
                }
                i2 = -1;
            }
            j2 = j;
            StringBuilder sb = new StringBuilder(fmdVar.dialogs.size() * 12);
            bm6Var = new bm6();
            for (int i8 = 0; i8 < fmdVar.dialogs.size(); i8++) {
                qub qubVar = fmdVar.dialogs.get(i8);
                nth.w(qubVar);
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(qubVar.id);
                bm6Var.k(qubVar.id, qubVar);
            }
            SQLiteDatabase sQLiteDatabase = gg7Var3.getMessagesStorage().b;
            Locale locale = Locale.US;
            try {
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT did, folder_id FROM dialogs WHERE did IN (" + sb.toString() + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    long longValue = queryFinalized2.longValue(0);
                    int intValue = queryFinalized2.intValue(1);
                    qub qubVar2 = (qub) bm6Var.f(longValue);
                    if (qubVar2 != null) {
                        if (qubVar2.folder_id == intValue) {
                            fmdVar.dialogs.remove(qubVar2);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= fmdVar.messages.size()) {
                                    break;
                                }
                                fac facVar3 = fmdVar.messages.get(i9);
                                if (z77.E0(facVar3) == longValue) {
                                    fmdVar.messages.remove(i9);
                                    i9--;
                                    if (facVar3.id == qubVar2.top_message) {
                                        qubVar2.top_message = 0;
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
                if (n21.a) {
                    qe4.b("migrate found missing dialogs " + fmdVar.dialogs.size());
                }
                queryFinalized = gg7Var3.getMessagesStorage().b.queryFinalized("SELECT min(date) FROM dialogs WHERE date != 0 AND did >> 32 NOT IN (536870912, 1073741824)", new Object[0]);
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
                    int size = fmdVar.messages.size();
                    i4 = t85Var.b;
                    str = "migrate stop due to reached loaded dialogs ";
                    if (i10 >= size) {
                        break;
                    }
                    fac facVar4 = fmdVar.messages.get(i10);
                    if (facVar4.date < max) {
                        if (i4 != -1) {
                            int i11 = i;
                            while (i11 < 2) {
                                int i12 = i11;
                                z = z3;
                                gg7 gg7Var4 = gg7Var3;
                                try {
                                    gg7Var3.getUserConfig().w(i12, gg7Var3.getUserConfig().N, gg7Var3.getUserConfig().O, gg7Var3.getUserConfig().P, gg7Var3.getUserConfig().Q, gg7Var4.getUserConfig().R, gg7Var4.getUserConfig().S);
                                    i11 = i12 + 1;
                                    gg7Var3 = gg7Var4;
                                    z3 = z;
                                } catch (Exception e3) {
                                    e = e3;
                                    gg7Var3 = gg7Var4;
                                    z3 = z;
                                    qe4.g(e, z3);
                                    pm.h3(new je7(gg7Var3, (byte) 4));
                                    return;
                                }
                            }
                            z2 = z3;
                            gg7Var2 = gg7Var3;
                            if (n21.a) {
                                qe4.b("migrate stop due to reached loaded dialogs " + rf6.D0().y0().format(max * j2));
                            }
                            i2 = -1;
                        } else {
                            z2 = z3;
                            gg7Var2 = gg7Var3;
                        }
                        fmdVar.messages.remove(i10);
                        i10--;
                        long E0 = z77.E0(facVar4);
                        qub qubVar3 = (qub) bm6Var.f(E0);
                        bm6Var.l(E0);
                        if (qubVar3 != null) {
                            fmdVar.dialogs.remove(qubVar3);
                        }
                    } else {
                        z2 = z3;
                        gg7Var2 = gg7Var3;
                    }
                    i10++;
                    t85Var = this;
                    gg7Var3 = gg7Var2;
                    z3 = z2;
                    i = 0;
                }
                z = z3;
                gg7Var = gg7Var3;
                if (facVar != null && facVar.date < max && i4 != -1) {
                    int i13 = 0;
                    while (i13 < 2) {
                        int i14 = i13;
                        gg7Var.getUserConfig().w(i14, gg7Var.getUserConfig().N, gg7Var.getUserConfig().O, gg7Var.getUserConfig().P, gg7Var.getUserConfig().Q, gg7Var.getUserConfig().R, gg7Var.getUserConfig().S);
                        i13 = i14 + 1;
                        str = str;
                    }
                    String str2 = str;
                    if (n21.a) {
                        qe4.b(str2 + rf6.D0().y0().format(max * j2));
                    }
                    i3 = -1;
                    queryFinalized.dispose();
                    gg7Var.getUserConfig().O = facVar.date;
                    bncVar = facVar.peer_id;
                    if (bncVar.channel_id == 0) {
                        gg7Var.getUserConfig().R = facVar.peer_id.channel_id;
                        gg7Var.getUserConfig().Q = 0L;
                        gg7Var.getUserConfig().P = 0L;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= fmdVar.chats.size()) {
                                break;
                            }
                            iqb iqbVar = fmdVar.chats.get(i15);
                            if (iqbVar.id == gg7Var.getUserConfig().R) {
                                gg7Var.getUserConfig().S = iqbVar.access_hash;
                                break;
                            }
                            i15++;
                        }
                    } else if (bncVar.chat_id != 0) {
                        gg7Var.getUserConfig().Q = facVar.peer_id.chat_id;
                        gg7Var.getUserConfig().R = 0L;
                        gg7Var.getUserConfig().P = 0L;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= fmdVar.chats.size()) {
                                break;
                            }
                            iqb iqbVar2 = fmdVar.chats.get(i16);
                            if (iqbVar2.id == gg7Var.getUserConfig().Q) {
                                gg7Var.getUserConfig().S = iqbVar2.access_hash;
                                break;
                            }
                            i16++;
                        }
                    } else if (bncVar.user_id != 0) {
                        gg7Var.getUserConfig().P = facVar.peer_id.user_id;
                        gg7Var.getUserConfig().Q = 0L;
                        gg7Var.getUserConfig().R = 0L;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= fmdVar.users.size()) {
                                break;
                            }
                            s8d s8dVar = fmdVar.users.get(i17);
                            if (s8dVar.id == gg7Var.getUserConfig().P) {
                                gg7Var.getUserConfig().S = s8dVar.access_hash;
                                break;
                            }
                            i17++;
                        }
                    }
                    gg7Var3 = gg7Var;
                    gg7Var3.Y3(fmdVar, null, null, 0, i3, 0, 0, false, true, false);
                    return;
                }
            } else {
                z = true;
                gg7Var = gg7Var3;
            }
            gg7Var3.Y3(fmdVar, null, null, 0, i3, 0, 0, false, true, false);
            return;
        } catch (Exception e4) {
            e = e4;
            z3 = z;
            qe4.g(e, z3);
            pm.h3(new je7(gg7Var3, (byte) 4));
            return;
        }
        i3 = i2;
        queryFinalized.dispose();
        gg7Var.getUserConfig().O = facVar.date;
        bncVar = facVar.peer_id;
        if (bncVar.channel_id == 0) {
        }
        gg7Var3 = gg7Var;
    }

    private final void b() {
        sn8 sn8Var = (sn8) this.c;
        wu1 wu1Var = ((zl1) this.d).b;
        int i = wu1.Yd;
        int i2 = this.b;
        wu1Var.eb(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        sn8Var.b(z);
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
                u85 u85Var = (u85) this.c;
                x7g x7gVar = (x7g) this.d;
                int i2 = this.b;
                v85 v85Var = u85Var.c;
                if (v85Var.c(x7gVar, i2)) {
                    v85Var.f("invalid streaming JSON");
                    return;
                }
                return;
            case 1:
                rd5 rd5Var = (rd5) this.c;
                bf[] bfVarArr = (bf[]) this.d;
                int i3 = this.b;
                bf bfVar = bfVarArr[0];
                if (bfVar != null) {
                    bfVar.setOnCancelListener(new mu0(rd5Var, i3, (byte) 6));
                    bfVarArr[0].show();
                    return;
                }
                return;
            case 2:
                fh5 fh5Var = (fh5) this.c;
                int i4 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                sz9 sz9Var = fh5Var.d;
                gh5 gh5Var = fh5Var.x;
                if (i4 == fh5Var.n) {
                    fh5Var.h = false;
                    iqb iqbVar = gh5Var.O1;
                    r5b r5bVar = gh5Var.s1;
                    if (!gd2.T(iqbVar)) {
                        bm6 bm6Var = sz9Var.h;
                        ArrayList arrayList2 = sz9Var.g;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        int size = arrayList.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            TLObject tLObject = (TLObject) arrayList.get(i5);
                            if (tLObject instanceof ksb) {
                                bm6Var.k(((ksb) tLObject).user_id, tLObject);
                            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                                bm6Var.k(z77.G1(((TLRPC.ChannelParticipant) tLObject).peer), tLObject);
                            }
                        }
                        sz9Var.i();
                    }
                    int i6 = fh5Var.f - 1;
                    boolean z = r5bVar.getVisibility() == 0;
                    fh5Var.f();
                    if (fh5Var.f > i6) {
                        gh5Var.E0(i6);
                    }
                    if (fh5Var.h || sz9Var.e() || !gh5Var.m1.Z0()) {
                        return;
                    }
                    r5bVar.e(false, z);
                    return;
                }
                return;
            case 3:
                c1a c1aVar = (c1a) this.c;
                int i7 = this.b;
                String str2 = (String) this.d;
                ArrayList arrayList3 = c1aVar.U;
                int i8 = c1aVar.T;
                if (i7 == c1aVar.Z) {
                    String str3 = (c1aVar.h0[0] ? "$" : "#") + c1aVar.e0;
                    g8b g8bVar = c1aVar.W;
                    if (g8bVar == null || !TextUtils.equals(g8bVar.C, str3)) {
                        c1aVar.W = new g8b(i8, null, str3);
                    }
                    if (c1aVar.W.i.size() <= 0) {
                        c1aVar.W.p(4, true);
                    }
                    c1aVar.V = true;
                    h3e h3eVar = new h3e();
                    h3eVar.flags |= 1;
                    c1aVar.e0 = str2;
                    h3eVar.hashtag = str2;
                    h3eVar.limit = 10;
                    if (arrayList3.isEmpty()) {
                        h3eVar.offset_peer = new p4c();
                    } else {
                        z77 z77Var = (z77) c50.g(1, arrayList3);
                        h3eVar.offset_rate = c1aVar.f0;
                        h3eVar.offset_peer = gg7.w1(i8).p1(z77Var.k.peer_id);
                    }
                    c1aVar.a0 = ConnectionsManager.getInstance(i8).sendRequest(h3eVar, new ue7((Object) c1aVar, i7, (Object) str3, (byte) 8));
                    return;
                }
                return;
            case 4:
                j26 j26Var = (j26) this.c;
                b21 b21Var = (b21) this.d;
                int i9 = this.b;
                if (j26Var.A0.getCurrentBrush() instanceof b21) {
                    j26Var.O0 = true;
                }
                j26Var.s(b21Var);
                s18 s18Var = j26Var.X0;
                int i10 = s18Var.d + 1;
                s18Var.a(i10);
                pm.Q3(s18Var.a[i10], i9);
                s18Var.e = true;
                return;
            case 5:
                int i11 = this.b;
                int[] iArr = (int[]) this.c;
                b36 b36Var = (b36) this.d;
                String str4 = LaunchActivity.I1;
                ConnectionsManager.getInstance(i11).cancelRequest(iArr[0], true);
                if (b36Var != null) {
                    b36Var.run();
                    return;
                }
                return;
            case 6:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i12 = this.b;
                mb6 mb6Var = (mb6) this.d;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    ob6 ob6Var = (ob6) it.next();
                    if (!ob6Var.d) {
                        if (i12 != -1) {
                            ob6Var.b.c(i12);
                        }
                        ob6Var.c = true;
                        mb6Var.invoke(ob6Var.a);
                    }
                }
                return;
            case 7:
                gk4 gk4Var = (gk4) this.c;
                fba fbaVar = (fba) this.d;
                int i13 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                String str5 = (String) gk4Var.c;
                if (str5 != null && !str5.isEmpty()) {
                    fbaVar.b = (String) gk4Var.c;
                    fbaVar.M = true;
                    if (((int[]) gk4Var.e) != null) {
                        fbaVar.N = new ArrayList();
                        while (true) {
                            int i14 = i + 1;
                            if (i14 < ((int[]) gk4Var.e).length) {
                                z1d z1dVar = new z1d();
                                int[] iArr2 = (int[]) gk4Var.e;
                                z1dVar.offset = iArr2[i];
                                z1dVar.time_ms = iArr2[i14];
                                fbaVar.N.add(z1dVar);
                                i += 2;
                            }
                        }
                    }
                }
                hba.B(i13).q0(fbaVar);
                return;
            case 8:
                cw6 cw6Var = (cw6) this.c;
                int i15 = this.b;
                yjf yjfVar = (yjf) this.d;
                ArrayList arrayList4 = new ArrayList();
                try {
                    sQLiteCursor = cw6Var.getMessagesStorage().b.queryFinalized("SELECT data, date, hash FROM stickers_v2 WHERE id = " + (i15 + 1), new Object[0]);
                    if (sQLiteCursor.next()) {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            int readInt32 = byteBufferValue.readInt32(false);
                            for (int i16 = 0; i16 < readInt32; i16++) {
                                arrayList4.add(dpd.a(byteBufferValue, byteBufferValue.readInt32(false), false));
                            }
                            byteBufferValue.reuse();
                        }
                        i = sQLiteCursor.intValue(1);
                        j = cw6.t(arrayList4);
                    }
                } catch (Throwable th) {
                    try {
                        qe4.g(th, true);
                        break;
                    } finally {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                    }
                }
                sQLiteCursor.dispose();
                cw6Var.C1(i15, arrayList4, true, i, j, new xs3(yjfVar, arrayList4, (byte) 1));
                return;
            case 9:
                cw6 cw6Var2 = (cw6) this.c;
                gkd gkdVar = (gkd) this.d;
                int i17 = this.b;
                try {
                    if (gkdVar != null) {
                        cw6Var2.getMessagesStorage().b.executeFast("DELETE FROM premium_promo").stepThis().dispose();
                        SQLitePreparedStatement executeFast = cw6Var2.getMessagesStorage().b.executeFast("REPLACE INTO premium_promo VALUES(?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(gkdVar.getObjectSize());
                        gkdVar.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i17);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = cw6Var2.getMessagesStorage().b.executeFast("UPDATE premium_promo SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i17);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 10:
                wv6 wv6Var = (wv6) this.c;
                wv6 wv6Var2 = (wv6) this.d;
                int i18 = this.b;
                SparseArray sparseArray = wv6Var.w.getMessagesStorage().h;
                ArrayList arrayList5 = (ArrayList) sparseArray.get(i18);
                if (arrayList5 != null) {
                    arrayList5.remove(wv6Var2);
                    if (arrayList5.isEmpty()) {
                        sparseArray.remove(i18);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                kq1 kq1Var = (kq1) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i19 = this.b;
                if (tLObject2 instanceof s8d) {
                    kq1Var.a = (s8d) tLObject2;
                    gg7.w1(i19).n4(kq1Var.a, false, false);
                }
                zm4 zm4Var = kq1Var.c;
                aa6 aa6Var = kq1Var.b;
                kq1Var.setEnabled(kq1Var.a != null);
                s8d s8dVar = kq1Var.a;
                if (s8dVar != null) {
                    aa6Var.setText(pm.S2(rf6.a0(null, null, 2131748205, iif.r(s8dVar)), -1, 2, new uu((Object) kq1Var, s8dVar.id, (byte) 20), null));
                }
                aa6Var.animate().alpha(1.0f).setDuration(220L).start();
                zm4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ij4(zm4Var)).start();
                return;
            case 12:
                gg7 gg7Var = (gg7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i20 = this.b;
                if (tLObject3 != null) {
                    gg7Var.p2--;
                    knc kncVar = (knc) tLObject3;
                    SharedPreferences.Editor edit = gg7Var.c4.edit();
                    int i21 = kncVar.flags & 1;
                    if (i20 == 0) {
                        if (i21 != 0) {
                            edit.putBoolean("EnablePreviewGroup", kncVar.show_previews);
                        }
                        if ((kncVar.flags & 4) != 0) {
                            edit.putInt("EnableGroup2", kncVar.mute_until);
                        }
                    } else if (i20 == 1) {
                        if (i21 != 0) {
                            edit.putBoolean("EnablePreviewAll", kncVar.show_previews);
                        }
                        if ((kncVar.flags & 64) != 0) {
                            edit.putBoolean("EnableAllStories", !kncVar.stories_muted);
                        }
                        if ((kncVar.flags & 128) != 0) {
                            edit.putBoolean("EnableHideStoriesSenders", kncVar.stories_hide_sender);
                        }
                        if ((kncVar.flags & 4) != 0) {
                            edit.putInt("EnableAll2", kncVar.mute_until);
                        }
                        if ((kncVar.flags & 64) != 0) {
                            edit.putBoolean("EnableAllStories", !kncVar.stories_muted);
                        }
                    } else {
                        if (i21 != 0) {
                            edit.putBoolean("EnablePreviewChannel", kncVar.show_previews);
                        }
                        if ((kncVar.flags & 4) != 0) {
                            edit.putInt("EnableChannel2", kncVar.mute_until);
                        }
                    }
                    gg7Var.getNotificationsController().k0.a(kncVar.android_sound, edit, 0L, 0L, i20);
                    edit.apply();
                    if (gg7Var.p2 == 0) {
                        gg7Var.getUserConfig().W = true;
                        gg7Var.getUserConfig().u(false);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                a();
                return;
            case 14:
                gg7 gg7Var2 = (gg7) this.c;
                int i22 = this.b;
                e eVar = (e) this.d;
                gg7Var2.getConnectionsManager().cancelRequest(i22, true);
                eVar.setVisibleDialog(null);
                return;
            case 15:
                pf7 pf7Var = (pf7) this.c;
                int i23 = this.b;
                HashMap hashMap = (HashMap) this.d;
                ArrayList arrayList6 = pf7Var.b;
                arrayList6.clear();
                pf7Var.f = -1;
                pf7Var.g = -1;
                for (int i24 = 0; i24 < i23; i24++) {
                    arrayList6.add(null);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    arrayList6.set(((Integer) entry.getKey()).intValue(), (TLRPC.Photo) entry.getValue());
                }
                pf7Var.h.getNotificationCenter().k(ws7.k3, pf7Var);
                pf7Var.a(0, 80);
                return;
            case 16:
                ((wi7) this.c).getNotificationCenter().k(ws7.t1, (Long) this.d, Integer.valueOf(this.b), Boolean.TRUE);
                return;
            case 17:
                wi7 wi7Var = (wi7) this.c;
                int i25 = this.b;
                p71 p71Var = (p71) this.d;
                ri7 ri7Var = new ri7();
                try {
                    try {
                        SQLiteCursor queryFinalized = wi7Var.b.queryFinalized("SELECT offset_pos, read_pos, updated_at FROM news_feed_state WHERE feed_type = " + i25, new Object[0]);
                        try {
                            if (queryFinalized.next()) {
                                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    ri7Var.d = zxb.a(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    byteBufferValue2.reuse();
                                }
                                NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(1);
                                if (byteBufferValue3 != null) {
                                    ri7Var.e = zxb.a(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                    byteBufferValue3.reuse();
                                }
                                ri7Var.f = queryFinalized.longValue(2);
                            }
                            queryFinalized.dispose();
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            SQLiteCursor queryFinalized2 = wi7Var.b.queryFinalized("SELECT data FROM news_feed_messages WHERE feed_type = " + i25 + " ORDER BY pos ASC", new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    NativeByteBuffer byteBufferValue4 = queryFinalized2.byteBufferValue(0);
                                    if (byteBufferValue4 != null) {
                                        fac TLdeserialize = fac.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                        byteBufferValue4.reuse();
                                        if (TLdeserialize != null && !(TLdeserialize instanceof uhc) && TLdeserialize.peer_id != null) {
                                            ri7Var.a.add(TLdeserialize);
                                            wi7.b(TLdeserialize.peer_id, arrayList7, arrayList8);
                                            wi7.d(TLdeserialize, arrayList7, arrayList8, null);
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLiteCursor3 = queryFinalized2;
                                    wi7Var.p(e, true);
                                    pm.h3(new zf7(p71Var, ri7Var, (byte) 13));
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
                                wi7Var.T(TextUtils.join(",", arrayList8), ri7Var.c);
                            }
                            if (!arrayList7.isEmpty()) {
                                wi7Var.o0(arrayList7, ri7Var.b, false);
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
                pm.h3(new zf7(p71Var, ri7Var, (byte) 13));
                return;
            case 18:
                ((NativeInstance) this.c).lambda$onEmitJoinPayload$3(this.b, (String) this.d);
                return;
            case 19:
                ((ws7) this.c).k(this.b, (Object[]) this.d);
                return;
            case 20:
                vu7 vu7Var = (vu7) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i26 = this.b;
                vu7Var.w.addAll(0, arrayList9);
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
                pz7 pz7Var = (pz7) this.c;
                t75 t75Var = (t75) this.d;
                int i27 = this.b;
                pz7Var.run();
                pm.h3(new io0(pm.X2(rf6.a0(null, null, 2131749428, mz7.n(t75Var.b), rf6.x(i27, true))), c == true ? 1 : 0));
                return;
            case 22:
                OpusDred.lambda$download$7((TLObject) this.c, (jxb) this.d, this.b);
                return;
            case 23:
                g38 g38Var = (g38) this.c;
                b21 b21Var2 = (b21) this.d;
                int i28 = this.b;
                if (g38Var.s0.getCurrentBrush() instanceof b21) {
                    g38Var.G0 = true;
                }
                g38Var.s(b21Var2);
                s18 s18Var2 = g38Var.O0;
                int i29 = s18Var2.d + 1;
                s18Var2.a(i29);
                pm.Q3(s18Var2.a[i29], i28);
                s18Var2.e = true;
                return;
            case 24:
                q38 q38Var = (q38) this.c;
                q38Var.e((kga) this.d, this.b, q38Var.h);
                q38Var.h = null;
                return;
            case 25:
                m mVar = (m) this.c;
                int i30 = this.b;
                Intent intent2 = (Intent) this.d;
                if (i30 == -1) {
                    Parcelable.Creator<p78> creator = p78.CREATOR;
                    byte[] byteArrayExtra = intent2.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                    p78 p78Var = (p78) (byteArrayExtra != null ? q8i.a(byteArrayExtra, creator) : null);
                    if (p78Var == null || (str = p78Var.h) == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject("paymentMethodData");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenizationData");
                        jSONObject2.getString(TeXSymbolParser.TYPE_ATTR);
                        String string = jSONObject2.getString("token");
                        if (mVar.O0 == null && mVar.Q0 == null) {
                            c27 a = zci.a(string);
                            mVar.A0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) a.c, (String) a.b);
                            be1 be1Var = (be1) a.d;
                            mVar.B0 = be1Var.c() + " *" + be1Var.d();
                        } else {
                            f4c f4cVar = new f4c();
                            mVar.N0 = f4cVar;
                            f4cVar.payment_token = new nub();
                            mVar.N0.payment_token.data = jSONObject2.toString();
                            String optString = jSONObject.optString("description");
                            if (TextUtils.isEmpty(optString)) {
                                mVar.B0 = "Android Pay";
                            } else {
                                mVar.B0 = optString;
                            }
                        }
                        mVar.p0();
                    } catch (JSONException e5) {
                        qe4.g(e5, true);
                    }
                } else if (i30 == 1) {
                    int i31 = k90.b;
                    Status status = intent2 != null ? (Status) intent2.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status") : null;
                    StringBuilder sb = new StringBuilder("android pay error ");
                    sb.append(status != null ? status.b : "");
                    qe4.d(sb.toString());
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
                fi8 fi8Var = (fi8) this.c;
                Uri uri = (Uri) this.d;
                int i32 = this.b;
                fi8Var.getClass();
                try {
                    File file = new File(uri.getPath());
                    int i33 = zhf.w0;
                    Point point = pm.q;
                    tn tnVar = new tn(file, true, 0L, 0, null, null, null, 0L, i33, false, point.x, point.y, null, 0, true);
                    Bitmap q = tnVar.q(0L, false);
                    tnVar.u();
                    pm.h3(new t85((Object) fi8Var, i32, (Object) q, (byte) 27));
                    return;
                } catch (Throwable th5) {
                    qe4.g(th5, true);
                    pm.h3(new ke8(fi8Var, (byte) 11));
                    return;
                }
            case 27:
                fi8 fi8Var2 = (fi8) this.c;
                int i34 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                if (i34 == fi8Var2.a) {
                    fi8Var2.setImageBitmap(bitmap);
                    fi8Var2.c = true;
                    fi8Var2.b = false;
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
                pm.g(str6);
                if (i35 == profileActivity.a3) {
                    j41.b0(profileActivity).i(rf6.M0(2131753675, null)).j();
                    return;
                } else {
                    j41.b0(profileActivity).i(rf6.M0(2131743607, null)).j();
                    return;
                }
        }
    }

    public /* synthetic */ t85(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ t85(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
