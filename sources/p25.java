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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class p25 {
    public static final /* synthetic */ int F = 0;
    public jy6 A;
    public int B;
    public un3 C;
    public u07 D;
    public final eo3 E;
    public final dg3 c;
    public mz6 d;
    public dz6 e;
    public hmd f;
    public kz6 g;
    public final Context h;
    public final iv4 n;
    public final th4 o;
    public final boolean p;
    public final boolean q;
    public ox6 r;
    public final ak8 s;
    public final cg2 t;
    public qz6 u;
    public mz6 v;
    public mz6 w;
    public mz6 x;
    public cz6 y;
    public jy6 z;
    public final m25 a = new m25(this);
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
    public p25(Context context) {
        boolean z;
        ez6 ez6Var;
        dg3 dg3Var;
        iv4 iv4Var = new iv4();
        iv4Var.c = 0;
        iv4Var.d = 3;
        this.n = iv4Var;
        this.o = new th4((Object) this, (byte) 6);
        this.E = new eo3((Object) this, (byte) 7);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = r37.b;
            Intent intent = new Intent(context, (Class<?>) r37.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = gmb.b;
                Intent intent2 = new Intent(context, (Class<?>) gmb.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new ox6(context, new sq3(this));
                ak8 wj8Var = i < 24 ? new wj8(context, this) : new ak8(context, this);
                this.s = wj8Var;
                lj4 lj4Var = new lj4(this, (byte) 23);
                cg2 cg2Var = new cg2();
                cg2Var.d = new Handler(Looper.getMainLooper());
                cg2Var.e = lj4Var;
                this.t = cg2Var;
                a(wj8Var, true);
                ez6Var = this.r;
                if (ez6Var != null) {
                    a(ez6Var, true);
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
                    handler.post((f87) dg3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = gmb.b;
        Intent intent22 = new Intent(context, (Class<?>) gmb.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new ox6(context, new sq3(this));
        if (i < 24) {
        }
        this.s = wj8Var;
        lj4 lj4Var2 = new lj4(this, (byte) 23);
        cg2 cg2Var2 = new cg2();
        cg2Var2.d = new Handler(Looper.getMainLooper());
        cg2Var2.e = lj4Var2;
        this.t = cg2Var2;
        a(wj8Var, true);
        ez6Var = this.r;
        if (ez6Var != null) {
        }
        dg3Var = new dg3(context, this);
        this.c = dg3Var;
        Handler handler2 = (Handler) dg3Var.d;
        if (dg3Var.a) {
        }
    }

    public final void a(ez6 ez6Var, boolean z) {
        if (d(ez6Var) == null) {
            lz6 lz6Var = new lz6(ez6Var, z);
            this.l.add(lz6Var);
            this.a.b(513, lz6Var);
            m(lz6Var, (eq4) ez6Var.n);
            oz6.b();
            ez6Var.f = this.o;
            ez6Var.h(this.z);
        }
    }

    public final String b(lz6 lz6Var, String str) {
        String flattenToShortString = ((ComponentName) lz6Var.d.b).flattenToShortString();
        boolean z = lz6Var.c;
        String q = z ? str : nf4.q(flattenToShortString, ":", str);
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
                if (((mz6) arrayList.get(i)).c.equals(q)) {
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
                        if (((mz6) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new b28(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new b28(flattenToShortString, str), q);
        return q;
    }

    public final mz6 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mz6 mz6Var = (mz6) obj;
            if (mz6Var != this.v && mz6Var.c() == this.s && mz6Var.m("android.media.intent.category.LIVE_AUDIO") && !mz6Var.m("android.media.intent.category.LIVE_VIDEO") && mz6Var.f()) {
                return mz6Var;
            }
        }
        return this.v;
    }

    public final lz6 d(ez6 ez6Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            lz6 lz6Var = (lz6) obj;
            if (lz6Var.a == ez6Var) {
                return lz6Var;
            }
        }
        return null;
    }

    public final mz6 e() {
        mz6 mz6Var = this.d;
        if (mz6Var != null) {
            return mz6Var;
        }
        rmb.g("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        qz6 qz6Var = this.u;
        return qz6Var == null || qz6Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<mz6> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((mz6) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    dz6 dz6Var = (dz6) entry.getValue();
                    dz6Var.h(0);
                    dz6Var.d();
                    it2.remove();
                }
            }
            for (mz6 mz6Var : unmodifiableList) {
                if (!hashMap.containsKey(mz6Var.c)) {
                    dz6 e = mz6Var.c().e(mz6Var.b, this.d.b);
                    e.e();
                    hashMap.put(mz6Var.c, e);
                }
            }
        }
    }

    public final void h(p25 p25Var, mz6 mz6Var, dz6 dz6Var, int i, mz6 mz6Var2, ArrayList arrayList) {
        hmd hmdVar;
        kz6 kz6Var = this.g;
        if (kz6Var != null) {
            kz6Var.f();
            this.g = null;
        }
        kz6 kz6Var2 = new kz6(p25Var, mz6Var, dz6Var, i, mz6Var2, arrayList);
        this.g = kz6Var2;
        if (kz6Var2.b != 3 || (hmdVar = this.f) == null) {
            kz6Var2.m();
            return;
        }
        mz6 mz6Var3 = this.d;
        mz6 mz6Var4 = (mz6) kz6Var2.h;
        byte b = 2;
        hmd.c.b("Prepare transfer from Route(%s) to Route(%s)", mz6Var3, mz6Var4);
        ha1 ha1Var = new ha1();
        ha1Var.c = new ni9();
        ja1 ja1Var = new ja1(ha1Var);
        ia1 ia1Var = ja1Var.b;
        ha1Var.b = ja1Var;
        ha1Var.a = ild.class;
        try {
            ha1Var.a = Boolean.valueOf(hmdVar.b.post(new rd1(hmdVar, mz6Var3, mz6Var4, ha1Var, (byte) 2)));
        } catch (Exception e) {
            ia1Var.l(e);
        }
        kz6 kz6Var3 = this.g;
        p25 p25Var2 = (p25) ((WeakReference) kz6Var3.s).get();
        if (p25Var2 == null || p25Var2.g != kz6Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            kz6Var3.f();
        } else {
            if (((ja1) kz6Var3.w) != null) {
                rmb.g("future is already set");
                return;
            }
            kz6Var3.w = ja1Var;
            jz6 jz6Var = new jz6(kz6Var3, (byte) 0);
            m25 m25Var = p25Var2.a;
            Objects.requireNonNull(m25Var);
            ia1Var.b(jz6Var, new sf2(m25Var, b));
        }
    }

    public final void i(mz6 mz6Var, int i) {
        if (!this.j.contains(mz6Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + mz6Var);
        } else {
            if (!mz6Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + mz6Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                ez6 c = mz6Var.c();
                ox6 ox6Var = this.r;
                if (c == ox6Var && this.d != mz6Var) {
                    ox6Var.s(mz6Var.b);
                    return;
                }
            }
            j(mz6Var, i);
        }
    }

    public final void j(mz6 mz6Var, int i) {
        eq4 eq4Var;
        if (this.d == mz6Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            cz6 cz6Var = this.y;
            if (cz6Var != null) {
                cz6Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (eq4Var = mz6Var.a.e) != null && eq4Var.c) {
            cz6 c = mz6Var.c().c(mz6Var.b);
            if (c != null) {
                Executor g = qr.g(this.h);
                eo3 eo3Var = this.E;
                synchronized (c.a) {
                    if (g == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (eo3Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = g;
                    c.c = eo3Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        hy6 hy6Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new az6(c, eo3Var, hy6Var, arrayList2, (byte) 0));
                    }
                }
                this.x = mz6Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + mz6Var);
        }
        dz6 d = mz6Var.c().d(mz6Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, mz6Var, d, i, null, null);
            return;
        }
        this.d = mz6Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(or7.k4, new b28(null, mz6Var));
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
        jy6 jy6Var;
        int i;
        boolean z;
        int i2;
        fz6 fz6Var = new fz6();
        cg2 cg2Var = this.t;
        long j = 0;
        cg2Var.a = 0L;
        int i3 = 0;
        cg2Var.c = false;
        cg2Var.b = SystemClock.elapsedRealtime();
        ((Handler) cg2Var.d).removeCallbacks((lj4) cg2Var.e);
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
                        ((Handler) cg2Var.d).postDelayed((lj4) cg2Var.e, j3);
                    }
                }
                boolean z4 = cg2Var.c;
                this.B = i4;
                gz6 b = z2 ? fz6Var.b() : gz6.c;
                gz6 b2 = fz6Var.b();
                if (f()) {
                    jy6 jy6Var2 = this.A;
                    if (jy6Var2 != null) {
                        jy6Var2.a();
                        if (jy6Var2.b.equals(b2)) {
                        }
                    }
                    if (!b2.d() || z4) {
                        jy6Var = new jy6(b2, z4);
                        this.A = jy6Var;
                    } else if (this.A != null) {
                        this.A = null;
                        jy6Var = null;
                    }
                    this.r.h(jy6Var);
                }
                jy6 jy6Var3 = this.z;
                if (jy6Var3 != null) {
                    jy6Var3.a();
                    if (jy6Var3.b.equals(b) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!b.d() || z4) {
                    this.z = new jy6(b, z4);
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
                    ez6 ez6Var = ((lz6) obj).a;
                    if (ez6Var != this.r) {
                        ez6Var.h(this.z);
                    }
                }
                return;
            }
            oz6 oz6Var = (oz6) ((WeakReference) arrayList.get(size)).get();
            if (oz6Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = oz6Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    iz6 iz6Var = (iz6) arrayList3.get(i6);
                    gz6 gz6Var = iz6Var.c;
                    if (gz6Var == null) {
                        te6.i("selector must not be null");
                        return;
                    }
                    fz6Var.a(gz6Var.c());
                    long j4 = j;
                    int i7 = (iz6Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = iz6Var.e;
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
                            i2 = iz6Var.d;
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
                    i2 = iz6Var.d;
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
        mz6 mz6Var = this.d;
        if (mz6Var == null) {
            un3 un3Var = this.C;
            if (un3Var != null) {
                un3Var.o();
                return;
            }
            return;
        }
        int i = mz6Var.p;
        iv4 iv4Var = this.n;
        iv4Var.a = i;
        iv4Var.b = mz6Var.q;
        iv4Var.c = (!mz6Var.e() || oz6.g()) ? mz6Var.o : 0;
        iv4Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            iv4Var.e = ox6.p(this.e);
        } else {
            iv4Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((o25) arrayList.get(0)).getClass();
            throw null;
        }
        un3 un3Var2 = this.C;
        if (un3Var2 != null) {
            mz6 mz6Var2 = this.d;
            mz6 mz6Var3 = this.v;
            if (mz6Var3 == null) {
                rmb.g("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (mz6Var2 == mz6Var3 || mz6Var2 == this.w) {
                un3Var2.o();
                return;
            }
            int i2 = iv4Var.c == 1 ? 2 : 0;
            int i3 = iv4Var.b;
            int i4 = iv4Var.a;
            String str = (String) iv4Var.e;
            u07 u07Var = (u07) un3Var2.b;
            if (u07Var != null) {
                wz3 wz3Var = (wz3) un3Var2.c;
                if (wz3Var != null && i2 == 0 && i3 == 0) {
                    wz3Var.c = i4;
                    rtc.a(wz3Var.b(), i4);
                } else {
                    wz3 wz3Var2 = new wz3(un3Var2, i2, i3, i4, str);
                    un3Var2.c = wz3Var2;
                    ((h07) u07Var.b).a.setPlaybackToRemote(wz3Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((eq4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(lz6 lz6Var, eq4 eq4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        eq4 eq4Var2 = lz6Var.e;
        ArrayList arrayList = lz6Var.b;
        if (eq4Var2 != eq4Var) {
            lz6Var.e = eq4Var;
            ArrayList arrayList2 = this.j;
            m25 m25Var = this.a;
            if (eq4Var != null) {
                List list = eq4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    hy6 hy6Var = (hy6) list.get(i2);
                    if (hy6Var != null && hy6Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    hy6 hy6Var2 = (hy6) it2.next();
                    if (hy6Var2 == null || !hy6Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + hy6Var2);
                    } else {
                        String d = hy6Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((mz6) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            mz6 mz6Var = new mz6(lz6Var, d, b(lz6Var, d), hy6Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, mz6Var);
                            arrayList2.add(mz6Var);
                            if (hy6Var2.c().isEmpty()) {
                                mz6Var.i(hy6Var2);
                                m25Var.b(or7.f4, mz6Var);
                            } else {
                                arrayList3.add(new b28(mz6Var, hy6Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + hy6Var2);
                            } else {
                                mz6 mz6Var2 = (mz6) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!hy6Var2.c().isEmpty()) {
                                    arrayList4.add(new b28(mz6Var2, hy6Var2));
                                } else if (n(mz6Var2, hy6Var2) != 0 && mz6Var2 == this.d) {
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
                    b28 b28Var = (b28) obj;
                    mz6 mz6Var3 = (mz6) b28Var.a;
                    mz6Var3.i((hy6) b28Var.b);
                    m25Var.b(or7.f4, mz6Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    b28 b28Var2 = (b28) obj2;
                    mz6 mz6Var4 = (mz6) b28Var2.a;
                    if (n(mz6Var4, (hy6) b28Var2.b) != 0 && mz6Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    mz6 mz6Var5 = (mz6) arrayList.get(size);
                    mz6Var5.i(null);
                    arrayList2.remove(mz6Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    m25Var.b(or7.g4, (mz6) arrayList.remove(size2));
                }
                m25Var.b(515, lz6Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + eq4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            m25Var.b(515, lz6Var);
        }
    }

    public final int n(mz6 mz6Var, hy6 hy6Var) {
        int i = mz6Var.i(hy6Var);
        if (i != 0) {
            int i2 = i & 1;
            m25 m25Var = this.a;
            if (i2 != 0) {
                m25Var.b(or7.h4, mz6Var);
            }
            if ((i & 2) != 0) {
                m25Var.b(or7.i4, mz6Var);
            }
            if ((i & 4) != 0) {
                m25Var.b(or7.j4, mz6Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        mz6 mz6Var = this.v;
        if (mz6Var != null && !mz6Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        mz6 mz6Var2 = this.v;
        ak8 ak8Var = this.s;
        ArrayList arrayList = this.j;
        if (mz6Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                mz6 mz6Var3 = (mz6) obj;
                if (mz6Var3.c() == ak8Var && mz6Var3.b.equals("DEFAULT_ROUTE") && mz6Var3.f()) {
                    this.v = mz6Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        mz6 mz6Var4 = this.w;
        if (mz6Var4 != null && !mz6Var4.f()) {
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
                mz6 mz6Var5 = (mz6) obj2;
                if (mz6Var5.c() == ak8Var && mz6Var5.m("android.media.intent.category.LIVE_AUDIO") && !mz6Var5.m("android.media.intent.category.LIVE_VIDEO") && mz6Var5.f()) {
                    this.w = mz6Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        mz6 mz6Var6 = this.d;
        if (mz6Var6 == null || !mz6Var6.g) {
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
