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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class l35 {
    public static final /* synthetic */ int F = 0;
    public dz6 A;
    public int B;
    public oo3 C;
    public p17 D;
    public final ap3 E;
    public final xg3 c;
    public g07 d;
    public xz6 e;
    public gnd f;
    public e07 g;
    public final Context h;
    public final dw4 n;
    public final do4 o;
    public final boolean p;
    public final boolean q;
    public iy6 r;
    public final qk8 s;
    public final qg2 t;
    public k07 u;
    public g07 v;
    public g07 w;
    public g07 x;
    public wz6 y;
    public dz6 z;
    public final i35 a = new i35(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l35(Context context) {
        boolean z;
        yz6 yz6Var;
        xg3 xg3Var;
        dw4 dw4Var = new dw4();
        dw4Var.c = 0;
        dw4Var.d = 3;
        this.n = dw4Var;
        this.o = new do4((Object) this, (byte) 4);
        this.E = new ap3((Object) this, (byte) 6);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = m47.b;
            Intent intent = new Intent(context, (Class<?>) m47.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = zmb.b;
                Intent intent2 = new Intent(context, (Class<?>) zmb.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new iy6(context, new oz3((Object) this, (byte) 8));
                qk8 mk8Var = i < 24 ? new mk8(context, this) : new qk8(context, this);
                this.s = mk8Var;
                vl4 vl4Var = new vl4(this, (byte) 22);
                qg2 qg2Var = new qg2();
                qg2Var.d = new Handler(Looper.getMainLooper());
                qg2Var.e = vl4Var;
                this.t = qg2Var;
                a(mk8Var, true);
                yz6Var = this.r;
                if (yz6Var != null) {
                    a(yz6Var, true);
                }
                xg3Var = new xg3(context, this);
                this.c = xg3Var;
                Handler handler = (Handler) xg3Var.d;
                if (xg3Var.a) {
                    xg3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) xg3Var.b).registerReceiver((ik) xg3Var.g, intentFilter, null, handler);
                    handler.post((a97) xg3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = zmb.b;
        Intent intent22 = new Intent(context, (Class<?>) zmb.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new iy6(context, new oz3((Object) this, (byte) 8));
        if (i < 24) {
        }
        this.s = mk8Var;
        vl4 vl4Var2 = new vl4(this, (byte) 22);
        qg2 qg2Var2 = new qg2();
        qg2Var2.d = new Handler(Looper.getMainLooper());
        qg2Var2.e = vl4Var2;
        this.t = qg2Var2;
        a(mk8Var, true);
        yz6Var = this.r;
        if (yz6Var != null) {
        }
        xg3Var = new xg3(context, this);
        this.c = xg3Var;
        Handler handler2 = (Handler) xg3Var.d;
        if (xg3Var.a) {
        }
    }

    public final void a(yz6 yz6Var, boolean z) {
        if (d(yz6Var) == null) {
            f07 f07Var = new f07(yz6Var, z);
            this.l.add(f07Var);
            this.a.b(513, f07Var);
            m(f07Var, (zq4) yz6Var.n);
            i07.b();
            yz6Var.f = this.o;
            yz6Var.h(this.z);
        }
    }

    public final String b(f07 f07Var, String str) {
        String flattenToShortString = ((ComponentName) f07Var.d.b).flattenToShortString();
        boolean z = f07Var.c;
        String p = z ? str : en4.p(flattenToShortString, ":", str);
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
                if (((g07) arrayList.get(i)).c.equals(p)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", a10.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = p + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            i3 = -1;
                            break;
                        }
                        if (((g07) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new r28(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new r28(flattenToShortString, str), p);
        return p;
    }

    public final g07 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            g07 g07Var = (g07) obj;
            if (g07Var != this.v && g07Var.c() == this.s && g07Var.m("android.media.intent.category.LIVE_AUDIO") && !g07Var.m("android.media.intent.category.LIVE_VIDEO") && g07Var.f()) {
                return g07Var;
            }
        }
        return this.v;
    }

    public final f07 d(yz6 yz6Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            f07 f07Var = (f07) obj;
            if (f07Var.a == yz6Var) {
                return f07Var;
            }
        }
        return null;
    }

    public final g07 e() {
        g07 g07Var = this.d;
        if (g07Var != null) {
            return g07Var;
        }
        knb.g("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        k07 k07Var = this.u;
        return k07Var == null || k07Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<g07> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((g07) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    xz6 xz6Var = (xz6) entry.getValue();
                    xz6Var.h(0);
                    xz6Var.d();
                    it2.remove();
                }
            }
            for (g07 g07Var : unmodifiableList) {
                if (!hashMap.containsKey(g07Var.c)) {
                    xz6 e = g07Var.c().e(g07Var.b, this.d.b);
                    e.e();
                    hashMap.put(g07Var.c, e);
                }
            }
        }
    }

    public final void h(l35 l35Var, g07 g07Var, xz6 xz6Var, int i, g07 g07Var2, ArrayList arrayList) {
        gnd gndVar;
        e07 e07Var = this.g;
        if (e07Var != null) {
            e07Var.f();
            this.g = null;
        }
        e07 e07Var2 = new e07(l35Var, g07Var, xz6Var, i, g07Var2, arrayList);
        this.g = e07Var2;
        if (e07Var2.b != 3 || (gndVar = this.f) == null) {
            e07Var2.m();
            return;
        }
        g07 g07Var3 = this.d;
        g07 g07Var4 = (g07) e07Var2.h;
        byte b = 2;
        gnd.c.b("Prepare transfer from Route(%s) to Route(%s)", g07Var3, g07Var4);
        ua1 ua1Var = new ua1();
        ua1Var.c = new dj9();
        wa1 wa1Var = new wa1(ua1Var);
        va1 va1Var = wa1Var.b;
        ua1Var.b = wa1Var;
        ua1Var.a = hmd.class;
        try {
            ua1Var.a = Boolean.valueOf(gndVar.b.post(new ee1(gndVar, g07Var3, g07Var4, ua1Var, (byte) 2)));
        } catch (Exception e) {
            va1Var.l(e);
        }
        e07 e07Var3 = this.g;
        l35 l35Var2 = (l35) ((WeakReference) e07Var3.s).get();
        if (l35Var2 == null || l35Var2.g != e07Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            e07Var3.f();
        } else {
            if (((wa1) e07Var3.w) != null) {
                knb.g("future is already set");
                return;
            }
            e07Var3.w = wa1Var;
            d07 d07Var = new d07(e07Var3, (byte) 0);
            i35 i35Var = l35Var2.a;
            Objects.requireNonNull(i35Var);
            va1Var.b(d07Var, new gg2(i35Var, b));
        }
    }

    public final void i(g07 g07Var, int i) {
        if (!this.j.contains(g07Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + g07Var);
        } else {
            if (!g07Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + g07Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                yz6 c = g07Var.c();
                iy6 iy6Var = this.r;
                if (c == iy6Var && this.d != g07Var) {
                    iy6Var.s(g07Var.b);
                    return;
                }
            }
            j(g07Var, i);
        }
    }

    public final void j(g07 g07Var, int i) {
        zq4 zq4Var;
        if (this.d == g07Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            wz6 wz6Var = this.y;
            if (wz6Var != null) {
                wz6Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (zq4Var = g07Var.a.e) != null && zq4Var.c) {
            wz6 c = g07Var.c().c(g07Var.b);
            if (c != null) {
                Executor g = es.g(this.h);
                ap3 ap3Var = this.E;
                synchronized (c.a) {
                    if (g == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (ap3Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = g;
                    c.c = ap3Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        bz6 bz6Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new uz6(c, ap3Var, bz6Var, arrayList2, (byte) 0));
                    }
                }
                this.x = g07Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + g07Var);
        }
        xz6 d = g07Var.c().d(g07Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, g07Var, d, i, null, null);
            return;
        }
        this.d = g07Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(es7.k4, new r28(null, g07Var));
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
        dz6 dz6Var;
        int i;
        boolean z;
        int i2;
        zz6 zz6Var = new zz6();
        qg2 qg2Var = this.t;
        long j = 0;
        qg2Var.a = 0L;
        int i3 = 0;
        qg2Var.c = false;
        qg2Var.b = SystemClock.elapsedRealtime();
        ((Handler) qg2Var.d).removeCallbacks((vl4) qg2Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (qg2Var.c) {
                    long j3 = qg2Var.a;
                    if (j3 > j2) {
                        ((Handler) qg2Var.d).postDelayed((vl4) qg2Var.e, j3);
                    }
                }
                boolean z4 = qg2Var.c;
                this.B = i4;
                a07 b = z2 ? zz6Var.b() : a07.c;
                a07 b2 = zz6Var.b();
                if (f()) {
                    dz6 dz6Var2 = this.A;
                    if (dz6Var2 != null) {
                        dz6Var2.a();
                        if (dz6Var2.b.equals(b2)) {
                        }
                    }
                    if (!b2.d() || z4) {
                        dz6Var = new dz6(b2, z4);
                        this.A = dz6Var;
                    } else if (this.A != null) {
                        this.A = null;
                        dz6Var = null;
                    }
                    this.r.h(dz6Var);
                }
                dz6 dz6Var3 = this.z;
                if (dz6Var3 != null) {
                    dz6Var3.a();
                    if (dz6Var3.b.equals(b) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!b.d() || z4) {
                    this.z = new dz6(b, z4);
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
                    yz6 yz6Var = ((f07) obj).a;
                    if (yz6Var != this.r) {
                        yz6Var.h(this.z);
                    }
                }
                return;
            }
            i07 i07Var = (i07) ((WeakReference) arrayList.get(size)).get();
            if (i07Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = i07Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    c07 c07Var = (c07) arrayList3.get(i6);
                    a07 a07Var = c07Var.c;
                    if (a07Var == null) {
                        pf6.i("selector must not be null");
                        return;
                    }
                    zz6Var.a(a07Var.c());
                    long j4 = j;
                    int i7 = (c07Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = c07Var.e;
                    if (i7 == 0) {
                        qg2Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = qg2Var.b;
                        if (j6 - j5 < 30000) {
                            qg2Var.a = Math.max(qg2Var.a, (j5 + 30000) - j6);
                            z = true;
                            qg2Var.c = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = c07Var.d;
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
                    i2 = c07Var.d;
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
        g07 g07Var = this.d;
        if (g07Var == null) {
            oo3 oo3Var = this.C;
            if (oo3Var != null) {
                oo3Var.o();
                return;
            }
            return;
        }
        int i = g07Var.p;
        dw4 dw4Var = this.n;
        dw4Var.a = i;
        dw4Var.b = g07Var.q;
        dw4Var.c = (!g07Var.e() || i07.g()) ? g07Var.o : 0;
        dw4Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            dw4Var.e = iy6.p(this.e);
        } else {
            dw4Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((k35) arrayList.get(0)).getClass();
            throw null;
        }
        oo3 oo3Var2 = this.C;
        if (oo3Var2 != null) {
            g07 g07Var2 = this.d;
            g07 g07Var3 = this.v;
            if (g07Var3 == null) {
                knb.g("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (g07Var2 == g07Var3 || g07Var2 == this.w) {
                oo3Var2.o();
                return;
            }
            int i2 = dw4Var.c == 1 ? 2 : 0;
            int i3 = dw4Var.b;
            int i4 = dw4Var.a;
            String str = (String) dw4Var.e;
            p17 p17Var = (p17) oo3Var2.b;
            if (p17Var != null) {
                s04 s04Var = (s04) oo3Var2.c;
                if (s04Var != null && i2 == 0 && i3 == 0) {
                    s04Var.c = i4;
                    muc.a(s04Var.b(), i4);
                } else {
                    s04 s04Var2 = new s04(oo3Var2, i2, i3, i4, str);
                    oo3Var2.c = s04Var2;
                    ((c17) p17Var.b).a.setPlaybackToRemote(s04Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((zq4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(f07 f07Var, zq4 zq4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        zq4 zq4Var2 = f07Var.e;
        ArrayList arrayList = f07Var.b;
        if (zq4Var2 != zq4Var) {
            f07Var.e = zq4Var;
            ArrayList arrayList2 = this.j;
            i35 i35Var = this.a;
            if (zq4Var != null) {
                List list = zq4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    bz6 bz6Var = (bz6) list.get(i2);
                    if (bz6Var != null && bz6Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    bz6 bz6Var2 = (bz6) it2.next();
                    if (bz6Var2 == null || !bz6Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + bz6Var2);
                    } else {
                        String d = bz6Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((g07) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            g07 g07Var = new g07(f07Var, d, b(f07Var, d), bz6Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, g07Var);
                            arrayList2.add(g07Var);
                            if (bz6Var2.c().isEmpty()) {
                                g07Var.i(bz6Var2);
                                i35Var.b(es7.f4, g07Var);
                            } else {
                                arrayList3.add(new r28(g07Var, bz6Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + bz6Var2);
                            } else {
                                g07 g07Var2 = (g07) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!bz6Var2.c().isEmpty()) {
                                    arrayList4.add(new r28(g07Var2, bz6Var2));
                                } else if (n(g07Var2, bz6Var2) != 0 && g07Var2 == this.d) {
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
                    r28 r28Var = (r28) obj;
                    g07 g07Var3 = (g07) r28Var.a;
                    g07Var3.i((bz6) r28Var.b);
                    i35Var.b(es7.f4, g07Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    r28 r28Var2 = (r28) obj2;
                    g07 g07Var4 = (g07) r28Var2.a;
                    if (n(g07Var4, (bz6) r28Var2.b) != 0 && g07Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    g07 g07Var5 = (g07) arrayList.get(size);
                    g07Var5.i(null);
                    arrayList2.remove(g07Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    i35Var.b(es7.g4, (g07) arrayList.remove(size2));
                }
                i35Var.b(515, f07Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + zq4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            i35Var.b(515, f07Var);
        }
    }

    public final int n(g07 g07Var, bz6 bz6Var) {
        int i = g07Var.i(bz6Var);
        if (i != 0) {
            int i2 = i & 1;
            i35 i35Var = this.a;
            if (i2 != 0) {
                i35Var.b(es7.h4, g07Var);
            }
            if ((i & 2) != 0) {
                i35Var.b(es7.i4, g07Var);
            }
            if ((i & 4) != 0) {
                i35Var.b(es7.j4, g07Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        g07 g07Var = this.v;
        if (g07Var != null && !g07Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        g07 g07Var2 = this.v;
        qk8 qk8Var = this.s;
        ArrayList arrayList = this.j;
        if (g07Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                g07 g07Var3 = (g07) obj;
                if (g07Var3.c() == qk8Var && g07Var3.b.equals("DEFAULT_ROUTE") && g07Var3.f()) {
                    this.v = g07Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        g07 g07Var4 = this.w;
        if (g07Var4 != null && !g07Var4.f()) {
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
                g07 g07Var5 = (g07) obj2;
                if (g07Var5.c() == qk8Var && g07Var5.m("android.media.intent.category.LIVE_AUDIO") && !g07Var5.m("android.media.intent.category.LIVE_VIDEO") && g07Var5.f()) {
                    this.w = g07Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        g07 g07Var6 = this.d;
        if (g07Var6 == null || !g07Var6.g) {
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
