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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pb5 {
    public static final /* synthetic */ int F = 0;
    public j87 A;
    public int B;
    public t63 C;
    public ta7 D;
    public final bl3 E;
    public final fl3 c;
    public l97 d;
    public d97 e;
    public vnf f;
    public j97 g;
    public final Context h;
    public final m25 n;
    public final fqh o;
    public final boolean p;
    public final boolean q;
    public o77 r;
    public final fw8 s;
    public final ej2 t;
    public p97 u;
    public l97 v;
    public l97 w;
    public l97 x;
    public c97 y;
    public j87 z;
    public final mb5 a = new mb5(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pb5(Context context) {
        boolean z;
        e97 e97Var;
        fl3 fl3Var;
        m25 m25Var = new m25();
        byte b = 0;
        m25Var.c = 0;
        m25Var.d = 3;
        this.n = m25Var;
        this.o = new fqh(this);
        this.E = new bl3((Object) this, (byte) 8);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = qd7.b;
            Intent intent = new Intent(context, (Class<?>) qd7.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = h1c.b;
                Intent intent2 = new Intent(context, (Class<?>) h1c.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new o77(context, new zo4((Object) this, (byte) 5));
                fw8 bw8Var = i < 24 ? new bw8(context, this) : new fw8(context, this);
                this.s = bw8Var;
                lb5 lb5Var = new lb5(this, b);
                ej2 ej2Var = new ej2();
                ej2Var.d = new Handler(Looper.getMainLooper());
                ej2Var.e = lb5Var;
                this.t = ej2Var;
                a(bw8Var, true);
                e97Var = this.r;
                if (e97Var != null) {
                    a(e97Var, true);
                }
                fl3Var = new fl3(context, this);
                this.c = fl3Var;
                Handler handler = (Handler) fl3Var.d;
                if (fl3Var.a) {
                    fl3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) fl3Var.b).registerReceiver((tl) fl3Var.g, intentFilter, null, handler);
                    handler.post((ak7) fl3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = h1c.b;
        Intent intent22 = new Intent(context, (Class<?>) h1c.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new o77(context, new zo4((Object) this, (byte) 5));
        if (i < 24) {
        }
        this.s = bw8Var;
        lb5 lb5Var2 = new lb5(this, b);
        ej2 ej2Var2 = new ej2();
        ej2Var2.d = new Handler(Looper.getMainLooper());
        ej2Var2.e = lb5Var2;
        this.t = ej2Var2;
        a(bw8Var, true);
        e97Var = this.r;
        if (e97Var != null) {
        }
        fl3Var = new fl3(context, this);
        this.c = fl3Var;
        Handler handler2 = (Handler) fl3Var.d;
        if (fl3Var.a) {
        }
    }

    public final void a(e97 e97Var, boolean z) {
        if (d(e97Var) == null) {
            k97 k97Var = new k97(e97Var, z);
            this.l.add(k97Var);
            this.a.b(513, k97Var);
            m(k97Var, (xw4) e97Var.n);
            n97.b();
            e97Var.f = this.o;
            e97Var.h(this.z);
        }
    }

    public final String b(k97 k97Var, String str) {
        String flattenToShortString = ((ComponentName) k97Var.d.b).flattenToShortString();
        boolean z = k97Var.c;
        String r = z ? str : kl4.r(flattenToShortString, ":", str);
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
                if (((l97) arrayList.get(i)).c.equals(r)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", w50.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = r + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            i3 = -1;
                            break;
                        }
                        if (((l97) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new he8(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new he8(flattenToShortString, str), r);
        return r;
    }

    public final l97 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l97 l97Var = (l97) obj;
            if (l97Var != this.v && l97Var.c() == this.s && l97Var.m("android.media.intent.category.LIVE_AUDIO") && !l97Var.m("android.media.intent.category.LIVE_VIDEO") && l97Var.f()) {
                return l97Var;
            }
        }
        return this.v;
    }

    public final k97 d(e97 e97Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k97 k97Var = (k97) obj;
            if (k97Var.a == e97Var) {
                return k97Var;
            }
        }
        return null;
    }

    public final l97 e() {
        l97 l97Var = this.d;
        if (l97Var != null) {
            return l97Var;
        }
        dld.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        p97 p97Var = this.u;
        return p97Var == null || p97Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<l97> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((l97) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    d97 d97Var = (d97) entry.getValue();
                    d97Var.h(0);
                    d97Var.d();
                    it2.remove();
                }
            }
            for (l97 l97Var : unmodifiableList) {
                if (!hashMap.containsKey(l97Var.c)) {
                    d97 e = l97Var.c().e(l97Var.b, this.d.b);
                    e.e();
                    hashMap.put(l97Var.c, e);
                }
            }
        }
    }

    public final void h(pb5 pb5Var, l97 l97Var, d97 d97Var, int i, l97 l97Var2, ArrayList arrayList) {
        vnf vnfVar;
        j97 j97Var = this.g;
        if (j97Var != null) {
            j97Var.a();
            this.g = null;
        }
        j97 j97Var2 = new j97(pb5Var, l97Var, d97Var, i, l97Var2, arrayList);
        this.g = j97Var2;
        if (j97Var2.b != 3 || (vnfVar = this.f) == null) {
            j97Var2.b();
            return;
        }
        l97 l97Var3 = this.d;
        l97 l97Var4 = (l97) j97Var2.g;
        byte b = 1;
        vnf.c.b("Prepare transfer from Route(%s) to Route(%s)", l97Var3, l97Var4);
        rc1 rc1Var = new rc1();
        rc1Var.c = new zu9();
        tc1 tc1Var = new tc1(rc1Var);
        sc1 sc1Var = tc1Var.b;
        rc1Var.b = tc1Var;
        rc1Var.a = xmf.class;
        try {
            rc1Var.a = Boolean.valueOf(vnfVar.b.post(new cg1(vnfVar, l97Var3, l97Var4, rc1Var, (byte) 2)));
        } catch (Exception e) {
            sc1Var.l(e);
        }
        j97 j97Var3 = this.g;
        pb5 pb5Var2 = (pb5) ((WeakReference) j97Var3.j).get();
        if (pb5Var2 == null || pb5Var2.g != j97Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            j97Var3.a();
        } else {
            if (((tc1) j97Var3.k) != null) {
                dld.b("future is already set");
                return;
            }
            j97Var3.k = tc1Var;
            i97 i97Var = new i97(j97Var3, (byte) 0);
            mb5 mb5Var = pb5Var2.a;
            Objects.requireNonNull(mb5Var);
            sc1Var.b(i97Var, new ui2(mb5Var, b));
        }
    }

    public final void i(l97 l97Var, int i) {
        if (!this.j.contains(l97Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + l97Var);
        } else {
            if (!l97Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + l97Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                e97 c = l97Var.c();
                o77 o77Var = this.r;
                if (c == o77Var && this.d != l97Var) {
                    o77Var.s(l97Var.b);
                    return;
                }
            }
            j(l97Var, i);
        }
    }

    public final void j(l97 l97Var, int i) {
        xw4 xw4Var;
        if (this.d == l97Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            c97 c97Var = this.y;
            if (c97Var != null) {
                c97Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (xw4Var = l97Var.a.e) != null && xw4Var.c) {
            c97 c = l97Var.c().c(l97Var.b);
            if (c != null) {
                Executor k = te.k(this.h);
                bl3 bl3Var = this.E;
                synchronized (c.a) {
                    if (k == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (bl3Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = k;
                    c.c = bl3Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        h87 h87Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new a97(c, bl3Var, h87Var, arrayList2, (byte) 0));
                    }
                }
                this.x = l97Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + l97Var);
        }
        d97 d = l97Var.c().d(l97Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, l97Var, d, i, null, null);
            return;
        }
        this.d = l97Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(e38.k4, new he8(null, l97Var));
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
        j87 j87Var;
        int i;
        boolean z;
        int i2;
        ys4 ys4Var = new ys4();
        ej2 ej2Var = this.t;
        long j = 0;
        ej2Var.a = 0L;
        int i3 = 0;
        ej2Var.c = false;
        ej2Var.b = SystemClock.elapsedRealtime();
        ((Handler) ej2Var.d).removeCallbacks((lb5) ej2Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (ej2Var.c) {
                    long j3 = ej2Var.a;
                    if (j3 > j2) {
                        ((Handler) ej2Var.d).postDelayed((lb5) ej2Var.e, j3);
                    }
                }
                boolean z4 = ej2Var.c;
                this.B = i4;
                f97 g = z2 ? ys4Var.g() : f97.c;
                f97 g2 = ys4Var.g();
                if (f()) {
                    j87 j87Var2 = this.A;
                    if (j87Var2 != null) {
                        j87Var2.a();
                        if (j87Var2.b.equals(g2)) {
                        }
                    }
                    if (!g2.d() || z4) {
                        j87Var = new j87(g2, z4);
                        this.A = j87Var;
                    } else if (this.A != null) {
                        this.A = null;
                        j87Var = null;
                    }
                    this.r.h(j87Var);
                }
                j87 j87Var3 = this.z;
                if (j87Var3 != null) {
                    j87Var3.a();
                    if (j87Var3.b.equals(g) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!g.d() || z4) {
                    this.z = new j87(g, z4);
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
                    e97 e97Var = ((k97) obj).a;
                    if (e97Var != this.r) {
                        e97Var.h(this.z);
                    }
                }
                return;
            }
            n97 n97Var = (n97) ((WeakReference) arrayList.get(size)).get();
            if (n97Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = n97Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    h97 h97Var = (h97) arrayList3.get(i6);
                    f97 f97Var = h97Var.c;
                    if (f97Var == null) {
                        po6.j("selector must not be null");
                        return;
                    }
                    ys4Var.f(f97Var.c());
                    long j4 = j;
                    int i7 = (h97Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = h97Var.e;
                    if (i7 == 0) {
                        ej2Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = ej2Var.b;
                        if (j6 - j5 < 30000) {
                            ej2Var.a = Math.max(ej2Var.a, (j5 + 30000) - j6);
                            z = true;
                            ej2Var.c = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = h97Var.d;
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
                    i2 = h97Var.d;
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
        l97 l97Var = this.d;
        if (l97Var == null) {
            t63 t63Var = this.C;
            if (t63Var != null) {
                t63Var.i();
                return;
            }
            return;
        }
        int i = l97Var.p;
        m25 m25Var = this.n;
        m25Var.a = i;
        m25Var.b = l97Var.q;
        m25Var.c = (!l97Var.e() || n97.g()) ? l97Var.o : 0;
        m25Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            m25Var.e = o77.p(this.e);
        } else {
            m25Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((ob5) arrayList.get(0)).getClass();
            throw null;
        }
        t63 t63Var2 = this.C;
        if (t63Var2 != null) {
            l97 l97Var2 = this.d;
            l97 l97Var3 = this.v;
            if (l97Var3 == null) {
                dld.b("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (l97Var2 == l97Var3 || l97Var2 == this.w) {
                t63Var2.i();
                return;
            }
            int i2 = m25Var.c == 1 ? 2 : 0;
            int i3 = m25Var.b;
            int i4 = m25Var.a;
            String str = (String) m25Var.e;
            ta7 ta7Var = (ta7) t63Var2.b;
            if (ta7Var != null) {
                l54 l54Var = (l54) t63Var2.c;
                if (l54Var != null && i2 == 0 && i3 == 0) {
                    l54Var.c = i4;
                    bve.a(l54Var.b(), i4);
                } else {
                    l54 l54Var2 = new l54(t63Var2, i2, i3, i4, str);
                    t63Var2.c = l54Var2;
                    ((ga7) ta7Var.b).a.setPlaybackToRemote(l54Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((xw4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(k97 k97Var, xw4 xw4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        xw4 xw4Var2 = k97Var.e;
        ArrayList arrayList = k97Var.b;
        if (xw4Var2 != xw4Var) {
            k97Var.e = xw4Var;
            ArrayList arrayList2 = this.j;
            mb5 mb5Var = this.a;
            if (xw4Var != null) {
                List list = xw4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    h87 h87Var = (h87) list.get(i2);
                    if (h87Var != null && h87Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    h87 h87Var2 = (h87) it2.next();
                    if (h87Var2 == null || !h87Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + h87Var2);
                    } else {
                        String d = h87Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((l97) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            l97 l97Var = new l97(k97Var, d, b(k97Var, d), h87Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, l97Var);
                            arrayList2.add(l97Var);
                            if (h87Var2.c().isEmpty()) {
                                l97Var.i(h87Var2);
                                mb5Var.b(e38.f4, l97Var);
                            } else {
                                arrayList3.add(new he8(l97Var, h87Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + h87Var2);
                            } else {
                                l97 l97Var2 = (l97) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!h87Var2.c().isEmpty()) {
                                    arrayList4.add(new he8(l97Var2, h87Var2));
                                } else if (n(l97Var2, h87Var2) != 0 && l97Var2 == this.d) {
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
                    he8 he8Var = (he8) obj;
                    l97 l97Var3 = (l97) he8Var.a;
                    l97Var3.i((h87) he8Var.b);
                    mb5Var.b(e38.f4, l97Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    he8 he8Var2 = (he8) obj2;
                    l97 l97Var4 = (l97) he8Var2.a;
                    if (n(l97Var4, (h87) he8Var2.b) != 0 && l97Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    l97 l97Var5 = (l97) arrayList.get(size);
                    l97Var5.i(null);
                    arrayList2.remove(l97Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    mb5Var.b(e38.g4, (l97) arrayList.remove(size2));
                }
                mb5Var.b(515, k97Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + xw4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            mb5Var.b(515, k97Var);
        }
    }

    public final int n(l97 l97Var, h87 h87Var) {
        int i = l97Var.i(h87Var);
        if (i != 0) {
            int i2 = i & 1;
            mb5 mb5Var = this.a;
            if (i2 != 0) {
                mb5Var.b(e38.h4, l97Var);
            }
            if ((i & 2) != 0) {
                mb5Var.b(e38.i4, l97Var);
            }
            if ((i & 4) != 0) {
                mb5Var.b(e38.j4, l97Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        l97 l97Var = this.v;
        if (l97Var != null && !l97Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        l97 l97Var2 = this.v;
        fw8 fw8Var = this.s;
        ArrayList arrayList = this.j;
        if (l97Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                l97 l97Var3 = (l97) obj;
                if (l97Var3.c() == fw8Var && l97Var3.b.equals("DEFAULT_ROUTE") && l97Var3.f()) {
                    this.v = l97Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        l97 l97Var4 = this.w;
        if (l97Var4 != null && !l97Var4.f()) {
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
                l97 l97Var5 = (l97) obj2;
                if (l97Var5.c() == fw8Var && l97Var5.m("android.media.intent.category.LIVE_AUDIO") && !l97Var5.m("android.media.intent.category.LIVE_VIDEO") && l97Var5.f()) {
                    this.w = l97Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        l97 l97Var6 = this.d;
        if (l97Var6 == null || !l97Var6.g) {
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
