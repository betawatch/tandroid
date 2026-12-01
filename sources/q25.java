// default package

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class q25 {
    public static final /* synthetic */ int F = 0;
    public ky6 A;
    public int B;
    public vn3 C;
    public v07 D;
    public final fo3 E;
    public final dg3 c;
    public nz6 d;
    public ez6 e;
    public gmd f;
    public lz6 g;
    public final Context h;
    public final jv4 n;
    public final uh4 o;
    public final boolean p;
    public final boolean q;
    public px6 r;
    public final yj8 s;
    public final cg2 t;
    public rz6 u;
    public nz6 v;
    public nz6 w;
    public nz6 x;
    public dz6 y;
    public ky6 z;
    public final n25 a = new n25(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q25(Context context) {
        boolean z;
        fz6 fz6Var;
        dg3 dg3Var;
        jv4 jv4Var = new jv4();
        jv4Var.c = 0;
        jv4Var.d = 3;
        this.n = jv4Var;
        this.o = new uh4((Object) this, (byte) 6);
        this.E = new fo3((Object) this, (byte) 7);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = s37.b;
            Intent intent = new Intent(context, (Class<?>) s37.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = fmb.b;
                Intent intent2 = new Intent(context, (Class<?>) fmb.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new px6(context, new tq3(this));
                yj8 uj8Var = i < 24 ? new uj8(context, this) : new yj8(context, this);
                this.s = uj8Var;
                ql4 ql4Var = new ql4(this, (byte) 21);
                cg2 cg2Var = new cg2();
                cg2Var.d = new Handler(Looper.getMainLooper());
                cg2Var.e = ql4Var;
                this.t = cg2Var;
                a(uj8Var, true);
                fz6Var = this.r;
                if (fz6Var != null) {
                    a(fz6Var, true);
                }
                dg3Var = new dg3(context, this);
                this.c = dg3Var;
                Handler handler = (Handler) dg3Var.d;
                if (dg3Var.a) {
                    dg3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) dg3Var.b).registerReceiver((zj) dg3Var.g, intentFilter, null, handler);
                    handler.post((g87) dg3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = fmb.b;
        Intent intent22 = new Intent(context, (Class<?>) fmb.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new px6(context, new tq3(this));
        if (i < 24) {
        }
        this.s = uj8Var;
        ql4 ql4Var2 = new ql4(this, (byte) 21);
        cg2 cg2Var2 = new cg2();
        cg2Var2.d = new Handler(Looper.getMainLooper());
        cg2Var2.e = ql4Var2;
        this.t = cg2Var2;
        a(uj8Var, true);
        fz6Var = this.r;
        if (fz6Var != null) {
        }
        dg3Var = new dg3(context, this);
        this.c = dg3Var;
        Handler handler2 = (Handler) dg3Var.d;
        if (dg3Var.a) {
        }
    }

    public final void a(fz6 fz6Var, boolean z) {
        if (d(fz6Var) == null) {
            mz6 mz6Var = new mz6(fz6Var, z);
            this.l.add(mz6Var);
            this.a.b(513, mz6Var);
            m(mz6Var, (fq4) fz6Var.n);
            pz6.b();
            fz6Var.f = this.o;
            fz6Var.h(this.z);
        }
    }

    public final String b(mz6 mz6Var, String str) {
        String flattenToShortString = ((ComponentName) mz6Var.d.b).flattenToShortString();
        boolean z = mz6Var.c;
        String q = z ? str : of4.q(flattenToShortString, ":", str);
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                }
                if (((nz6) arrayList.get(i)).c.equals(q)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", m00.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = q + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            i3 = -1;
                            break;
                        }
                        if (((nz6) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new a28(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new a28(flattenToShortString, str), q);
        return q;
    }

    public final nz6 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            nz6 nz6Var = (nz6) obj;
            if (nz6Var != this.v && nz6Var.c() == this.s && nz6Var.m("android.media.intent.category.LIVE_AUDIO") && !nz6Var.m("android.media.intent.category.LIVE_VIDEO") && nz6Var.f()) {
                return nz6Var;
            }
        }
        return this.v;
    }

    public final mz6 d(fz6 fz6Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mz6 mz6Var = (mz6) obj;
            if (mz6Var.a == fz6Var) {
                return mz6Var;
            }
        }
        return null;
    }

    public final nz6 e() {
        nz6 nz6Var = this.d;
        if (nz6Var != null) {
            return nz6Var;
        }
        qmb.g("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        rz6 rz6Var = this.u;
        return rz6Var == null || rz6Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<nz6> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((nz6) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    ez6 ez6Var = (ez6) entry.getValue();
                    ez6Var.h(0);
                    ez6Var.d();
                    it2.remove();
                }
            }
            for (nz6 nz6Var : unmodifiableList) {
                if (!hashMap.containsKey(nz6Var.c)) {
                    ez6 e = nz6Var.c().e(nz6Var.b, this.d.b);
                    e.e();
                    hashMap.put(nz6Var.c, e);
                }
            }
        }
    }

    public final void h(q25 q25Var, nz6 nz6Var, ez6 ez6Var, int i, nz6 nz6Var2, ArrayList arrayList) {
        gmd gmdVar;
        lz6 lz6Var = this.g;
        if (lz6Var != null) {
            lz6Var.f();
            this.g = null;
        }
        lz6 lz6Var2 = new lz6(q25Var, nz6Var, ez6Var, i, nz6Var2, arrayList);
        this.g = lz6Var2;
        if (lz6Var2.b != 3 || (gmdVar = this.f) == null) {
            lz6Var2.m();
            return;
        }
        nz6 nz6Var3 = this.d;
        nz6 nz6Var4 = (nz6) lz6Var2.h;
        byte b = 2;
        gmd.c.b("Prepare transfer from Route(%s) to Route(%s)", nz6Var3, nz6Var4);
        ha1 ha1Var = new ha1();
        ha1Var.c = new ni9();
        ja1 ja1Var = new ja1(ha1Var);
        ia1 ia1Var = ja1Var.b;
        ha1Var.b = ja1Var;
        ha1Var.a = hld.class;
        try {
            ha1Var.a = Boolean.valueOf(gmdVar.b.post(new rd1(gmdVar, nz6Var3, nz6Var4, ha1Var, (byte) 2)));
        } catch (Exception e) {
            ia1Var.l(e);
        }
        lz6 lz6Var3 = this.g;
        q25 q25Var2 = (q25) ((WeakReference) lz6Var3.s).get();
        if (q25Var2 == null || q25Var2.g != lz6Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            lz6Var3.f();
        } else {
            if (((ja1) lz6Var3.w) != null) {
                qmb.g("future is already set");
                return;
            }
            lz6Var3.w = ja1Var;
            kz6 kz6Var = new kz6(lz6Var3, (byte) 0);
            n25 n25Var = q25Var2.a;
            Objects.requireNonNull(n25Var);
            ia1Var.b(kz6Var, new sf2(n25Var, b));
        }
    }

    public final void i(nz6 nz6Var, int i) {
        if (!this.j.contains(nz6Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + nz6Var);
        } else {
            if (!nz6Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + nz6Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                fz6 c = nz6Var.c();
                px6 px6Var = this.r;
                if (c == px6Var && this.d != nz6Var) {
                    px6Var.s(nz6Var.b);
                    return;
                }
            }
            j(nz6Var, i);
        }
    }

    public final void j(nz6 nz6Var, int i) {
        fq4 fq4Var;
        if (this.d == nz6Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            dz6 dz6Var = this.y;
            if (dz6Var != null) {
                dz6Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (fq4Var = nz6Var.a.e) != null && fq4Var.c) {
            dz6 c = nz6Var.c().c(nz6Var.b);
            if (c != null) {
                Executor g = qr.g(this.h);
                fo3 fo3Var = this.E;
                synchronized (c.a) {
                    if (g == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (fo3Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = g;
                    c.c = fo3Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        iy6 iy6Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new bz6(c, fo3Var, iy6Var, arrayList2, (byte) 0));
                    }
                }
                this.x = nz6Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + nz6Var);
        }
        ez6 d = nz6Var.c().d(nz6Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, nz6Var, d, i, null, null);
            return;
        }
        this.d = nz6Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(nr7.k4, new a28(null, nz6Var));
        obtainMessage.arg1 = i;
        obtainMessage.sendToTarget();
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0102, code lost:
    
        if (r24.A.b() == r2) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k() {
        ky6 ky6Var;
        int i;
        boolean z;
        int i2;
        gz6 gz6Var = new gz6();
        cg2 cg2Var = this.t;
        long j = 0;
        cg2Var.a = 0L;
        int i3 = 0;
        cg2Var.c = false;
        cg2Var.b = SystemClock.elapsedRealtime();
        ((Handler) cg2Var.d).removeCallbacks((ql4) cg2Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (cg2Var.c) {
                    long j3 = cg2Var.a;
                    if (j3 > j2) {
                        ((Handler) cg2Var.d).postDelayed((ql4) cg2Var.e, j3);
                    }
                }
                boolean z4 = cg2Var.c;
                this.B = i4;
                hz6 b = z2 ? gz6Var.b() : hz6.c;
                hz6 b2 = gz6Var.b();
                if (f()) {
                    ky6 ky6Var2 = this.A;
                    if (ky6Var2 != null) {
                        ky6Var2.a();
                        if (ky6Var2.b.equals(b2)) {
                        }
                    }
                    if (!b2.d() || z4) {
                        ky6Var = new ky6(b2, z4);
                        this.A = ky6Var;
                    } else if (this.A != null) {
                        this.A = null;
                        ky6Var = null;
                    }
                    this.r.h(ky6Var);
                }
                ky6 ky6Var3 = this.z;
                if (ky6Var3 != null) {
                    ky6Var3.a();
                    if (ky6Var3.b.equals(b) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!b.d() || z4) {
                    this.z = new ky6(b, z4);
                } else if (this.z == null) {
                    return;
                } else {
                    this.z = null;
                }
                if (z2 && !z4 && z3) {
                    Log.i("GlobalMediaRouter", "Forcing passive route discovery on a low-RAM device, system performance may be affected.  Please consider using CALLBACK_FLAG_REQUEST_DISCOVERY instead of CALLBACK_FLAG_FORCE_DISCOVERY.");
                }
                ArrayList arrayList2 = this.l;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj = arrayList2.get(i5);
                    i5++;
                    fz6 fz6Var = ((mz6) obj).a;
                    if (fz6Var != this.r) {
                        fz6Var.h(this.z);
                    }
                }
                return;
            }
            pz6 pz6Var = (pz6) ((WeakReference) arrayList.get(size)).get();
            if (pz6Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = pz6Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    jz6 jz6Var = (jz6) arrayList3.get(i6);
                    hz6 hz6Var = jz6Var.c;
                    if (hz6Var == null) {
                        ue6.j("selector must not be null");
                        return;
                    }
                    gz6Var.a(hz6Var.c());
                    long j4 = j;
                    int i7 = (jz6Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = jz6Var.e;
                    if (i7 == 0) {
                        cg2Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = cg2Var.b;
                        if (j6 - j5 < 30000) {
                            cg2Var.a = Math.max(cg2Var.a, (j5 + 30000) - j6);
                            z = true;
                            cg2Var.c = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = jz6Var.d;
                            if ((i2 & 4) != 0 && !z3) {
                                z2 = z;
                            }
                            if ((i2 & 8) == 0) {
                                z2 = z;
                            }
                            i6++;
                            j = j4;
                            arrayList = arrayList4;
                            i3 = 0;
                        }
                    }
                    z = true;
                    if (i != 0) {
                    }
                    i2 = jz6Var.d;
                    if ((i2 & 4) != 0) {
                        z2 = z;
                    }
                    if ((i2 & 8) == 0) {
                    }
                    i6++;
                    j = j4;
                    arrayList = arrayList4;
                    i3 = 0;
                }
            }
            j = j;
            arrayList = arrayList;
            i3 = 0;
        }
    }

    public final void l() {
        nz6 nz6Var = this.d;
        if (nz6Var == null) {
            vn3 vn3Var = this.C;
            if (vn3Var != null) {
                vn3Var.o();
                return;
            }
            return;
        }
        int i = nz6Var.p;
        jv4 jv4Var = this.n;
        jv4Var.a = i;
        jv4Var.b = nz6Var.q;
        jv4Var.c = (!nz6Var.e() || pz6.g()) ? nz6Var.o : 0;
        jv4Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            jv4Var.e = px6.p(this.e);
        } else {
            jv4Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((p25) arrayList.get(0)).getClass();
            throw null;
        }
        vn3 vn3Var2 = this.C;
        if (vn3Var2 != null) {
            nz6 nz6Var2 = this.d;
            nz6 nz6Var3 = this.v;
            if (nz6Var3 == null) {
                qmb.g("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (nz6Var2 == nz6Var3 || nz6Var2 == this.w) {
                vn3Var2.o();
                return;
            }
            int i2 = jv4Var.c == 1 ? 2 : 0;
            int i3 = jv4Var.b;
            int i4 = jv4Var.a;
            String str = (String) jv4Var.e;
            v07 v07Var = (v07) vn3Var2.b;
            if (v07Var != null) {
                xz3 xz3Var = (xz3) vn3Var2.c;
                if (xz3Var != null && i2 == 0 && i3 == 0) {
                    xz3Var.c = i4;
                    ptc.a(xz3Var.b(), i4);
                } else {
                    xz3 xz3Var2 = new xz3(vn3Var2, i2, i3, i4, str);
                    vn3Var2.c = xz3Var2;
                    ((i07) v07Var.b).a.setPlaybackToRemote(xz3Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((fq4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(mz6 mz6Var, fq4 fq4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        fq4 fq4Var2 = mz6Var.e;
        ArrayList arrayList = mz6Var.b;
        if (fq4Var2 != fq4Var) {
            mz6Var.e = fq4Var;
            ArrayList arrayList2 = this.j;
            n25 n25Var = this.a;
            if (fq4Var != null) {
                List list = fq4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    iy6 iy6Var = (iy6) list.get(i2);
                    if (iy6Var != null && iy6Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    iy6 iy6Var2 = (iy6) it2.next();
                    if (iy6Var2 == null || !iy6Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + iy6Var2);
                    } else {
                        String d = iy6Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((nz6) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            nz6 nz6Var = new nz6(mz6Var, d, b(mz6Var, d), iy6Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, nz6Var);
                            arrayList2.add(nz6Var);
                            if (iy6Var2.c().isEmpty()) {
                                nz6Var.i(iy6Var2);
                                n25Var.b(nr7.f4, nz6Var);
                            } else {
                                arrayList3.add(new a28(nz6Var, iy6Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + iy6Var2);
                            } else {
                                nz6 nz6Var2 = (nz6) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!iy6Var2.c().isEmpty()) {
                                    arrayList4.add(new a28(nz6Var2, iy6Var2));
                                } else if (n(nz6Var2, iy6Var2) != 0 && nz6Var2 == this.d) {
                                    i3 = i6;
                                    z2 = true;
                                }
                                i3 = i6;
                            }
                        }
                    }
                    it2 = it;
                    z3 = z2;
                }
                boolean z4 = z3;
                int i7 = 0;
                int size5 = arrayList3.size();
                int i8 = 0;
                while (i8 < size5) {
                    Object obj = arrayList3.get(i8);
                    i8++;
                    a28 a28Var = (a28) obj;
                    nz6 nz6Var3 = (nz6) a28Var.a;
                    nz6Var3.i((iy6) a28Var.b);
                    n25Var.b(nr7.f4, nz6Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    a28 a28Var2 = (a28) obj2;
                    nz6 nz6Var4 = (nz6) a28Var2.a;
                    if (n(nz6Var4, (iy6) a28Var2.b) != 0 && nz6Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    nz6 nz6Var5 = (nz6) arrayList.get(size);
                    nz6Var5.i(null);
                    arrayList2.remove(nz6Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    n25Var.b(nr7.g4, (nz6) arrayList.remove(size2));
                }
                n25Var.b(515, mz6Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + fq4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            n25Var.b(515, mz6Var);
        }
    }

    public final int n(nz6 nz6Var, iy6 iy6Var) {
        int i = nz6Var.i(iy6Var);
        if (i != 0) {
            int i2 = i & 1;
            n25 n25Var = this.a;
            if (i2 != 0) {
                n25Var.b(nr7.h4, nz6Var);
            }
            if ((i & 2) != 0) {
                n25Var.b(nr7.i4, nz6Var);
            }
            if ((i & 4) != 0) {
                n25Var.b(nr7.j4, nz6Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        nz6 nz6Var = this.v;
        if (nz6Var != null && !nz6Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        nz6 nz6Var2 = this.v;
        yj8 yj8Var = this.s;
        ArrayList arrayList = this.j;
        if (nz6Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                nz6 nz6Var3 = (nz6) obj;
                if (nz6Var3.c() == yj8Var && nz6Var3.b.equals("DEFAULT_ROUTE") && nz6Var3.f()) {
                    this.v = nz6Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        nz6 nz6Var4 = this.w;
        if (nz6Var4 != null && !nz6Var4.f()) {
            Log.i("GlobalMediaRouter", "Clearing the bluetooth route because it is no longer selectable: " + this.w);
            this.w = null;
        }
        if (this.w == null) {
            int size2 = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size2) {
                    break;
                }
                Object obj2 = arrayList.get(i2);
                i2++;
                nz6 nz6Var5 = (nz6) obj2;
                if (nz6Var5.c() == yj8Var && nz6Var5.m("android.media.intent.category.LIVE_AUDIO") && !nz6Var5.m("android.media.intent.category.LIVE_VIDEO") && nz6Var5.f()) {
                    this.w = nz6Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        nz6 nz6Var6 = this.d;
        if (nz6Var6 == null || !nz6Var6.g) {
            Log.i("GlobalMediaRouter", "Unselecting the current route because it is no longer selectable: " + this.d);
            j(c(), 0);
            return;
        }
        if (z) {
            g();
            l();
        }
    }
}
