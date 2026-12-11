// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qec implements a6a, kq3, bnb, za4, mh9, xmd, OnCompleteListener, twd, nid, Continuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public qec(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.b = new o58();
                this.c = new i8d();
                break;
            case 6:
            default:
                this.b = new ot(0);
                this.c = new vn6();
                break;
            case 7:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m(Object obj, Object obj2) {
        boolean z;
        aua auaVar;
        tzd tzdVar;
        aua auaVar2;
        hb4 hb4Var;
        ny nyVar = (ny) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        g1e g1eVar = (g1e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        g1eVar.getClass();
        sd6 j = nyVar.j();
        qd6 qd6Var = j.b;
        qd6Var.getClass();
        k0f k0fVar = g1eVar.B;
        hb4[] hb4VarArr = k0fVar == null ? null : k0fVar.b;
        if (hb4VarArr != null) {
            int length = hb4VarArr.length;
            ?? r11 = 0;
            while (true) {
                if (r11 >= length) {
                    hb4Var = null;
                    break;
                }
                hb4Var = hb4VarArr[r11];
                if ("location_updates_with_callback".equals(hb4Var.a)) {
                    break;
                } else {
                    r11++;
                }
            }
            if (hb4Var != null && hb4Var.b() >= 1) {
                z = true;
                auaVar = g1eVar.G;
                synchronized (auaVar) {
                    try {
                        try {
                            tzd tzdVar2 = (tzd) g1eVar.G.get(qd6Var);
                            if (tzdVar2 == null || z) {
                                tzdVar = new tzd(nyVar);
                                g1eVar.G.put(qd6Var, tzdVar);
                            } else {
                                tzdVar2.U(j);
                                tzdVar = tzdVar2;
                                tzdVar2 = null;
                            }
                            int identityHashCode = System.identityHashCode(qd6Var.a);
                            String str = qd6Var.b;
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                            sb.append(str);
                            sb.append("@");
                            sb.append(identityHashCode);
                            String sb2 = sb.toString();
                            if (z) {
                                ngf ngfVar = (ngf) g1eVar.k();
                                if (tzdVar2 == null) {
                                    tzdVar2 = null;
                                }
                                rxd rxdVar = new rxd(null, taskCompletionSource);
                                Parcel R = ngfVar.R();
                                int i = hud.a;
                                R.writeInt(1);
                                int r = i7f.r(R, 20293);
                                i7f.q(R, 1, 4);
                                R.writeInt(2);
                                i7f.f(R, 2, tzdVar2);
                                i7f.f(R, 3, tzdVar);
                                i7f.l(R, 6, sb2);
                                i7f.s(R, r);
                                R.writeInt(1);
                                locationRequest.writeToParcel(R, 0);
                                hud.c(R, rxdVar);
                                ngfVar.V(R, 88);
                                auaVar2 = auaVar;
                            } else {
                                ngf ngfVar2 = (ngf) g1eVar.k();
                                int i2 = locationRequest.a;
                                auaVar2 = auaVar;
                                long j2 = locationRequest.b;
                                long j3 = locationRequest.c;
                                long j4 = locationRequest.d;
                                long j5 = locationRequest.e;
                                int i3 = locationRequest.f;
                                float f = locationRequest.h;
                                boolean z2 = locationRequest.n;
                                long j6 = locationRequest.r;
                                int i4 = locationRequest.s;
                                int i5 = locationRequest.w;
                                String str2 = locationRequest.x;
                                boolean z3 = locationRequest.y;
                                WorkSource workSource = locationRequest.E;
                                q0e q0eVar = locationRequest.F;
                                String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                if (j3 == -1) {
                                    j3 = j2;
                                } else if (i2 != 105) {
                                    j3 = Math.min(j3, j2);
                                }
                                z1e z1eVar = new z1e(new LocationRequest(i2, j2, j3, Math.max(j4, j2), Long.MAX_VALUE, j5, i3, f, z2, j6 == -1 ? j2 : j6, i4, i5, str3, z3, new WorkSource(workSource), q0eVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                myd mydVar = new myd(taskCompletionSource, tzdVar);
                                int i6 = tzd.c;
                                IInterface queryLocalInterface = tzdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                IInterface ykfVar = queryLocalInterface instanceof oof ? (oof) queryLocalInterface : new ykf(tzdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                IInterface queryLocalInterface2 = mydVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                IInterface jveVar = queryLocalInterface2 instanceof t5f ? (t5f) queryLocalInterface2 : new jve(mydVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                Parcel R2 = ngfVar2.R();
                                int i7 = hud.a;
                                R2.writeInt(1);
                                int r2 = i7f.r(R2, 20293);
                                i7f.q(R2, 1, 4);
                                R2.writeInt(1);
                                i7f.k(R2, 2, z1eVar, 0);
                                i7f.f(R2, 5, ykfVar.asBinder());
                                i7f.f(R2, 6, jveVar.asBinder());
                                i7f.l(R2, 8, sb2);
                                i7f.s(R2, r2);
                                ngfVar2.V(R2, 59);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = auaVar;
                        throw th;
                    }
                }
            }
        }
        z = false;
        auaVar = g1eVar.G;
        synchronized (auaVar) {
        }
    }

    public final void A(Status status, boolean z) {
        HashMap hashMap;
        HashMap hashMap2;
        Map map = (Map) this.b;
        synchronized (map) {
            hashMap = new HashMap(map);
        }
        Map map2 = (Map) this.c;
        synchronized (map2) {
            hashMap2 = new HashMap(map2);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).e(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new ap(status));
            }
        }
    }

    public final void B(sue sueVar) {
        try {
            J(sueVar, (yye) this.b);
        } catch (Throwable th) {
            nud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void C(sue sueVar, int i, long j) {
        try {
            nye nyeVar = (nye) ((yye) this.b).g();
            nyeVar.b();
            yye.p((yye) nyeVar.b, i);
            yye yyeVar = (yye) nyeVar.a();
            this.b = yyeVar;
            if (j != 0) {
                nye nyeVar2 = (nye) yyeVar.g();
                nyeVar2.b();
                yye.r((yye) nyeVar2.b, j);
                yyeVar = (yye) nyeVar2.a();
            }
            J(sueVar, yyeVar);
        } catch (Throwable th) {
            nud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void D(sue sueVar, long j, boolean z) {
        try {
            gue gueVar = (gue) sueVar.g();
            s0f s0fVar = (s0f) sueVar.o().g();
            s0fVar.b();
            s1f.n((s1f) s0fVar.b, z);
            gueVar.b();
            sue.r((sue) gueVar.b, (s1f) s0fVar.a());
            sue sueVar2 = (sue) gueVar.a();
            yye yyeVar = (yye) this.b;
            if (j != 0) {
                nye nyeVar = (nye) yyeVar.g();
                nyeVar.b();
                yye.r((yye) nyeVar.b, j);
                yyeVar = (yye) nyeVar.a();
            }
            J(sueVar2, yyeVar);
        } catch (Throwable th) {
            nud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void E(sue sueVar, int i, long j, boolean z) {
        try {
            nye nyeVar = (nye) ((yye) this.b).g();
            nyeVar.b();
            yye.p((yye) nyeVar.b, i);
            this.b = (yye) nyeVar.a();
            gue gueVar = (gue) sueVar.g();
            s0f s0fVar = (s0f) sueVar.o().g();
            s0fVar.b();
            s1f.n((s1f) s0fVar.b, z);
            gueVar.b();
            sue.r((sue) gueVar.b, (s1f) s0fVar.a());
            sue sueVar2 = (sue) gueVar.a();
            yye yyeVar = (yye) this.b;
            if (j != 0) {
                nye nyeVar2 = (nye) yyeVar.g();
                nyeVar2.b();
                yye.r((yye) nyeVar2.b, j);
                yyeVar = (yye) nyeVar2.a();
            }
            J(sueVar2, yyeVar);
        } catch (Throwable th) {
            nud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void F(ixe ixeVar) {
        try {
            y1f t = g2f.t();
            t.c((yye) this.b);
            t.b();
            g2f.p((g2f) t.b, ixeVar);
            ((w41) this.c).o((g2f) t.a());
        } catch (Throwable th) {
            nud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void G(m3f m3fVar) {
        try {
            w41 w41Var = (w41) this.c;
            y1f t = g2f.t();
            t.c((yye) this.b);
            t.b();
            g2f.r((g2f) t.b, m3fVar);
            w41Var.o((g2f) t.a());
        } catch (Throwable th) {
            nud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void H(b4f b4fVar) {
        if (b4fVar == null) {
            return;
        }
        try {
            y1f t = g2f.t();
            t.c((yye) this.b);
            t.b();
            g2f.s((g2f) t.b, b4fVar);
            ((w41) this.c).o((g2f) t.a());
        } catch (Throwable th) {
            nud.i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // za4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(float f, int i) {
        boolean z;
        tbd tbdVar = (tbd) this.c;
        boolean z2 = true;
        if ((tbdVar.c() == 0.0f && tbdVar.s == 2) || tbdVar.s == 3) {
            tbdVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = tbdVar.x;
            int i3 = tbdVar.w;
            if (i2 != i3) {
                tbdVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                tbdVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        tbdVar.a();
    }

    public final void J(sue sueVar, yye yyeVar) {
        if (sueVar == null) {
            return;
        }
        try {
            y1f t = g2f.t();
            t.c(yyeVar);
            t.b();
            g2f.n((g2f) t.b, sueVar);
            ((w41) this.c).o((g2f) t.a());
        } catch (Throwable th) {
            nud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void K(sve sveVar, yye yyeVar) {
        try {
            y1f t = g2f.t();
            t.c(yyeVar);
            t.b();
            g2f.o((g2f) t.b, sveVar);
            ((w41) this.c).o((g2f) t.a());
        } catch (Throwable th) {
            nud.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // kq3
    public final void a(String str, String str2) {
        dwc dwcVar = (dwc) this.c;
        lq3 lq3Var = (lq3) this.b;
        if (!dwcVar.K) {
            if (lq3Var == dwcVar.f) {
                dwcVar.a(str, str2);
                return;
            }
            return;
        }
        if (lq3Var == dwcVar.V) {
            dwcVar.V = null;
            if (!str.isEmpty()) {
                dwcVar.v(lq3Var, str);
            }
            dwcVar.f();
            lf4.b("VoiceLive: field: final words in (" + dwcVar.M.size() + " words)");
            dwcVar.p();
            return;
        }
        if (lq3Var != dwcVar.f) {
            return;
        }
        lf4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
        if (!str.isEmpty()) {
            dwcVar.v(lq3Var, str);
        }
        dwcVar.f = null;
        if (ybf.a == dwcVar) {
            ybf.a = null;
        }
        dwcVar.d = null;
        dwcVar.e = null;
        dwcVar.f();
        dwcVar.p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mh9
    public final void accept(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.a) {
            case 9:
                ogd ogdVar = new ogd((zd4) this.b, (TaskCompletionSource) obj2, objArr == true ? 1 : 0);
                fgd fgdVar = (fgd) ((chd) obj).k();
                ep epVar = (ep) this.c;
                Parcel c = fgdVar.c();
                tfd.c(c, ogdVar);
                tfd.b(c, epVar);
                fgdVar.d(c, 1);
                return;
            case 12:
                m(obj, obj2);
                return;
            default:
                rsd rsdVar = (rsd) this.b;
                String str = (String) this.c;
                zuf zufVar = (zuf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                f5f.j("Not connected to device", rsdVar.G == 2);
                nkd nkdVar = (nkd) zufVar.k();
                Parcel R = nkdVar.R();
                R.writeString(str);
                nkdVar.W(R, 5);
                synchronized (rsdVar.t) {
                    if (rsdVar.q != null) {
                        taskCompletionSource.setException(wzd.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        rsdVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override // a6a
    public final void b(o58 o58Var) {
        rec recVar = (rec) this.c;
        SparseArray sparseArray = recVar.h;
        jf1 jf1Var = (jf1) this.b;
        if (o58Var.A() != 0 || (o58Var.A() & 128) == 0) {
            return;
        }
        o58Var.O(6);
        int a = o58Var.a() / 4;
        for (int i = 0; i < a; i++) {
            o58Var.k(0, 4, jf1Var.b);
            jf1Var.l(0);
            int f = jf1Var.f(16);
            jf1Var.n(3);
            if (f == 0) {
                jf1Var.n(13);
            } else {
                int f2 = jf1Var.f(13);
                if (sparseArray.get(f2) == null) {
                    sparseArray.put(f2, new b6a(new jac(recVar, f2)));
                    recVar.n++;
                }
            }
        }
        if (recVar.a != 2) {
            sparseArray.remove(0);
        }
    }

    @Override // kq3
    public final void d(String[] strArr, float[] fArr, int i) {
        lq3 lq3Var = (lq3) this.b;
        dwc dwcVar = (dwc) this.c;
        if (lq3Var == dwcVar.f) {
            String[] h = kp3.h(strArr, fArr, i);
            dwcVar.J = h;
            gwc gwcVar = dwcVar.h;
            if (gwcVar != null) {
                gwcVar.setDetected(h);
            }
            uvc uvcVar = dwcVar.L;
            if (uvcVar != null) {
                uvcVar.setDetected(dwcVar.J);
            }
        }
    }

    @Override // kq3
    public final void e(float f) {
        lq3 lq3Var = (lq3) this.b;
        dwc dwcVar = (dwc) this.c;
        if (lq3Var == dwcVar.f) {
            dwcVar.e(f);
        }
    }

    @Override // nid
    public final void f(Bitmap bitmap) {
        sxa sxaVar = (sxa) this.b;
        sxaVar.b = bitmap;
        qif qifVar = (qif) this.c;
        qifVar.l = sxaVar;
        qifVar.b();
    }

    @Override // kq3
    public final void g(String str) {
        ((dwc) this.c).o((lq3) this.b, str, -1);
    }

    @Override // xmd
    public final void h(String str, long j, int i, imd imdVar, long j2, long j3) {
        ((qmd) this.c).g = null;
        xmd xmdVar = (xmd) this.b;
        if (xmdVar != null) {
            xmdVar.h(str, j, i, imdVar, j2, j3);
        }
    }

    @Override // bnb
    public final /* synthetic */ rmb i(int i, int i2, byte[] bArr) {
        return gp9.c(this, bArr, i2);
    }

    @Override // kq3
    public final void j(int i, String str) {
        ((dwc) this.c).o((lq3) this.b, str, i);
    }

    @Override // kq3
    public final void k(String str) {
        lq3 lq3Var = (lq3) this.b;
        dwc dwcVar = (dwc) this.c;
        if (lq3Var == dwcVar.f) {
            dwcVar.k(str);
        }
    }

    @Override // xmd
    public final void l(String str, long j, long j2, long j3) {
        xmd xmdVar = (xmd) this.b;
        if (xmdVar != null) {
            xmdVar.l(str, j, j2, j3);
        }
    }

    public final void n(zf9 zf9Var, k89 k89Var) {
        ot otVar = (ot) this.b;
        upc upcVar = (upc) otVar.get(zf9Var);
        if (upcVar == null) {
            upcVar = upc.a();
            otVar.put(zf9Var, upcVar);
        }
        upcVar.c = k89Var;
        upcVar.a |= 8;
    }

    public final void o(wb3 wb3Var) {
        synchronized (wb3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new doc(this, wb3Var, (byte) 1));
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        ve1 ve1Var;
        gqd gqdVar = (gqd) this.b;
        ve1 ve1Var2 = (ve1) this.c;
        r17 r17Var = gqdVar.b;
        dk6 dk6Var = gqd.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            dk6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(dk6Var.a, dk6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ve1Var2.y)));
                boolean z3 = !z && ve1Var2.y;
                if (r17Var != null || (ve1Var = gqdVar.c) == null) {
                }
                boolean z4 = ve1Var.w;
                boolean z5 = ve1Var.s;
                s17 s17Var = new s17();
                if (Build.VERSION.SDK_INT >= 30) {
                    s17Var.b = z3;
                    s17Var.d = z4;
                    s17Var.c = z5;
                }
                r17.i(new t17(s17Var));
                Log.i(dk6Var.a, dk6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(gqdVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    prd prdVar = gqdVar.e;
                    f5f.h(prdVar);
                    npd npdVar = new npd(prdVar);
                    r17.b();
                    r17.c().f = npdVar;
                    wif.a(yef.c0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(dk6Var.a, dk6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ve1Var2.y)));
        if (z) {
        }
        if (r17Var != null) {
        }
    }

    public final boolean p() {
        hzc hzcVar = (hzc) this.c;
        return hzcVar.R0 > 0.0f || hzcVar.v0();
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        tbd tbdVar = (tbd) this.c;
        tbdVar.c.a(f);
        tbdVar.d.a(f);
        tbdVar.b.a(f);
        ((Runnable) this.b).run();
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(i8d.b(r11, r6)) == false) goto L58;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29, types: [int] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r14v11, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r4v32, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    @Override // bnb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(byte[] bArr, int i, int i2, anb anbVar, sv2 sv2Var) {
        k8d k8dVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        qec qecVar = this;
        o58 o58Var = (o58) qecVar.b;
        o58Var.L(i + i2, bArr);
        o58Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            r8d.d(o58Var);
            while (!TextUtils.isEmpty(o58Var.n(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                boolean z = false;
                int i4 = -1;
                int i5 = 0;
                char c2 = 65535;
                while (true) {
                    ?? r9 = 1;
                    if (c2 == 65535) {
                        i5 = o58Var.b;
                        String n = o58Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        o58Var.N(i5);
                        if (c2 == 0) {
                            k1f.b(new op9(arrayList2), anbVar, sv2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(o58Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    ih6.i("A style block was found after the first cue.");
                                    return;
                                }
                                o58Var.n(StandardCharsets.UTF_8);
                                i8d i8dVar = (i8d) qecVar.c;
                                o58 o58Var2 = i8dVar.a;
                                StringBuilder sb2 = i8dVar.b;
                                sb2.setLength(0);
                                int i6 = o58Var.b;
                                while (!TextUtils.isEmpty(o58Var.n(StandardCharsets.UTF_8))) {
                                }
                                o58Var2.L(o58Var.b, o58Var.a);
                                o58Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    i8d.c(o58Var2);
                                    if (o58Var2.a() >= 5 && "::cue".equals(o58Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = o58Var2.b;
                                        String b = i8d.b(o58Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                o58Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = o58Var2.b;
                                                int i9 = o58Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) o58Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = o58Var2.y((i8 - 1) - o58Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(i8d.b(o58Var2, sb2))) {
                                                j8d j8dVar = new j8d();
                                                j8dVar.a = "";
                                                j8dVar.b = "";
                                                j8dVar.c = Collections.EMPTY_SET;
                                                j8dVar.d = "";
                                                j8dVar.e = str2;
                                                j8dVar.g = z;
                                                j8dVar.i = z;
                                                j8dVar.j = i4;
                                                j8dVar.k = i4;
                                                j8dVar.l = i4;
                                                j8dVar.m = i4;
                                                j8dVar.n = i4;
                                                j8dVar.p = i4;
                                                j8dVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = i8d.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            j8dVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = nkc.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        j8dVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        j8dVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        j8dVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        g5f.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        j8dVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = o58Var2.b;
                                                    str5 = i8d.b(o58Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        o58Var2.N(i11);
                                                        i8d.c(o58Var2);
                                                        String a = i8d.a(o58Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(i8d.b(o58Var2, sb2))) {
                                                            i8d.c(o58Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = o58Var2.b;
                                                                    String b2 = i8d.b(o58Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        o58Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = o58Var2.b;
                                                                String b3 = i8d.b(o58Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        o58Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    j8dVar.f = co2.a(sb, true);
                                                                    j8dVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        j8dVar.h = co2.a(sb, true);
                                                                        j8dVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                j8dVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                j8dVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            j8dVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                j8dVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            j8dVar.e = m0e.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    j8dVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = i8d.d.matcher(m0e.c(sb));
                                                                                if (matcher2.matches()) {
                                                                                    String group2 = matcher2.group(2);
                                                                                    group2.getClass();
                                                                                    switch (group2.hashCode()) {
                                                                                        case 37:
                                                                                            if (group2.equals("%")) {
                                                                                                c = 0;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 3240:
                                                                                            if (group2.equals("em")) {
                                                                                                c = 1;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 3592:
                                                                                            if (group2.equals("px")) {
                                                                                                c = 2;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                    }
                                                                                    c = 65535;
                                                                                    switch (c) {
                                                                                        case 0:
                                                                                            r0 = 1;
                                                                                            j8dVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            j8dVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            j8dVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            xpb.b();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    j8dVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    hod.f("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            j8dVar.l = 1;
                                                                        }
                                                                        z4 = r0;
                                                                        z3 = z5;
                                                                        z = false;
                                                                    }
                                                                }
                                                                r0 = i3;
                                                                z4 = r0;
                                                                z3 = z5;
                                                                z = false;
                                                            }
                                                            r0 = 1;
                                                            z4 = r0;
                                                            z3 = z5;
                                                            z = false;
                                                        }
                                                    }
                                                    r0 = z4;
                                                    z4 = r0;
                                                    z3 = z5;
                                                    z = false;
                                                }
                                                boolean z7 = z4;
                                                if ("}".equals(str5)) {
                                                    arrayList3.add(j8dVar);
                                                }
                                                r9 = z7;
                                                z = false;
                                                i4 = -1;
                                                str2 = null;
                                            }
                                        }
                                    }
                                    str = str2;
                                    if (str == null) {
                                    }
                                }
                            } else if (c2 == 3) {
                                Pattern pattern = p8d.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = o58Var.n(charset);
                                if (n2 == null) {
                                    k8dVar = null;
                                } else {
                                    Pattern pattern2 = p8d.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        k8dVar = p8d.d(null, matcher3, o58Var, arrayList);
                                    } else {
                                        k8dVar = null;
                                        String n3 = o58Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                k8dVar = p8d.d(n2.trim(), matcher4, o58Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (k8dVar != null) {
                                    arrayList2.add(k8dVar);
                                }
                            }
                            qecVar = this;
                        }
                    }
                }
            }
        } catch (r58 e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // bnb
    public final int s() {
        return 1;
    }

    public final k89 t(zf9 zf9Var, int i) {
        upc upcVar;
        k89 k89Var;
        ot otVar = (ot) this.b;
        int d = otVar.d(zf9Var);
        if (d >= 0 && (upcVar = (upc) otVar.i(d)) != null) {
            int i2 = upcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                upcVar.a = i3;
                if (i == 4) {
                    k89Var = upcVar.b;
                } else if (i == 8) {
                    k89Var = upcVar.c;
                } else {
                    ih6.i("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    otVar.g(d);
                    upcVar.a = 0;
                    upcVar.b = null;
                    upcVar.c = null;
                    upc.d.r0(upcVar);
                }
                return k89Var;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        jx9 jx9Var = (jx9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : jx9Var.d(bundle).onSuccessTask(wq3.d, ujd.a);
    }

    public final void u(zf9 zf9Var) {
        upc upcVar = (upc) ((ot) this.b).get(zf9Var);
        if (upcVar == null) {
            return;
        }
        upcVar.a &= -2;
    }

    public final void v(zf9 zf9Var) {
        ot otVar = (ot) this.b;
        vn6 vn6Var = (vn6) this.c;
        int m = vn6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            }
            if (zf9Var == vn6Var.n(m)) {
                Object[] objArr = vn6Var.c;
                Object obj = objArr[m];
                Object obj2 = iod.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    vn6Var.a = true;
                }
            } else {
                m--;
            }
        }
        upc upcVar = (upc) otVar.get(zf9Var);
        if (upcVar != null) {
            otVar.remove(zf9Var);
            upcVar.a = 0;
            upcVar.b = null;
            upcVar.c = null;
            upc.d.r0(upcVar);
        }
    }

    public final void w(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new tdb((Object) this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    public final void x(poc pocVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new hjc(this, pocVar, (byte) 15));
        }
    }

    public final int y(Context context, h55 h55Var) {
        f5f.h(context);
        f5f.h(h55Var);
        int i = 0;
        if (!h55Var.v()) {
            return 0;
        }
        int i2 = h55Var.i();
        int z = z(i2);
        if (z != -1) {
            return z;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            int i3 = 0;
            while (true) {
                if (i3 >= sparseIntArray.size()) {
                    i = -1;
                    break;
                }
                int keyAt = sparseIntArray.keyAt(i3);
                if (keyAt > i2 && sparseIntArray.get(keyAt) == 0) {
                    break;
                }
                i3++;
            }
            if (i == -1) {
                i = ((m55) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int z(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    @Override // bnb
    public final void reset() {
    }

    public /* synthetic */ qec(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ qec(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // a6a
    public final void c(d1c d1cVar, na4 na4Var, tec tecVar) {
    }

    public qec(Context context) {
        this.a = (byte) 23;
        this.c = new AtomicLong(-1L);
        this.b = new zd4(context, zd4.o, new ssb("mlkit:vision"), j55.c);
    }

    public qec(Context context, yye yyeVar) {
        this.a = (byte) 15;
        w41 w41Var = new w41((byte) 12);
        try {
            pdc.b(context);
            w41Var.c = pdc.a().c(z61.e).a("PLAY_BILLING_LIBRARY", new x54("proto"), new ojd());
        } catch (Throwable unused) {
            w41Var.b = true;
        }
        this.c = w41Var;
        this.b = yyeVar;
    }

    public qec(IBinder iBinder) {
        this.a = (byte) 22;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new x0e(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public qec(r0e r0eVar) {
        this.a = (byte) 20;
        this.c = new c6f();
        this.b = r0eVar;
        wff.M3();
    }

    public qec(m55 m55Var) {
        this.a = (byte) 8;
        this.b = new SparseIntArray();
        f5f.h(m55Var);
        this.c = m55Var;
    }

    public /* synthetic */ qec(byte b, boolean z) {
        this.a = b;
    }

    public qec(Handler handler, eoc eocVar) {
        this.a = (byte) 1;
        if (eocVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = eocVar;
    }

    public qec(dwc dwcVar) {
        this.a = (byte) 3;
        this.c = dwcVar;
    }

    public qec(rec recVar) {
        this.a = (byte) 0;
        this.c = recVar;
        this.b = new jf1(4, new byte[4]);
    }
}
