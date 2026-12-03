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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class j35 {
    public static final /* synthetic */ int F = 0;
    public cz6 A;
    public int B;
    public no3 C;
    public n17 D;
    public final zo3 E;
    public final wg3 c;
    public f07 d;
    public wz6 e;
    public gnd f;
    public d07 g;
    public final Context h;
    public final bw4 n;
    public final bo4 o;
    public final boolean p;
    public final boolean q;
    public gy6 r;
    public final pk8 s;
    public final pg2 t;
    public j07 u;
    public f07 v;
    public f07 w;
    public f07 x;
    public vz6 y;
    public cz6 z;
    public final g35 a = new g35(this);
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
    public j35(Context context) {
        boolean z;
        xz6 xz6Var;
        wg3 wg3Var;
        bw4 bw4Var = new bw4();
        bw4Var.c = 0;
        bw4Var.d = 3;
        this.n = bw4Var;
        this.o = new bo4((Object) this, (byte) 4);
        this.E = new zo3((Object) this, (byte) 6);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = k47.b;
            Intent intent = new Intent(context, (Class<?>) k47.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = ymb.b;
                Intent intent2 = new Intent(context, (Class<?>) ymb.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new gy6(context, new nz3((Object) this, (byte) 8));
                pk8 lk8Var = i < 24 ? new lk8(context, this) : new pk8(context, this);
                this.s = lk8Var;
                ul4 ul4Var = new ul4(this, (byte) 22);
                pg2 pg2Var = new pg2();
                pg2Var.d = new Handler(Looper.getMainLooper());
                pg2Var.e = ul4Var;
                this.t = pg2Var;
                a(lk8Var, true);
                xz6Var = this.r;
                if (xz6Var != null) {
                    a(xz6Var, true);
                }
                wg3Var = new wg3(context, this);
                this.c = wg3Var;
                Handler handler = (Handler) wg3Var.d;
                if (wg3Var.a) {
                    wg3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) wg3Var.b).registerReceiver((hk) wg3Var.g, intentFilter, null, handler);
                    handler.post((y87) wg3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = ymb.b;
        Intent intent22 = new Intent(context, (Class<?>) ymb.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new gy6(context, new nz3((Object) this, (byte) 8));
        if (i < 24) {
        }
        this.s = lk8Var;
        ul4 ul4Var2 = new ul4(this, (byte) 22);
        pg2 pg2Var2 = new pg2();
        pg2Var2.d = new Handler(Looper.getMainLooper());
        pg2Var2.e = ul4Var2;
        this.t = pg2Var2;
        a(lk8Var, true);
        xz6Var = this.r;
        if (xz6Var != null) {
        }
        wg3Var = new wg3(context, this);
        this.c = wg3Var;
        Handler handler2 = (Handler) wg3Var.d;
        if (wg3Var.a) {
        }
    }

    public final void a(xz6 xz6Var, boolean z) {
        if (d(xz6Var) == null) {
            e07 e07Var = new e07(xz6Var, z);
            this.l.add(e07Var);
            this.a.b(513, e07Var);
            m(e07Var, (xq4) xz6Var.n);
            h07.b();
            xz6Var.f = this.o;
            xz6Var.h(this.z);
        }
    }

    public final String b(e07 e07Var, String str) {
        String flattenToShortString = ((ComponentName) e07Var.d.b).flattenToShortString();
        boolean z = e07Var.c;
        String p = z ? str : ig4.p(flattenToShortString, ":", str);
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
                if (((f07) arrayList.get(i)).c.equals(p)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", z00.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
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
                        if (((f07) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new q28(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new q28(flattenToShortString, str), p);
        return p;
    }

    public final f07 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            f07 f07Var = (f07) obj;
            if (f07Var != this.v && f07Var.c() == this.s && f07Var.m("android.media.intent.category.LIVE_AUDIO") && !f07Var.m("android.media.intent.category.LIVE_VIDEO") && f07Var.f()) {
                return f07Var;
            }
        }
        return this.v;
    }

    public final e07 d(xz6 xz6Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e07 e07Var = (e07) obj;
            if (e07Var.a == xz6Var) {
                return e07Var;
            }
        }
        return null;
    }

    public final f07 e() {
        f07 f07Var = this.d;
        if (f07Var != null) {
            return f07Var;
        }
        jnb.g("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        j07 j07Var = this.u;
        return j07Var == null || j07Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<f07> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((f07) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    wz6 wz6Var = (wz6) entry.getValue();
                    wz6Var.h(0);
                    wz6Var.d();
                    it2.remove();
                }
            }
            for (f07 f07Var : unmodifiableList) {
                if (!hashMap.containsKey(f07Var.c)) {
                    wz6 e = f07Var.c().e(f07Var.b, this.d.b);
                    e.e();
                    hashMap.put(f07Var.c, e);
                }
            }
        }
    }

    public final void h(j35 j35Var, f07 f07Var, wz6 wz6Var, int i, f07 f07Var2, ArrayList arrayList) {
        gnd gndVar;
        d07 d07Var = this.g;
        if (d07Var != null) {
            d07Var.f();
            this.g = null;
        }
        d07 d07Var2 = new d07(j35Var, f07Var, wz6Var, i, f07Var2, arrayList);
        this.g = d07Var2;
        if (d07Var2.b != 3 || (gndVar = this.f) == null) {
            d07Var2.m();
            return;
        }
        f07 f07Var3 = this.d;
        f07 f07Var4 = (f07) d07Var2.h;
        byte b = 2;
        gnd.c.b("Prepare transfer from Route(%s) to Route(%s)", f07Var3, f07Var4);
        ta1 ta1Var = new ta1();
        ta1Var.c = new cj9();
        va1 va1Var = new va1(ta1Var);
        ua1 ua1Var = va1Var.b;
        ta1Var.b = va1Var;
        ta1Var.a = hmd.class;
        try {
            ta1Var.a = Boolean.valueOf(gndVar.b.post(new de1(gndVar, f07Var3, f07Var4, ta1Var, (byte) 2)));
        } catch (Exception e) {
            ua1Var.l(e);
        }
        d07 d07Var3 = this.g;
        j35 j35Var2 = (j35) ((WeakReference) d07Var3.s).get();
        if (j35Var2 == null || j35Var2.g != d07Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            d07Var3.f();
        } else {
            if (((va1) d07Var3.w) != null) {
                jnb.g("future is already set");
                return;
            }
            d07Var3.w = va1Var;
            c07 c07Var = new c07(d07Var3, (byte) 0);
            g35 g35Var = j35Var2.a;
            Objects.requireNonNull(g35Var);
            ua1Var.b(c07Var, new fg2(g35Var, b));
        }
    }

    public final void i(f07 f07Var, int i) {
        if (!this.j.contains(f07Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + f07Var);
        } else {
            if (!f07Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + f07Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                xz6 c = f07Var.c();
                gy6 gy6Var = this.r;
                if (c == gy6Var && this.d != f07Var) {
                    gy6Var.s(f07Var.b);
                    return;
                }
            }
            j(f07Var, i);
        }
    }

    public final void j(f07 f07Var, int i) {
        xq4 xq4Var;
        if (this.d == f07Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            vz6 vz6Var = this.y;
            if (vz6Var != null) {
                vz6Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (xq4Var = f07Var.a.e) != null && xq4Var.c) {
            vz6 c = f07Var.c().c(f07Var.b);
            if (c != null) {
                Executor g = ds.g(this.h);
                zo3 zo3Var = this.E;
                synchronized (c.a) {
                    if (g == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (zo3Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = g;
                    c.c = zo3Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        az6 az6Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new tz6(c, zo3Var, az6Var, arrayList2, (byte) 0));
                    }
                }
                this.x = f07Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + f07Var);
        }
        wz6 d = f07Var.c().d(f07Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, f07Var, d, i, null, null);
            return;
        }
        this.d = f07Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(ds7.k4, new q28(null, f07Var));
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
        cz6 cz6Var;
        int i;
        boolean z;
        int i2;
        yz6 yz6Var = new yz6();
        pg2 pg2Var = this.t;
        long j = 0;
        pg2Var.a = 0L;
        int i3 = 0;
        pg2Var.c = false;
        pg2Var.b = SystemClock.elapsedRealtime();
        ((Handler) pg2Var.d).removeCallbacks((ul4) pg2Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (pg2Var.c) {
                    long j3 = pg2Var.a;
                    if (j3 > j2) {
                        ((Handler) pg2Var.d).postDelayed((ul4) pg2Var.e, j3);
                    }
                }
                boolean z4 = pg2Var.c;
                this.B = i4;
                zz6 b = z2 ? yz6Var.b() : zz6.c;
                zz6 b2 = yz6Var.b();
                if (f()) {
                    cz6 cz6Var2 = this.A;
                    if (cz6Var2 != null) {
                        cz6Var2.a();
                        if (cz6Var2.b.equals(b2)) {
                        }
                    }
                    if (!b2.d() || z4) {
                        cz6Var = new cz6(b2, z4);
                        this.A = cz6Var;
                    } else if (this.A != null) {
                        this.A = null;
                        cz6Var = null;
                    }
                    this.r.h(cz6Var);
                }
                cz6 cz6Var3 = this.z;
                if (cz6Var3 != null) {
                    cz6Var3.a();
                    if (cz6Var3.b.equals(b) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!b.d() || z4) {
                    this.z = new cz6(b, z4);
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
                    xz6 xz6Var = ((e07) obj).a;
                    if (xz6Var != this.r) {
                        xz6Var.h(this.z);
                    }
                }
                return;
            }
            h07 h07Var = (h07) ((WeakReference) arrayList.get(size)).get();
            if (h07Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = h07Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    b07 b07Var = (b07) arrayList3.get(i6);
                    zz6 zz6Var = b07Var.c;
                    if (zz6Var == null) {
                        nf6.i("selector must not be null");
                        return;
                    }
                    yz6Var.a(zz6Var.c());
                    long j4 = j;
                    int i7 = (b07Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = b07Var.e;
                    if (i7 == 0) {
                        pg2Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = pg2Var.b;
                        if (j6 - j5 < 30000) {
                            pg2Var.a = Math.max(pg2Var.a, (j5 + 30000) - j6);
                            z = true;
                            pg2Var.c = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = b07Var.d;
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
                    i2 = b07Var.d;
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
        f07 f07Var = this.d;
        if (f07Var == null) {
            no3 no3Var = this.C;
            if (no3Var != null) {
                no3Var.o();
                return;
            }
            return;
        }
        int i = f07Var.p;
        bw4 bw4Var = this.n;
        bw4Var.a = i;
        bw4Var.b = f07Var.q;
        bw4Var.c = (!f07Var.e() || h07.g()) ? f07Var.o : 0;
        bw4Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            bw4Var.e = gy6.p(this.e);
        } else {
            bw4Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((i35) arrayList.get(0)).getClass();
            throw null;
        }
        no3 no3Var2 = this.C;
        if (no3Var2 != null) {
            f07 f07Var2 = this.d;
            f07 f07Var3 = this.v;
            if (f07Var3 == null) {
                jnb.g("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (f07Var2 == f07Var3 || f07Var2 == this.w) {
                no3Var2.o();
                return;
            }
            int i2 = bw4Var.c == 1 ? 2 : 0;
            int i3 = bw4Var.b;
            int i4 = bw4Var.a;
            String str = (String) bw4Var.e;
            n17 n17Var = (n17) no3Var2.b;
            if (n17Var != null) {
                r04 r04Var = (r04) no3Var2.c;
                if (r04Var != null && i2 == 0 && i3 == 0) {
                    r04Var.c = i4;
                    luc.a(r04Var.b(), i4);
                } else {
                    r04 r04Var2 = new r04(no3Var2, i2, i3, i4, str);
                    no3Var2.c = r04Var2;
                    ((a17) n17Var.b).a.setPlaybackToRemote(r04Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((xq4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(e07 e07Var, xq4 xq4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        xq4 xq4Var2 = e07Var.e;
        ArrayList arrayList = e07Var.b;
        if (xq4Var2 != xq4Var) {
            e07Var.e = xq4Var;
            ArrayList arrayList2 = this.j;
            g35 g35Var = this.a;
            if (xq4Var != null) {
                List list = xq4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    az6 az6Var = (az6) list.get(i2);
                    if (az6Var != null && az6Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    az6 az6Var2 = (az6) it2.next();
                    if (az6Var2 == null || !az6Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + az6Var2);
                    } else {
                        String d = az6Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((f07) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            f07 f07Var = new f07(e07Var, d, b(e07Var, d), az6Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, f07Var);
                            arrayList2.add(f07Var);
                            if (az6Var2.c().isEmpty()) {
                                f07Var.i(az6Var2);
                                g35Var.b(ds7.f4, f07Var);
                            } else {
                                arrayList3.add(new q28(f07Var, az6Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + az6Var2);
                            } else {
                                f07 f07Var2 = (f07) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!az6Var2.c().isEmpty()) {
                                    arrayList4.add(new q28(f07Var2, az6Var2));
                                } else if (n(f07Var2, az6Var2) != 0 && f07Var2 == this.d) {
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
                    q28 q28Var = (q28) obj;
                    f07 f07Var3 = (f07) q28Var.a;
                    f07Var3.i((az6) q28Var.b);
                    g35Var.b(ds7.f4, f07Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    q28 q28Var2 = (q28) obj2;
                    f07 f07Var4 = (f07) q28Var2.a;
                    if (n(f07Var4, (az6) q28Var2.b) != 0 && f07Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    f07 f07Var5 = (f07) arrayList.get(size);
                    f07Var5.i(null);
                    arrayList2.remove(f07Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    g35Var.b(ds7.g4, (f07) arrayList.remove(size2));
                }
                g35Var.b(515, e07Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + xq4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            g35Var.b(515, e07Var);
        }
    }

    public final int n(f07 f07Var, az6 az6Var) {
        int i = f07Var.i(az6Var);
        if (i != 0) {
            int i2 = i & 1;
            g35 g35Var = this.a;
            if (i2 != 0) {
                g35Var.b(ds7.h4, f07Var);
            }
            if ((i & 2) != 0) {
                g35Var.b(ds7.i4, f07Var);
            }
            if ((i & 4) != 0) {
                g35Var.b(ds7.j4, f07Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        f07 f07Var = this.v;
        if (f07Var != null && !f07Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        f07 f07Var2 = this.v;
        pk8 pk8Var = this.s;
        ArrayList arrayList = this.j;
        if (f07Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                f07 f07Var3 = (f07) obj;
                if (f07Var3.c() == pk8Var && f07Var3.b.equals("DEFAULT_ROUTE") && f07Var3.f()) {
                    this.v = f07Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        f07 f07Var4 = this.w;
        if (f07Var4 != null && !f07Var4.f()) {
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
                f07 f07Var5 = (f07) obj2;
                if (f07Var5.c() == pk8Var && f07Var5.m("android.media.intent.category.LIVE_AUDIO") && !f07Var5.m("android.media.intent.category.LIVE_VIDEO") && f07Var5.f()) {
                    this.w = f07Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        f07 f07Var6 = this.d;
        if (f07Var6 == null || !f07Var6.g) {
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
