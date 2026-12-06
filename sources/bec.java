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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bec implements o5a, iq3, jmb, wa4, rg9, lmd, OnCompleteListener, hwd, cid, Continuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public bec(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.b = new r48();
                this.c = new x7d();
                break;
            case 6:
            default:
                this.b = new ht(0);
                this.c = new qm6();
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
    private final void j(Object obj, Object obj2) {
        boolean z;
        kta ktaVar;
        hzd hzdVar;
        kta ktaVar2;
        eb4 eb4Var;
        jy jyVar = (jy) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        u0e u0eVar = (u0e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        u0eVar.getClass();
        oc6 j = jyVar.j();
        mc6 mc6Var = j.b;
        mc6Var.getClass();
        zze zzeVar = u0eVar.B;
        eb4[] eb4VarArr = zzeVar == null ? null : zzeVar.b;
        if (eb4VarArr != null) {
            int length = eb4VarArr.length;
            ?? r11 = 0;
            while (true) {
                if (r11 >= length) {
                    eb4Var = null;
                    break;
                }
                eb4Var = eb4VarArr[r11];
                if ("location_updates_with_callback".equals(eb4Var.a)) {
                    break;
                } else {
                    r11++;
                }
            }
            if (eb4Var != null && eb4Var.b() >= 1) {
                z = true;
                ktaVar = u0eVar.G;
                synchronized (ktaVar) {
                    try {
                        try {
                            hzd hzdVar2 = (hzd) u0eVar.G.get(mc6Var);
                            if (hzdVar2 == null || z) {
                                hzdVar = new hzd(jyVar);
                                u0eVar.G.put(mc6Var, hzdVar);
                            } else {
                                hzdVar2.U(j);
                                hzdVar = hzdVar2;
                                hzdVar2 = null;
                            }
                            int identityHashCode = System.identityHashCode(mc6Var.a);
                            String str = mc6Var.b;
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                            sb.append(str);
                            sb.append("@");
                            sb.append(identityHashCode);
                            String sb2 = sb.toString();
                            if (z) {
                                cgf cgfVar = (cgf) u0eVar.k();
                                if (hzdVar2 == null) {
                                    hzdVar2 = null;
                                }
                                fxd fxdVar = new fxd(null, taskCompletionSource);
                                Parcel R = cgfVar.R();
                                int i = vtd.a;
                                R.writeInt(1);
                                int r = u6f.r(R, 20293);
                                u6f.q(R, 1, 4);
                                R.writeInt(2);
                                u6f.f(R, 2, hzdVar2);
                                u6f.f(R, 3, hzdVar);
                                u6f.l(R, 6, sb2);
                                u6f.s(R, r);
                                R.writeInt(1);
                                locationRequest.writeToParcel(R, 0);
                                vtd.c(R, fxdVar);
                                cgfVar.V(R, 88);
                                ktaVar2 = ktaVar;
                            } else {
                                cgf cgfVar2 = (cgf) u0eVar.k();
                                int i2 = locationRequest.a;
                                ktaVar2 = ktaVar;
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
                                e0e e0eVar = locationRequest.F;
                                String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                if (j3 == -1) {
                                    j3 = j2;
                                } else if (i2 != 105) {
                                    j3 = Math.min(j3, j2);
                                }
                                n1e n1eVar = new n1e(new LocationRequest(i2, j2, j3, Math.max(j4, j2), Long.MAX_VALUE, j5, i3, f, z2, j6 == -1 ? j2 : j6, i4, i5, str3, z3, new WorkSource(workSource), e0eVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                ayd aydVar = new ayd(taskCompletionSource, hzdVar);
                                int i6 = hzd.c;
                                IInterface queryLocalInterface = hzdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                IInterface nkfVar = queryLocalInterface instanceof dof ? (dof) queryLocalInterface : new nkf(hzdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                IInterface queryLocalInterface2 = aydVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                IInterface yueVar = queryLocalInterface2 instanceof i5f ? (i5f) queryLocalInterface2 : new yue(aydVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                Parcel R2 = cgfVar2.R();
                                int i7 = vtd.a;
                                R2.writeInt(1);
                                int r2 = u6f.r(R2, 20293);
                                u6f.q(R2, 1, 4);
                                R2.writeInt(1);
                                u6f.k(R2, 2, n1eVar, 0);
                                u6f.f(R2, 5, nkfVar.asBinder());
                                u6f.f(R2, 6, yueVar.asBinder());
                                u6f.l(R2, 8, sb2);
                                u6f.s(R2, r2);
                                cgfVar2.V(R2, 59);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = ktaVar;
                        throw th;
                    }
                }
            }
        }
        z = false;
        ktaVar = u0eVar.G;
        synchronized (ktaVar) {
        }
    }

    public final void A(hue hueVar, int i, long j) {
        try {
            cye cyeVar = (cye) ((nye) this.b).g();
            cyeVar.b();
            nye.p((nye) cyeVar.b, i);
            nye nyeVar = (nye) cyeVar.a();
            this.b = nyeVar;
            if (j != 0) {
                cye cyeVar2 = (cye) nyeVar.g();
                cyeVar2.b();
                nye.r((nye) cyeVar2.b, j);
                nyeVar = (nye) cyeVar2.a();
            }
            G(hueVar, nyeVar);
        } catch (Throwable th) {
            bud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void B(hue hueVar, long j, boolean z) {
        try {
            vte vteVar = (vte) hueVar.g();
            h0f h0fVar = (h0f) hueVar.o().g();
            h0fVar.b();
            h1f.n((h1f) h0fVar.b, z);
            vteVar.b();
            hue.r((hue) vteVar.b, (h1f) h0fVar.a());
            hue hueVar2 = (hue) vteVar.a();
            nye nyeVar = (nye) this.b;
            if (j != 0) {
                cye cyeVar = (cye) nyeVar.g();
                cyeVar.b();
                nye.r((nye) cyeVar.b, j);
                nyeVar = (nye) cyeVar.a();
            }
            G(hueVar2, nyeVar);
        } catch (Throwable th) {
            bud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void C(hue hueVar, int i, long j, boolean z) {
        try {
            cye cyeVar = (cye) ((nye) this.b).g();
            cyeVar.b();
            nye.p((nye) cyeVar.b, i);
            this.b = (nye) cyeVar.a();
            vte vteVar = (vte) hueVar.g();
            h0f h0fVar = (h0f) hueVar.o().g();
            h0fVar.b();
            h1f.n((h1f) h0fVar.b, z);
            vteVar.b();
            hue.r((hue) vteVar.b, (h1f) h0fVar.a());
            hue hueVar2 = (hue) vteVar.a();
            nye nyeVar = (nye) this.b;
            if (j != 0) {
                cye cyeVar2 = (cye) nyeVar.g();
                cyeVar2.b();
                nye.r((nye) cyeVar2.b, j);
                nyeVar = (nye) cyeVar2.a();
            }
            G(hueVar2, nyeVar);
        } catch (Throwable th) {
            bud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void D(xwe xweVar) {
        try {
            n1f t = v1f.t();
            t.c((nye) this.b);
            t.b();
            v1f.p((v1f) t.b, xweVar);
            ((r41) this.c).q((v1f) t.a());
        } catch (Throwable th) {
            bud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void E(b3f b3fVar) {
        try {
            r41 r41Var = (r41) this.c;
            n1f t = v1f.t();
            t.c((nye) this.b);
            t.b();
            v1f.r((v1f) t.b, b3fVar);
            r41Var.q((v1f) t.a());
        } catch (Throwable th) {
            bud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void F(q3f q3fVar) {
        if (q3fVar == null) {
            return;
        }
        try {
            n1f t = v1f.t();
            t.c((nye) this.b);
            t.b();
            v1f.s((v1f) t.b, q3fVar);
            ((r41) this.c).q((v1f) t.a());
        } catch (Throwable th) {
            bud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void G(hue hueVar, nye nyeVar) {
        if (hueVar == null) {
            return;
        }
        try {
            n1f t = v1f.t();
            t.c(nyeVar);
            t.b();
            v1f.n((v1f) t.b, hueVar);
            ((r41) this.c).q((v1f) t.a());
        } catch (Throwable th) {
            bud.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void H(hve hveVar, nye nyeVar) {
        try {
            n1f t = v1f.t();
            t.c(nyeVar);
            t.b();
            v1f.o((v1f) t.b, hveVar);
            ((r41) this.c).q((v1f) t.a());
        } catch (Throwable th) {
            bud.i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // wa4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J(float f, int i) {
        boolean z;
        ibd ibdVar = (ibd) this.c;
        boolean z2 = true;
        if ((ibdVar.c() == 0.0f && ibdVar.s == 2) || ibdVar.s == 3) {
            ibdVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = ibdVar.x;
            int i3 = ibdVar.w;
            if (i2 != i3) {
                ibdVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                ibdVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        ibdVar.a();
    }

    @Override // iq3
    public final void a(String str, String str2) {
        svc svcVar = (svc) this.c;
        jq3 jq3Var = (jq3) this.b;
        if (!svcVar.K) {
            if (jq3Var == svcVar.f) {
                svcVar.a(str, str2);
                return;
            }
            return;
        }
        if (jq3Var == svcVar.V) {
            svcVar.V = null;
            if (!str.isEmpty()) {
                svcVar.v(jq3Var, str);
            }
            svcVar.h();
            if4.b("VoiceLive: field: final words in (" + svcVar.M.size() + " words)");
            svcVar.p();
            return;
        }
        if (jq3Var != svcVar.f) {
            return;
        }
        if4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
        if (!str.isEmpty()) {
            svcVar.v(jq3Var, str);
        }
        svcVar.f = null;
        if (kbf.a == svcVar) {
            kbf.a = null;
        }
        svcVar.d = null;
        svcVar.e = null;
        svcVar.h();
        svcVar.p();
    }

    @Override // lmd
    public final void a0(String str, long j, int i, wld wldVar, long j2, long j3) {
        ((emd) this.c).g = null;
        lmd lmdVar = (lmd) this.b;
        if (lmdVar != null) {
            lmdVar.a0(str, j, i, wldVar, j2, j3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rg9
    public final void accept(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.a) {
            case 9:
                cgd cgdVar = new cgd((wd4) this.b, (TaskCompletionSource) obj2, objArr == true ? 1 : 0);
                tfd tfdVar = (tfd) ((qgd) obj).k();
                xo xoVar = (xo) this.c;
                Parcel c = tfdVar.c();
                hfd.c(c, cgdVar);
                hfd.b(c, xoVar);
                tfdVar.d(c, 1);
                return;
            case 12:
                j(obj, obj2);
                return;
            default:
                fsd fsdVar = (fsd) this.b;
                String str = (String) this.c;
                ouf oufVar = (ouf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                r4f.j("Not connected to device", fsdVar.G == 2);
                ckd ckdVar = (ckd) oufVar.k();
                Parcel R = ckdVar.R();
                R.writeString(str);
                ckdVar.W(R, 5);
                synchronized (fsdVar.t) {
                    if (fsdVar.q != null) {
                        taskCompletionSource.setException(kzd.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        fsdVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override // o5a
    public final void b(r48 r48Var) {
        cec cecVar = (cec) this.c;
        SparseArray sparseArray = cecVar.h;
        ef1 ef1Var = (ef1) this.b;
        if (r48Var.A() != 0 || (r48Var.A() & 128) == 0) {
            return;
        }
        r48Var.O(6);
        int a = r48Var.a() / 4;
        for (int i = 0; i < a; i++) {
            r48Var.k(0, 4, ef1Var.b);
            ef1Var.l(0);
            int f = ef1Var.f(16);
            ef1Var.n(3);
            if (f == 0) {
                ef1Var.n(13);
            } else {
                int f2 = ef1Var.f(13);
                if (sparseArray.get(f2) == null) {
                    sparseArray.put(f2, new p5a(new v9c(cecVar, f2)));
                    cecVar.n++;
                }
            }
        }
        if (cecVar.a != 2) {
            sparseArray.remove(0);
        }
    }

    @Override // iq3
    public final void d(String[] strArr, float[] fArr, int i) {
        jq3 jq3Var = (jq3) this.b;
        svc svcVar = (svc) this.c;
        if (jq3Var == svcVar.f) {
            String[] j = ip3.j(strArr, fArr, i);
            svcVar.J = j;
            vvc vvcVar = svcVar.h;
            if (vvcVar != null) {
                vvcVar.setDetected(j);
            }
            kvc kvcVar = svcVar.L;
            if (kvcVar != null) {
                kvcVar.setDetected(svcVar.J);
            }
        }
    }

    @Override // iq3
    public final void e(float f) {
        jq3 jq3Var = (jq3) this.b;
        svc svcVar = (svc) this.c;
        if (jq3Var == svcVar.f) {
            svcVar.e(f);
        }
    }

    @Override // iq3
    public final void f(String str) {
        ((svc) this.c).o((jq3) this.b, str, -1);
    }

    @Override // iq3
    public final void g(int i, String str) {
        ((svc) this.c).o((jq3) this.b, str, i);
    }

    @Override // cid
    public final void h(Bitmap bitmap) {
        cxa cxaVar = (cxa) this.b;
        cxaVar.b = bitmap;
        fif fifVar = (fif) this.c;
        fifVar.l = cxaVar;
        fifVar.b();
    }

    @Override // iq3
    public final void i(String str) {
        jq3 jq3Var = (jq3) this.b;
        svc svcVar = (svc) this.c;
        if (jq3Var == svcVar.f) {
            svcVar.i(str);
        }
    }

    public final void k(ef9 ef9Var, n79 n79Var) {
        ht htVar = (ht) this.b;
        kpc kpcVar = (kpc) htVar.get(ef9Var);
        if (kpcVar == null) {
            kpcVar = kpc.a();
            htVar.put(ef9Var, kpcVar);
        }
        kpcVar.c = n79Var;
        kpcVar.a |= 8;
    }

    public final void l(tb3 tb3Var) {
        synchronized (tb3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new snc(this, tb3Var, (byte) 1));
        }
    }

    public final boolean m() {
        wyc wycVar = (wyc) this.c;
        return wycVar.R0 > 0.0f || wycVar.u0();
    }

    public final n79 n(ef9 ef9Var, int i) {
        kpc kpcVar;
        n79 n79Var;
        ht htVar = (ht) this.b;
        int d = htVar.d(ef9Var);
        if (d >= 0 && (kpcVar = (kpc) htVar.i(d)) != null) {
            int i2 = kpcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                kpcVar.a = i3;
                if (i == 4) {
                    n79Var = kpcVar.b;
                } else if (i == 8) {
                    n79Var = kpcVar.c;
                } else {
                    eg6.i("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    htVar.g(d);
                    kpcVar.a = 0;
                    kpcVar.b = null;
                    kpcVar.c = null;
                    kpc.d.r0(kpcVar);
                }
                return n79Var;
            }
        }
        return null;
    }

    @Override // jmb
    public final /* synthetic */ zlb o(int i, int i2, byte[] bArr) {
        return to9.c(this, bArr, i2);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        re1 re1Var;
        upd updVar = (upd) this.b;
        re1 re1Var2 = (re1) this.c;
        z07 z07Var = updVar.b;
        zi6 zi6Var = upd.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            zi6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(zi6Var.a, zi6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(re1Var2.y)));
                boolean z3 = !z && re1Var2.y;
                if (z07Var != null || (re1Var = updVar.c) == null) {
                }
                boolean z4 = re1Var.w;
                boolean z5 = re1Var.s;
                a17 a17Var = new a17();
                if (Build.VERSION.SDK_INT >= 30) {
                    a17Var.b = z3;
                    a17Var.d = z4;
                    a17Var.c = z5;
                }
                z07.i(new b17(a17Var));
                Log.i(zi6Var.a, zi6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(updVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    drd drdVar = updVar.e;
                    r4f.h(drdVar);
                    bpd bpdVar = new bpd(drdVar);
                    z07.b();
                    z07.c().f = bpdVar;
                    lif.a(nef.c0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(zi6Var.a, zi6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(re1Var2.y)));
        if (z) {
        }
        if (z07Var != null) {
        }
    }

    public final void p(ef9 ef9Var) {
        kpc kpcVar = (kpc) ((ht) this.b).get(ef9Var);
        if (kpcVar == null) {
            return;
        }
        kpcVar.a &= -2;
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        ibd ibdVar = (ibd) this.c;
        ibdVar.c.a(f);
        ibdVar.d.a(f);
        ibdVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final void r(ef9 ef9Var) {
        ht htVar = (ht) this.b;
        qm6 qm6Var = (qm6) this.c;
        int m = qm6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            }
            if (ef9Var == qm6Var.n(m)) {
                Object[] objArr = qm6Var.c;
                Object obj = objArr[m];
                Object obj2 = wnd.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    qm6Var.a = true;
                }
            } else {
                m--;
            }
        }
        kpc kpcVar = (kpc) htVar.get(ef9Var);
        if (kpcVar != null) {
            htVar.remove(ef9Var);
            kpcVar.a = 0;
            kpcVar.b = null;
            kpcVar.c = null;
            kpc.d.r0(kpcVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(x7d.b(r11, r6)) == false) goto L58;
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
    @Override // jmb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(byte[] bArr, int i, int i2, imb imbVar, ov2 ov2Var) {
        z7d z7dVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        bec becVar = this;
        r48 r48Var = (r48) becVar.b;
        r48Var.L(i + i2, bArr);
        r48Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            g8d.d(r48Var);
            while (!TextUtils.isEmpty(r48Var.n(StandardCharsets.UTF_8))) {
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
                        i5 = r48Var.b;
                        String n = r48Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        r48Var.N(i5);
                        if (c2 == 0) {
                            v0f.b(new ou9(arrayList2), imbVar, ov2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(r48Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    eg6.i("A style block was found after the first cue.");
                                    return;
                                }
                                r48Var.n(StandardCharsets.UTF_8);
                                x7d x7dVar = (x7d) becVar.c;
                                r48 r48Var2 = x7dVar.a;
                                StringBuilder sb2 = x7dVar.b;
                                sb2.setLength(0);
                                int i6 = r48Var.b;
                                while (!TextUtils.isEmpty(r48Var.n(StandardCharsets.UTF_8))) {
                                }
                                r48Var2.L(r48Var.b, r48Var.a);
                                r48Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    x7d.c(r48Var2);
                                    if (r48Var2.a() >= 5 && "::cue".equals(r48Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = r48Var2.b;
                                        String b = x7d.b(r48Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                r48Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = r48Var2.b;
                                                int i9 = r48Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) r48Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = r48Var2.y((i8 - 1) - r48Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(x7d.b(r48Var2, sb2))) {
                                                y7d y7dVar = new y7d();
                                                y7dVar.a = "";
                                                y7dVar.b = "";
                                                y7dVar.c = Collections.EMPTY_SET;
                                                y7dVar.d = "";
                                                y7dVar.e = str2;
                                                y7dVar.g = z;
                                                y7dVar.i = z;
                                                y7dVar.j = i4;
                                                y7dVar.k = i4;
                                                y7dVar.l = i4;
                                                y7dVar.m = i4;
                                                y7dVar.n = i4;
                                                y7dVar.p = i4;
                                                y7dVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = x7d.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            y7dVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = dkc.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        y7dVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        y7dVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        y7dVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        u4f.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        y7dVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = r48Var2.b;
                                                    str5 = x7d.b(r48Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        r48Var2.N(i11);
                                                        x7d.c(r48Var2);
                                                        String a = x7d.a(r48Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(x7d.b(r48Var2, sb2))) {
                                                            x7d.c(r48Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = r48Var2.b;
                                                                    String b2 = x7d.b(r48Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        r48Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = r48Var2.b;
                                                                String b3 = x7d.b(r48Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        r48Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    y7dVar.f = xn2.a(sb, true);
                                                                    y7dVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        y7dVar.h = xn2.a(sb, true);
                                                                        y7dVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                y7dVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                y7dVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            y7dVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                y7dVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            y7dVar.e = a0e.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    y7dVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = x7d.d.matcher(a0e.c(sb));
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
                                                                                            y7dVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            y7dVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            y7dVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            fpb.b();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    y7dVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    vnd.f("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            y7dVar.l = 1;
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
                                                    arrayList3.add(y7dVar);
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
                                Pattern pattern = e8d.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = r48Var.n(charset);
                                if (n2 == null) {
                                    z7dVar = null;
                                } else {
                                    Pattern pattern2 = e8d.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        z7dVar = e8d.d(null, matcher3, r48Var, arrayList);
                                    } else {
                                        z7dVar = null;
                                        String n3 = r48Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                z7dVar = e8d.d(n2.trim(), matcher4, r48Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (z7dVar != null) {
                                    arrayList2.add(z7dVar);
                                }
                            }
                            becVar = this;
                        }
                    }
                }
            }
        } catch (u48 e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // lmd
    public final void s0(String str, long j, long j2, long j3) {
        lmd lmdVar = (lmd) this.b;
        if (lmdVar != null) {
            lmdVar.s0(str, j, j2, j3);
        }
    }

    public final void t(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new cdb((Object) this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ww9 ww9Var = (ww9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : ww9Var.d(bundle).onSuccessTask(uq3.d, jjd.a);
    }

    @Override // jmb
    public final int u() {
        return 1;
    }

    public final void v(foc focVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new bnc(this, focVar, (byte) 5));
        }
    }

    public final int w(Context context, c45 c45Var) {
        r4f.h(context);
        r4f.h(c45Var);
        int i = 0;
        if (!c45Var.v()) {
            return 0;
        }
        int i2 = c45Var.i();
        int x = x(i2);
        if (x != -1) {
            return x;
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
                i = ((i45) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int x(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void y(Status status, boolean z) {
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new to(status));
            }
        }
    }

    public final void z(hue hueVar) {
        try {
            G(hueVar, (nye) this.b);
        } catch (Throwable th) {
            bud.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // jmb
    public final void reset() {
    }

    public /* synthetic */ bec(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ bec(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // o5a
    public final void c(o0c o0cVar, ka4 ka4Var, eec eecVar) {
    }

    public bec(Context context) {
        this.a = (byte) 23;
        this.c = new AtomicLong(-1L);
        this.b = new wd4(context, wd4.o, new bsb("mlkit:vision"), f45.c);
    }

    public bec(Context context, nye nyeVar) {
        this.a = (byte) 15;
        r41 r41Var = new r41((byte) 12);
        try {
            adc.b(context);
            r41Var.c = adc.a().c(u61.e).a("PLAY_BILLING_LIBRARY", new v54("proto"), new djd());
        } catch (Throwable unused) {
            r41Var.b = true;
        }
        this.c = r41Var;
        this.b = nyeVar;
    }

    public bec(IBinder iBinder) {
        this.a = (byte) 22;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new l0e(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public bec(g0e g0eVar) {
        this.a = (byte) 20;
        this.c = new r5f();
        this.b = g0eVar;
        lff.L3();
    }

    public bec(i45 i45Var) {
        this.a = (byte) 8;
        this.b = new SparseIntArray();
        r4f.h(i45Var);
        this.c = i45Var;
    }

    public /* synthetic */ bec(byte b, boolean z) {
        this.a = b;
    }

    public bec(Handler handler, tnc tncVar) {
        this.a = (byte) 1;
        if (tncVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = tncVar;
    }

    public bec(svc svcVar) {
        this.a = (byte) 3;
        this.c = svcVar;
    }

    public bec(cec cecVar) {
        this.a = (byte) 0;
        this.c = cecVar;
        this.b = new ef1(4, new byte[4]);
    }
}
