// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g56 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ g56(int i, bvb bvbVar, e eVar, vge vgeVar) {
        this.a = (byte) 21;
        this.b = i;
        this.c = bvbVar;
        this.d = eVar;
        this.e = vgeVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:196:0x055e  */
    /* JADX WARN: Type inference failed for: r7v0, types: [k84] */
    /* JADX WARN: Type inference failed for: r7v6, types: [vz0] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        SQLiteCursor sQLiteCursor;
        TLObject tLObject;
        NativeByteBuffer byteBufferValue;
        JSONObject jSONObject;
        int i2;
        SQLiteCursor sQLiteCursor2;
        NativeByteBuffer byteBufferValue2;
        byte b = 2;
        SQLiteCursor sQLiteCursor3 = null;
        k84 k84Var = null;
        byte b2 = 1;
        int i3 = 0;
        switch (this.a) {
            case 0:
                u56 u56Var = (u56) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                int i4 = this.b;
                pnd pndVar = (pnd) this.e;
                a89 a89Var = u56Var.m1;
                ArrayList arrayList2 = u56Var.u2;
                arrayList2.clear();
                ArrayList arrayList3 = u56Var.t2;
                arrayList3.clear();
                arrayList2.addAll(arrayList);
                for (int i5 = 0; i5 < i4; i5++) {
                    arrayList3.add(pndVar.chats.get(i5));
                }
                u56Var.C2 = false;
                u56Var.D2.b(u56Var.h2 + 4);
                int i6 = 0;
                while (true) {
                    if (i6 >= a89Var.getChildCount()) {
                        i = 0;
                    } else if (a89Var.getChildAt(i6) instanceof s56) {
                        i = a89Var.getChildAt(i6).getTop();
                    } else {
                        i6++;
                    }
                }
                u56Var.t1();
                if (u56Var.f2 >= 0 && i != 0) {
                    ((h66) a89Var.getLayoutManager()).g1(u56Var.f2 + 1, i);
                }
                if (u56Var.G2 == null) {
                    u56Var.G2 = u56.b1(u56Var.b2, u56Var.a);
                }
                int max = Math.max(arrayList3.size(), u56Var.G2.b);
                r56 r56Var = u56Var.r2;
                if (r56Var != null) {
                    r56Var.j(max, false);
                    u56Var.r2.setBagePosition(max / u56Var.G2.c);
                    r56 r56Var2 = u56Var.r2;
                    r56Var2.L = true;
                    r56Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                gb6 gb6Var = (gb6) this.c;
                int i7 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                bvb bvbVar = (bvb) this.e;
                if (gb6Var.w) {
                    return;
                }
                if (!gb6Var.I && i7 == gb6Var.H) {
                    if (tLObject2 instanceof Vector) {
                        if (((Vector) tLObject2).toIntArray().contains(Integer.valueOf(gb6Var.H))) {
                            gb6Var.v();
                        } else {
                            gb6Var.x();
                        }
                    } else if (tLObject2 instanceof hsd) {
                        hsd hsdVar = (hsd) tLObject2;
                        rd7.w1(gb6Var.e).o4(hsdVar.users, false);
                        rd7.w1(gb6Var.e).h4(hsdVar.chats, false);
                        gb6Var.s = hsdVar.call;
                        jq7.f(gb6Var.e).k(jq7.H2, Long.valueOf(gb6Var.s.id));
                    } else if (bvbVar != null) {
                        if ("GROUPCALL_JOIN_MISSING".equals(bvbVar.text)) {
                            xc4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                            pm.h3(new eb6(gb6Var, (byte) 4));
                        } else if ("GROUPCALL_INVALID".equalsIgnoreCase(bvbVar.text)) {
                            pm.h3(new eb6(gb6Var, (byte) 5));
                        }
                    }
                }
                if (gb6Var.L) {
                    Runnable runnable = gb6Var.M;
                    if (runnable != null) {
                        pm.r(runnable);
                    }
                    eb6 eb6Var = new eb6(gb6Var, (byte) 6);
                    gb6Var.M = eb6Var;
                    pm.i3(eb6Var, 4000L);
                    return;
                }
                return;
            case 2:
                ((md6) this.c).f((jd6) this.d, null, true, this.b, (xa7) this.e);
                return;
            case 3:
                ut6 ut6Var = (ut6) this.c;
                jpd jpdVar = (jpd) this.d;
                String str = (String) this.e;
                int i8 = this.b;
                try {
                    if (jpdVar != null) {
                        SQLitePreparedStatement executeFast = ut6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(jpdVar.getObjectSize());
                        jpdVar.serializeToStream(nativeByteBuffer);
                        executeFast.bindString(1, str);
                        executeFast.bindByteBuffer(2, nativeByteBuffer);
                        executeFast.bindInteger(3, i8);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = ut6Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i8);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 4:
                a17 a17Var = (a17) this.c;
                IBinder iBinder = (IBinder) this.d;
                int i9 = this.b;
                l9a l9aVar = (l9a) this.e;
                qg2 qg2Var = a17Var.b;
                qg2Var.P();
                ey6 t = qg2Var.t(iBinder);
                is2 is2Var = t != null ? (is2) ((cu) qg2Var.c).get(t) : null;
                r7 = is2Var != null ? is2Var.b : 0;
                if (r7 != 0) {
                    synchronized (r7.d) {
                        p7a p7aVar = (p7a) ((cu) r7.e).remove(Integer.valueOf(i9));
                        if (p7aVar != null) {
                            if (p7aVar.r.getClass() == l9a.class) {
                                p7aVar.m(l9aVar);
                            } else {
                                dog.g("SequencedFutureManager", "Type mismatch, expected " + p7aVar.r.getClass() + ", but was " + l9a.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                a17 a17Var2 = (a17) this.c;
                IBinder iBinder2 = (IBinder) this.d;
                w07 w07Var = (w07) this.e;
                int i10 = this.b;
                ey6 t2 = a17Var2.b.t(iBinder2);
                if (t2 != null) {
                    w07Var.a(t2, i10);
                    return;
                }
                return;
            case 6:
                ((rd7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (bce) this.d, (bvb) this.e);
                return;
            case 7:
                ((rd7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (lbe) this.d, (bvb) this.e);
                return;
            case 8:
                ((rd7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (wae) this.d, (bvb) this.e);
                return;
            case 9:
                ((rd7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (wbe) this.d, (bvb) this.e);
                return;
            case 10:
                rd7 rd7Var = (rd7) this.c;
                xj6 xj6Var = (xj6) this.d;
                xj6 xj6Var2 = (xj6) this.e;
                int i11 = this.b;
                rd7Var.R1 = false;
                if (xj6Var == null && xj6Var2 == null) {
                    rd7Var.S1 = 0;
                    rd7Var.T1 = null;
                    rd7Var.U1 = null;
                    return;
                }
                rd7Var.S1 = i11;
                rd7Var.T1 = xj6Var;
                rd7Var.U1 = xj6Var2;
                if (rd7Var.V1 != null) {
                    Utilities.d.a(rd7Var.V1);
                    rd7Var.V1 = null;
                }
                if (rd7Var.G(false)) {
                    return;
                }
                rd7Var.V1 = new vb7(rd7Var, b);
                Utilities.d.c(rd7Var.V1, Math.abs(rd7Var.getConnectionsManager().getCurrentTime() - rd7Var.S1) * 1000);
                return;
            case 11:
                rd7 rd7Var2 = (rd7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i12 = this.b;
                tc7 tc7Var = (tc7) this.e;
                if (!(tLObject3 instanceof xhd)) {
                    tc7Var.a = false;
                    return;
                }
                xhd xhdVar = (xhd) tLObject3;
                rd7Var2.h4(xhdVar.chats, false);
                rd7Var2.o4(xhdVar.users, false);
                SparseArray sparseArray = rd7Var2.i0;
                tc7 tc7Var2 = new tc7();
                tc7Var2.a = false;
                tc7Var2.b = System.currentTimeMillis();
                tc7Var2.c = xhdVar;
                sparseArray.put(i12, tc7Var2);
                rd7Var2.getNotificationCenter().k(jq7.I5, Integer.valueOf(i12));
                return;
            case 12:
                hg7 hg7Var = (hg7) this.c;
                int i13 = this.b;
                String str2 = (String) this.d;
                RequestDelegate requestDelegate = (RequestDelegate) this.e;
                try {
                    hg7Var.b.executeFast("DELETE FROM botcache WHERE date < " + i13).stepThis().dispose();
                    sQLiteCursor = hg7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", str2);
                    try {
                        try {
                            if (sQLiteCursor.next()) {
                                try {
                                    byteBufferValue = sQLiteCursor.byteBufferValue(0);
                                } catch (Exception e2) {
                                    e = e2;
                                    tLObject = null;
                                }
                                if (byteBufferValue != null) {
                                    int readInt32 = byteBufferValue.readInt32(false);
                                    tLObject = readInt32 == 911761060 ? nld.a(byteBufferValue, readInt32, false) : old.a(byteBufferValue, readInt32, false);
                                    try {
                                        try {
                                            byteBufferValue.reuse();
                                        } catch (Exception e3) {
                                            e = e3;
                                            try {
                                                hg7Var.p(e, true);
                                                sQLiteCursor.dispose();
                                                requestDelegate.run(tLObject, null);
                                                return;
                                            } catch (Exception e4) {
                                                e = e4;
                                                hg7Var.p(e, true);
                                                requestDelegate.run(tLObject, null);
                                                if (sQLiteCursor != null) {
                                                    sQLiteCursor.dispose();
                                                    return;
                                                }
                                                return;
                                            }
                                        }
                                        sQLiteCursor.dispose();
                                        requestDelegate.run(tLObject, null);
                                        return;
                                    } catch (Throwable th) {
                                        th = th;
                                        requestDelegate.run(tLObject, null);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        throw th;
                                    }
                                }
                            }
                            tLObject = null;
                            sQLiteCursor.dispose();
                            requestDelegate.run(tLObject, null);
                            return;
                        } catch (Exception e5) {
                            e = e5;
                            tLObject = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        tLObject = null;
                        requestDelegate.run(tLObject, null);
                        if (sQLiteCursor != null) {
                        }
                        throw th;
                    }
                } catch (Exception e6) {
                    e = e6;
                    sQLiteCursor = null;
                    tLObject = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = null;
                    tLObject = null;
                }
            case 13:
                TLObject tLObject4 = (TLObject) this.c;
                int i14 = this.b;
                o6e o6eVar = (o6e) this.d;
                zo7 zo7Var = (zo7) this.e;
                boolean b3 = dja.b(xfb.b, tLObject4);
                if (b3) {
                    ArrayList<Integer> arrayList4 = o6eVar.category_ids;
                    ejd f = vo7.f(i14);
                    if (f != null) {
                        f.selected = new ArrayList<>(arrayList4);
                        vo7.e(i14).r(i14);
                    }
                }
                zo7Var.a(Boolean.valueOf(b3));
                return;
            case 14:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str3 = (String) this.e;
                int i15 = this.b;
                ArrayList arrayList5 = notificationsCustomSettingsActivity.M;
                int[] iArr = notificationsCustomSettingsActivity.H;
                if (!(view instanceof tte)) {
                    notificationsCustomSettingsActivity.y0(true);
                    return;
                }
                String M0 = md6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str3, 0), iArr.length - 1, 0)], null);
                if (i15 >= 0 && i15 < arrayList5.size()) {
                    ((qs7) arrayList5.get(i15)).f = M0;
                }
                ((tte) view).c(md6.M0(2131742965, "Vibrate"), M0, true, true);
                return;
            case 15:
                boolean[] zArr = (boolean[]) this.c;
                sw0 sw0Var = (sw0) this.d;
                lee leeVar = (lee) this.e;
                int i16 = this.b;
                q5i.a = null;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (sw0Var != null) {
                    boolean z = sw0.U0;
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    sw0Var.v("oauth_result_failed", jSONObject);
                }
                if (leeVar == null || TextUtils.isEmpty(leeVar.url)) {
                    return;
                }
                c8e c8eVar = new c8e();
                c8eVar.url = leeVar.url;
                ConnectionsManager.getInstance(i16).sendRequest(c8eVar, null);
                return;
            case 16:
                opa opaVar = (opa) this.c;
                kxc kxcVar = (kxc) this.d;
                String str4 = (String) this.e;
                int i17 = this.b;
                opaVar.run();
                ww7.x(kxcVar, md6.a0(null, null, 2131749373, str4), null);
                String str5 = kxcVar.slug;
                if (TextUtils.isEmpty(str5)) {
                    return;
                }
                pm.i3(new kv1(i17, 0, 0L, str5, false), ww7.b[0]);
                return;
            case 17:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                qlc qlcVar = (qlc) this.d;
                String str6 = (String) this.e;
                int i18 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.V = md6.M0(2131747177, null);
                alertDialog$Builder.a.X = md6.M0(2131747178, null);
                alertDialog$Builder.j(md6.M0(2131751521, null), new po((Object) passkeysActivity, (Object) qlcVar, (Object) str6, i18, (byte) 6));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 18:
                Context context = (Context) this.c;
                int i19 = this.b;
                oxd oxdVar = (oxd) this.d;
                qjf qjfVar = (qjf) this.e;
                bf bfVar = new bf(3, null, context);
                bfVar.r(500L);
                bfVar.setOnCancelListener(new ko2(i19, ConnectionsManager.getInstance(i19).sendRequestTyped(oxdVar, new mc(r9 ? (byte) 1 : (byte) 0), new pa7(bfVar, qjfVar, (byte) 8)), qjfVar, b2));
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                xo5 xo5Var = (xo5) this.d;
                int i20 = this.b;
                String str7 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.m9;
                try {
                    try {
                        j84 j84Var = new j84(a.b);
                        j84Var.g(0);
                        j84Var.f(0);
                        j84Var.b = false;
                        k84Var = j84Var.a();
                        if (k84Var.c.k()) {
                            qg2 qg2Var2 = new qg2((byte) 16);
                            Bitmap bitmap = xo5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            qg2Var2.d = bitmap;
                            ke0 ke0Var = (ke0) qg2Var2.b;
                            ke0Var.a = width;
                            ke0Var.b = height;
                            ke0Var.c = i20;
                            pm.h3(new pq6((Object) photoViewer, (Object) str7, k84Var.q(qg2Var2).size() != 0, (byte) 14));
                        } else {
                            if (i21.a) {
                                xc4.d("face detection is not operational");
                            }
                            pm.h3(new uv7((Object) photoViewer, (Object) xo5Var, (Object) str7, (byte) 17));
                        }
                    } catch (Throwable th4) {
                        if (0 != 0) {
                            r7.l();
                        }
                        throw th4;
                    }
                } catch (Exception e7) {
                    xc4.g(e7, true);
                    if (0 == 0) {
                        return;
                    }
                }
                k84Var.l();
                return;
            case 20:
                ge8 ge8Var = (ge8) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                xj6 xj6Var3 = (xj6) this.e;
                d41.v(ge8Var.V2.H, null, frameLayout, xj6Var3.m(), xj6Var3.m() == 1 ? ((krb) xj6Var3.n(0)).id : 0L, this.b, -115203550, -1, 1500, false, null).j();
                return;
            case 21:
                sk.c0(this.b, (bvb) this.c, (e) this.d, (vge) this.e, new Object[0]);
                return;
            case 22:
                ((v19) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 23:
                v19 v19Var = (v19) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i21 = this.b;
                v19Var.e5 = false;
                if (v19Var.f5 == null) {
                    v19Var.f5 = bitmap2;
                    v19Var.g5 = iArr2;
                    v19Var.h5 = i21;
                    return;
                }
                return;
            case 24:
                p29 p29Var = (p29) this.c;
                ArrayList arrayList6 = p29Var.b;
                a9c a9cVar = (a9c) this.d;
                String str8 = (String) this.e;
                int i22 = this.b;
                int i23 = p29Var.a;
                if ((a9cVar.flags & TLObject.FLAG_30) != 0) {
                    o29 c = p29Var.c(a9cVar.quick_reply_shortcut_id);
                    if (c == null) {
                        o29 o29Var = new o29();
                        o29Var.a = a9cVar.quick_reply_shortcut_id;
                        o29Var.d = a9cVar.id;
                        n57 n57Var = new n57(i23, a9cVar, false, true);
                        o29Var.e = n57Var;
                        n57Var.s0(false);
                        if (str8 != null) {
                            o29Var.b = str8;
                            p29Var.a(str8);
                        }
                        o29Var.e.l(i22, str8);
                        o29Var.f = 1;
                        arrayList6.add(o29Var);
                        for (int i24 = 0; i24 < arrayList6.size(); i24++) {
                            ((o29) arrayList6.get(i24)).c = i24;
                        }
                        hg7 c0 = hg7.c0(i23);
                        c0.a.b(new u09(c0, o29Var, (byte) 10));
                        jq7.f(i23).k(jq7.H1, new Object[0]);
                    } else {
                        int i25 = c.d;
                        int i26 = a9cVar.id;
                        if (i25 == i26) {
                            c.d = i26;
                            n57 n57Var2 = new n57(i23, a9cVar, false, true);
                            c.e = n57Var2;
                            n57Var2.s0(false);
                            p29Var.l();
                            jq7.f(i23).k(jq7.H1, new Object[0]);
                        } else if ((a9cVar.flags & 32768) == 0) {
                            c.f++;
                            p29Var.l();
                            jq7.f(i23).k(jq7.H1, new Object[0]);
                        }
                    }
                }
                if (str8 == null && i22 == 0) {
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(a9cVar);
                    hg7.c0(i23).p1(arrayList7, true, true, false, cr3.q(i23).l(), false, 5, a9cVar.quick_reply_shortcut_id);
                    long e8 = yhf.h(i23).e();
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(new n57(i23, a9cVar, true, true));
                    rd7.w1(i23).E5(5, e8, arrayList8);
                    return;
                }
                return;
            case 25:
                ArrayList arrayList9 = (ArrayList) this.d;
                hg7 hg7Var2 = (hg7) this.c;
                int i27 = this.b;
                n64 n64Var = (n64) this.e;
                HashMap hashMap = new HashMap();
                int size = arrayList9.size();
                while (i2 < size) {
                    int i28 = i2 + 1;
                    Long l = (Long) arrayList9.get(i2);
                    long longValue = l.longValue();
                    hashMap.put(l, null);
                    try {
                        sQLiteCursor2 = hg7Var2.b.queryFinalized("SELECT data, hash FROM star_gift_attributes WHERE id = " + longValue, new Object[0]);
                        try {
                            try {
                                if (sQLiteCursor2.next() && (byteBufferValue2 = sQLiteCursor2.byteBufferValue(0)) != null) {
                                    ArrayList deserialize = Vector.deserialize((InputSerializedData) byteBufferValue2, (Vector.TLDeserializer) new tbc((byte) 23), false);
                                    byteBufferValue2.reuse();
                                    if (!deserialize.isEmpty()) {
                                        hashMap.put(l, new nd9(deserialize, sQLiteCursor2.longValue(1)));
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                sQLiteCursor3 = sQLiteCursor2;
                                if (sQLiteCursor3 != null) {
                                    sQLiteCursor3.dispose();
                                }
                                throw th;
                            }
                        } catch (Exception e9) {
                            e = e9;
                            xc4.g(e, true);
                            i2 = sQLiteCursor2 == null ? i28 : 0;
                            sQLiteCursor2.dispose();
                        }
                    } catch (Exception e10) {
                        e = e10;
                        sQLiteCursor2 = null;
                    } catch (Throwable th6) {
                        th = th6;
                    }
                    sQLiteCursor2.dispose();
                }
                pm.h3(new g56(i27, arrayList9, hashMap, n64Var));
                return;
            case 26:
                int i29 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                HashMap hashMap2 = (HashMap) this.c;
                n64 n64Var2 = (n64) this.e;
                HashMap l2 = pd9.l(i29);
                int size2 = arrayList10.size();
                while (i3 < size2) {
                    Object obj = arrayList10.get(i3);
                    i3++;
                    Long l3 = (Long) obj;
                    l3.getClass();
                    if (!l2.containsKey(l3)) {
                        l2.put(l3, (nd9) hashMap2.get(l3));
                    }
                }
                n64Var2.run();
                return;
            case 27:
                dw9.c(((dw9) this.c).getContext(), this.b, ((aw9) this.d).a.g(), (ave) this.e);
                return;
            case 28:
                jx9 jx9Var = (jx9) this.c;
                a9c a9cVar2 = (a9c) this.d;
                cpd cpdVar = (cpd) this.e;
                int i30 = this.b;
                b9c b9cVar = a9cVar2.action;
                if (b9cVar instanceof TLRPC.TL_messageEncryptedAction) {
                    ypb ypbVar = b9cVar.encryptedAction;
                    if (!(ypbVar instanceof jqb) && !(ypbVar instanceof kqb)) {
                        cpdVar.date = 0;
                    }
                }
                jx9Var.getMessagesStorage().h2(a9cVar2.random_id, 0L, Integer.valueOf(a9cVar2.id), a9cVar2.id, cpdVar.date, 0, 0);
                pm.h3(new ft8((Object) jx9Var, (Object) a9cVar2, i30, (byte) 7));
                return;
            default:
                x8d x8dVar = (x8d) this.c;
                av0 av0Var = (av0) this.d;
                int i31 = this.b;
                w8d w8dVar = (w8d) this.e;
                if (x8dVar == null) {
                    av0Var.a(Boolean.FALSE, "cancelled");
                    return;
                } else {
                    tai.b(i31, w8dVar, x8dVar, av0Var);
                    return;
                }
        }
    }

    public /* synthetic */ g56(int i, ArrayList arrayList, HashMap hashMap, n64 n64Var) {
        this.a = (byte) 26;
        this.b = i;
        this.d = arrayList;
        this.c = hashMap;
        this.e = n64Var;
    }

    public /* synthetic */ g56(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ g56(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ g56(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ g56(ArrayList arrayList, hg7 hg7Var, int i, n64 n64Var) {
        this.a = (byte) 25;
        this.d = arrayList;
        this.c = hg7Var;
        this.b = i;
        this.e = n64Var;
    }
}
