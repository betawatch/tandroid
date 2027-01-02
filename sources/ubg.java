// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.WorkSource;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ubg implements s84, ma9, smg, d34, OnCompleteListener, lwg {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public ubg(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            default:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                break;
        }
    }

    private final void b(Object obj, Object obj2) {
        isg isgVar = (isg) this.b;
        String str = (String) this.c;
        jui juiVar = (jui) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        c7i.j("Not connected to device", isgVar.G == 2);
        jkg jkgVar = (jkg) juiVar.k();
        Parcel R = jkgVar.R();
        R.writeString(str);
        jkgVar.W(R, 5);
        synchronized (isgVar.t) {
            if (isgVar.q != null) {
                taskCompletionSource.setException(c0h.a(new Status(2001, null, null, null)));
            } else {
                isgVar.q = taskCompletionSource;
            }
        }
    }

    public static String g(ubg ubgVar) {
        List<String> list = (List) ubgVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) ubgVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (!upperCase.matches("[A-F0-9]+")) {
                ld6.l("Invalid application ID: ".concat(str));
                return null;
            }
            sb.append("/");
            sb.append(upperCase);
        }
        if (list != null) {
            if (list.isEmpty()) {
                ld6.l("Must specify at least one namespace");
                return null;
            }
            if (str == null) {
                sb.append("/");
            }
            sb.append("/");
            boolean z = true;
            for (String str2 : list) {
                me1.b(str2);
                if (!z) {
                    sb.append(",");
                }
                if (!me1.a.matcher(str2).matches()) {
                    StringBuilder sb2 = new StringBuilder(str2.length());
                    for (int i = 0; i < str2.length(); i++) {
                        char charAt = str2.charAt(i);
                        if ((charAt < 'A' || charAt > 'Z') && ((charAt < 'a' || charAt > 'z') && !((charAt >= '0' && charAt <= '9') || charAt == '_' || charAt == '-' || charAt == '.' || charAt == ':'))) {
                            sb2.append(String.format("%%%04x", Integer.valueOf(charAt)));
                        } else {
                            sb2.append(charAt);
                        }
                    }
                    str2 = sb2.toString();
                }
                sb.append(str2);
                z = false;
            }
        }
        if (str == null && list == null) {
            sb.append("/");
        }
        if (list == null) {
            sb.append("/");
        }
        sb.append("//ALLOW_IPV6");
        return sb.toString();
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        vbg vbgVar = (vbg) this.c;
        vbgVar.c.a(f);
        vbgVar.d.a(f);
        vbgVar.b.a(f);
        ((Runnable) this.b).run();
    }

    @Override // d34
    public final /* bridge */ /* synthetic */ d34 a(Class cls, vt7 vt7Var) {
        ((HashMap) this.b).put(cls, vt7Var);
        ((HashMap) this.c).remove(cls);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    @Override // ma9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj, Object obj2) {
        boolean z;
        cka ckaVar;
        mzg mzgVar;
        cka ckaVar2;
        a94 a94Var;
        int i;
        switch (this.a) {
            case 3:
                pgg pggVar = new pgg((mb4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                ggg gggVar = (ggg) ((dhg) obj).k();
                tp tpVar = (tp) this.c;
                Parcel c = gggVar.c();
                ufg.c(c, pggVar);
                ufg.b(c, tpVar);
                gggVar.d(c, 1);
                return;
            case 7:
                xy xyVar = (xy) this.b;
                LocationRequest locationRequest = (LocationRequest) this.c;
                x0h x0hVar = (x0h) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                x0hVar.getClass();
                i96 j = xyVar.j();
                g96 g96Var = j.b;
                g96Var.getClass();
                zzh zzhVar = x0hVar.B;
                a94[] a94VarArr = zzhVar == null ? null : zzhVar.b;
                if (a94VarArr != null) {
                    int length = a94VarArr.length;
                    ?? r11 = 0;
                    while (true) {
                        if (r11 < length) {
                            a94Var = a94VarArr[r11];
                            if (!"location_updates_with_callback".equals(a94Var.a)) {
                                r11++;
                            }
                        } else {
                            a94Var = null;
                        }
                    }
                    if (a94Var != null && a94Var.b() >= 1) {
                        z = true;
                        ckaVar = x0hVar.G;
                        synchronized (ckaVar) {
                            try {
                                try {
                                    mzg mzgVar2 = (mzg) x0hVar.G.get(g96Var);
                                    if (mzgVar2 == null || z) {
                                        mzgVar = new mzg(xyVar);
                                        x0hVar.G.put(g96Var, mzgVar);
                                    } else {
                                        mzgVar2.U(j);
                                        mzgVar = mzgVar2;
                                        mzgVar2 = null;
                                    }
                                    int identityHashCode = System.identityHashCode(g96Var.a);
                                    String str = g96Var.b;
                                    StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                                    sb.append(str);
                                    sb.append("@");
                                    sb.append(identityHashCode);
                                    String sb2 = sb.toString();
                                    if (z) {
                                        agi agiVar = (agi) x0hVar.k();
                                        if (mzgVar2 == null) {
                                            mzgVar2 = null;
                                        }
                                        ixg ixgVar = new ixg(null, taskCompletionSource);
                                        Parcel R = agiVar.R();
                                        int i2 = ztg.a;
                                        R.writeInt(1);
                                        int r = c9i.r(R, 20293);
                                        c9i.q(R, 1, 4);
                                        R.writeInt(2);
                                        c9i.f(R, 2, mzgVar2);
                                        c9i.f(R, 3, mzgVar);
                                        c9i.l(R, 6, sb2);
                                        c9i.s(R, r);
                                        R.writeInt(1);
                                        locationRequest.writeToParcel(R, 0);
                                        ztg.c(R, ixgVar);
                                        agiVar.V(R, 88);
                                        ckaVar2 = ckaVar;
                                    } else {
                                        agi agiVar2 = (agi) x0hVar.k();
                                        int i3 = locationRequest.a;
                                        ckaVar2 = ckaVar;
                                        long j2 = locationRequest.b;
                                        long j3 = locationRequest.c;
                                        long j4 = locationRequest.d;
                                        long j5 = locationRequest.e;
                                        int i4 = locationRequest.f;
                                        float f = locationRequest.h;
                                        boolean z2 = locationRequest.n;
                                        long j6 = locationRequest.r;
                                        int i5 = locationRequest.s;
                                        int i6 = locationRequest.w;
                                        String str2 = locationRequest.x;
                                        boolean z3 = locationRequest.y;
                                        WorkSource workSource = locationRequest.H;
                                        h0h h0hVar = locationRequest.I;
                                        String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                        if (j3 == -1) {
                                            j3 = j2;
                                        } else if (i3 != 105) {
                                            j3 = Math.min(j3, j2);
                                        }
                                        p1h p1hVar = new p1h(new LocationRequest(i3, j2, j3, Math.max(j4, j2), Long.MAX_VALUE, j5, i4, f, z2, j6 == -1 ? j2 : j6, i5, i6, str3, z3, new WorkSource(workSource), h0hVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                        dyg dygVar = new dyg(taskCompletionSource, mzgVar);
                                        int i7 = mzg.c;
                                        IInterface queryLocalInterface = mzgVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                        IInterface lkiVar = queryLocalInterface instanceof zni ? (zni) queryLocalInterface : new lki(mzgVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                        IInterface queryLocalInterface2 = dygVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                        IInterface yuhVar = queryLocalInterface2 instanceof i5i ? (i5i) queryLocalInterface2 : new yuh(dygVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                        Parcel R2 = agiVar2.R();
                                        int i8 = ztg.a;
                                        R2.writeInt(1);
                                        int r2 = c9i.r(R2, 20293);
                                        c9i.q(R2, 1, 4);
                                        R2.writeInt(1);
                                        c9i.k(R2, 2, p1hVar, 0);
                                        c9i.f(R2, 5, lkiVar.asBinder());
                                        c9i.f(R2, 6, yuhVar.asBinder());
                                        c9i.l(R2, 8, sb2);
                                        c9i.s(R2, r2);
                                        agiVar2.V(R2, 59);
                                    }
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    r11 = ckaVar;
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    }
                }
                z = false;
                ckaVar = x0hVar.G;
                synchronized (ckaVar) {
                }
                break;
            case 9:
                b(obj, obj2);
                return;
            default:
                mb4 mb4Var = (mb4) this.b;
                g0h g0hVar = (g0h) obj;
                ach achVar = new ach(mb4Var, (TaskCompletionSource) obj2);
                Context context = mb4Var.a;
                try {
                    i = hcg.a(context).e(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                r99 r99Var = (r99) this.c;
                r99Var.f = i;
                i6h i6hVar = (i6h) g0hVar.k();
                wp wpVar = new wp(new np2(-1, -1, 0, true), true);
                wpVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i9 = ttg.a;
                obtain.writeStrongBinder(achVar);
                obtain.writeInt(1);
                r99Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                wpVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    i6hVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    public final int c(Context context, a35 a35Var) {
        c7i.h(context);
        c7i.h(a35Var);
        int i = 0;
        if (!a35Var.v()) {
            return 0;
        }
        int i2 = a35Var.i();
        int d = d(i2);
        if (d != -1) {
            return d;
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
                i = ((f35) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int d(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void e(Status status, boolean z) {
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new pp(status));
            }
        }
    }

    @Override // smg
    public final void f(String str, long j, int i, rhf rhfVar, long j2, long j3) {
        ((lmg) this.c).g = null;
        smg smgVar = (smg) this.b;
        if (smgVar != null) {
            smgVar.f(str, j, i, rhfVar, j2, j3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // s84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f0(float f, int i) {
        boolean z;
        vbg vbgVar = (vbg) this.c;
        boolean z2 = true;
        if ((vbgVar.c() == 0.0f && vbgVar.s == 2) || vbgVar.s == 3) {
            vbgVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = vbgVar.x;
            int i3 = vbgVar.w;
            if (i2 != i3) {
                vbgVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                vbgVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        vbgVar.a();
    }

    public final void h(huh huhVar) {
        try {
            p(huhVar, (nyh) this.b);
        } catch (Throwable th) {
            fug.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void i(huh huhVar, int i, long j) {
        try {
            cyh cyhVar = (cyh) ((nyh) this.b).g();
            cyhVar.b();
            nyh.p((nyh) cyhVar.b, i);
            nyh nyhVar = (nyh) cyhVar.a();
            this.b = nyhVar;
            if (j != 0) {
                cyh cyhVar2 = (cyh) nyhVar.g();
                cyhVar2.b();
                nyh.r((nyh) cyhVar2.b, j);
                nyhVar = (nyh) cyhVar2.a();
            }
            p(huhVar, nyhVar);
        } catch (Throwable th) {
            fug.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void j(huh huhVar, long j, boolean z) {
        try {
            vth vthVar = (vth) huhVar.g();
            h0i h0iVar = (h0i) huhVar.o().g();
            h0iVar.b();
            h1i.n((h1i) h0iVar.b, z);
            vthVar.b();
            huh.r((huh) vthVar.b, (h1i) h0iVar.a());
            huh huhVar2 = (huh) vthVar.a();
            nyh nyhVar = (nyh) this.b;
            if (j != 0) {
                cyh cyhVar = (cyh) nyhVar.g();
                cyhVar.b();
                nyh.r((nyh) cyhVar.b, j);
                nyhVar = (nyh) cyhVar.a();
            }
            p(huhVar2, nyhVar);
        } catch (Throwable th) {
            fug.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void k(huh huhVar, int i, long j, boolean z) {
        try {
            cyh cyhVar = (cyh) ((nyh) this.b).g();
            cyhVar.b();
            nyh.p((nyh) cyhVar.b, i);
            this.b = (nyh) cyhVar.a();
            vth vthVar = (vth) huhVar.g();
            h0i h0iVar = (h0i) huhVar.o().g();
            h0iVar.b();
            h1i.n((h1i) h0iVar.b, z);
            vthVar.b();
            huh.r((huh) vthVar.b, (h1i) h0iVar.a());
            huh huhVar2 = (huh) vthVar.a();
            nyh nyhVar = (nyh) this.b;
            if (j != 0) {
                cyh cyhVar2 = (cyh) nyhVar.g();
                cyhVar2.b();
                nyh.r((nyh) cyhVar2.b, j);
                nyhVar = (nyh) cyhVar2.a();
            }
            p(huhVar2, nyhVar);
        } catch (Throwable th) {
            fug.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void l(xwh xwhVar) {
        try {
            n1i t = w1i.t();
            t.c((nyh) this.b);
            t.b();
            w1i.p((w1i) t.b, xwhVar);
            ((n41) this.c).C((w1i) t.a());
        } catch (Throwable th) {
            fug.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // smg
    public final void m(String str, long j, long j2, long j3) {
        smg smgVar = (smg) this.b;
        if (smgVar != null) {
            smgVar.m(str, j, j2, j3);
        }
    }

    public final void n(c3i c3iVar) {
        try {
            n41 n41Var = (n41) this.c;
            n1i t = w1i.t();
            t.c((nyh) this.b);
            t.b();
            w1i.r((w1i) t.b, c3iVar);
            n41Var.C((w1i) t.a());
        } catch (Throwable th) {
            fug.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void o(q3i q3iVar) {
        if (q3iVar == null) {
            return;
        }
        try {
            n1i t = w1i.t();
            t.c((nyh) this.b);
            t.b();
            w1i.s((w1i) t.b, q3iVar);
            ((n41) this.c).C((w1i) t.a());
        } catch (Throwable th) {
            fug.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        he1 he1Var;
        ypg ypgVar = (ypg) this.b;
        he1 he1Var2 = (he1) this.c;
        sx6 sx6Var = ypgVar.b;
        dg6 dg6Var = ypg.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            dg6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(dg6Var.a, dg6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(he1Var2.y)));
                boolean z3 = !z && he1Var2.y;
                if (sx6Var != null || (he1Var = ypgVar.c) == null) {
                }
                boolean z4 = he1Var.w;
                boolean z5 = he1Var.s;
                tx6 tx6Var = new tx6();
                if (Build.VERSION.SDK_INT >= 30) {
                    tx6Var.b = z3;
                    tx6Var.d = z4;
                    tx6Var.c = z5;
                }
                sx6.i(new ux6(tx6Var));
                Log.i(dg6Var.a, dg6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(ypgVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    grg grgVar = ypgVar.e;
                    c7i.h(grgVar);
                    hpg hpgVar = new hpg(grgVar);
                    sx6.b();
                    sx6.c().f = hpgVar;
                    kii.a(mei.f0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(dg6Var.a, dg6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(he1Var2.y)));
        if (z) {
        }
        if (sx6Var != null) {
        }
    }

    public final void p(huh huhVar, nyh nyhVar) {
        if (huhVar == null) {
            return;
        }
        try {
            n1i t = w1i.t();
            t.c(nyhVar);
            t.b();
            w1i.n((w1i) t.b, huhVar);
            ((n41) this.c).C((w1i) t.a());
        } catch (Throwable th) {
            fug.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void q(hvh hvhVar, nyh nyhVar) {
        try {
            n1i t = w1i.t();
            t.c(nyhVar);
            t.b();
            w1i.o((w1i) t.b, hvhVar);
            ((n41) this.c).C((w1i) t.a());
        } catch (Throwable th) {
            fug.i("BillingLogger", "Unable to log.", th);
        }
    }

    public /* synthetic */ ubg(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ ubg(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ ubg(String str, List list) {
        this.a = (byte) 17;
        this.b = str;
        this.c = list;
    }

    public /* synthetic */ ubg(byte b, boolean z) {
        this.a = b;
    }

    public ubg(l6g l6gVar) {
        this.a = (byte) 15;
        this.b = l6gVar == null ? null : l6gVar.b;
    }

    public ubg(Context context, nyh nyhVar) {
        this.a = (byte) 10;
        n41 n41Var = new n41((byte) 17);
        try {
            pcf.b(context);
            n41Var.c = pcf.a().c(s61.e).a("PLAY_BILLING_LIBRARY", new g34("proto"), new ltf());
        } catch (Throwable unused) {
            n41Var.b = true;
        }
        this.c = n41Var;
        this.b = nyhVar;
    }

    public ubg(f35 f35Var) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        c7i.h(f35Var);
        this.c = f35Var;
    }
}
