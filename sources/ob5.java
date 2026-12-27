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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ob5 {
    public static final /* synthetic */ int F = 0;
    public v77 A;
    public int B;
    public s63 C;
    public fa7 D;
    public final al3 E;
    public final el3 c;
    public x87 d;
    public p87 e;
    public gmf f;
    public v87 g;
    public final Context h;
    public final l25 n;
    public final qoh o;
    public final boolean p;
    public final boolean q;
    public a77 r;
    public final fv8 s;
    public final dj2 t;
    public b97 u;
    public x87 v;
    public x87 w;
    public x87 x;
    public o87 y;
    public v77 z;
    public final lb5 a = new lb5(this);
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
    public ob5(Context context) {
        boolean z;
        q87 q87Var;
        el3 el3Var;
        l25 l25Var = new l25();
        byte b = 0;
        l25Var.c = 0;
        l25Var.d = 3;
        this.n = l25Var;
        this.o = new qoh(this);
        this.E = new al3((Object) this, (byte) 8);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = cd7.b;
            Intent intent = new Intent(context, (Class<?>) cd7.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = a0c.b;
                Intent intent2 = new Intent(context, (Class<?>) a0c.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new a77(context, new yo4((Object) this, (byte) 5));
                fv8 bv8Var = i < 24 ? new bv8(context, this) : new fv8(context, this);
                this.s = bv8Var;
                kb5 kb5Var = new kb5(this, b);
                dj2 dj2Var = new dj2();
                dj2Var.d = new Handler(Looper.getMainLooper());
                dj2Var.e = kb5Var;
                this.t = dj2Var;
                a(bv8Var, true);
                q87Var = this.r;
                if (q87Var != null) {
                    a(q87Var, true);
                }
                el3Var = new el3(context, this);
                this.c = el3Var;
                Handler handler = (Handler) el3Var.d;
                if (el3Var.a) {
                    el3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) el3Var.b).registerReceiver((tl) el3Var.g, intentFilter, null, handler);
                    handler.post((mj7) el3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = a0c.b;
        Intent intent22 = new Intent(context, (Class<?>) a0c.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new a77(context, new yo4((Object) this, (byte) 5));
        if (i < 24) {
        }
        this.s = bv8Var;
        kb5 kb5Var2 = new kb5(this, b);
        dj2 dj2Var2 = new dj2();
        dj2Var2.d = new Handler(Looper.getMainLooper());
        dj2Var2.e = kb5Var2;
        this.t = dj2Var2;
        a(bv8Var, true);
        q87Var = this.r;
        if (q87Var != null) {
        }
        el3Var = new el3(context, this);
        this.c = el3Var;
        Handler handler2 = (Handler) el3Var.d;
        if (el3Var.a) {
        }
    }

    public final void a(q87 q87Var, boolean z) {
        if (d(q87Var) == null) {
            w87 w87Var = new w87(q87Var, z);
            this.l.add(w87Var);
            this.a.b(513, w87Var);
            m(w87Var, (ww4) q87Var.n);
            z87.b();
            q87Var.f = this.o;
            q87Var.h(this.z);
        }
    }

    public final String b(w87 w87Var, String str) {
        String flattenToShortString = ((ComponentName) w87Var.d.b).flattenToShortString();
        boolean z = w87Var.c;
        String r = z ? str : jl4.r(flattenToShortString, ":", str);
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
                if (((x87) arrayList.get(i)).c.equals(r)) {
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
                        if (((x87) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new hd8(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new hd8(flattenToShortString, str), r);
        return r;
    }

    public final x87 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            x87 x87Var = (x87) obj;
            if (x87Var != this.v && x87Var.c() == this.s && x87Var.m("android.media.intent.category.LIVE_AUDIO") && !x87Var.m("android.media.intent.category.LIVE_VIDEO") && x87Var.f()) {
                return x87Var;
            }
        }
        return this.v;
    }

    public final w87 d(q87 q87Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            w87 w87Var = (w87) obj;
            if (w87Var.a == q87Var) {
                return w87Var;
            }
        }
        return null;
    }

    public final x87 e() {
        x87 x87Var = this.d;
        if (x87Var != null) {
            return x87Var;
        }
        ujd.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        b97 b97Var = this.u;
        return b97Var == null || b97Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<x87> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((x87) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    p87 p87Var = (p87) entry.getValue();
                    p87Var.h(0);
                    p87Var.d();
                    it2.remove();
                }
            }
            for (x87 x87Var : unmodifiableList) {
                if (!hashMap.containsKey(x87Var.c)) {
                    p87 e = x87Var.c().e(x87Var.b, this.d.b);
                    e.e();
                    hashMap.put(x87Var.c, e);
                }
            }
        }
    }

    public final void h(ob5 ob5Var, x87 x87Var, p87 p87Var, int i, x87 x87Var2, ArrayList arrayList) {
        gmf gmfVar;
        v87 v87Var = this.g;
        if (v87Var != null) {
            v87Var.a();
            this.g = null;
        }
        v87 v87Var2 = new v87(ob5Var, x87Var, p87Var, i, x87Var2, arrayList);
        this.g = v87Var2;
        if (v87Var2.b != 3 || (gmfVar = this.f) == null) {
            v87Var2.b();
            return;
        }
        x87 x87Var3 = this.d;
        x87 x87Var4 = (x87) v87Var2.g;
        byte b = 1;
        gmf.c.b("Prepare transfer from Route(%s) to Route(%s)", x87Var3, x87Var4);
        qc1 qc1Var = new qc1();
        qc1Var.c = new au9();
        sc1 sc1Var = new sc1(qc1Var);
        rc1 rc1Var = sc1Var.b;
        qc1Var.b = sc1Var;
        qc1Var.a = ilf.class;
        try {
            qc1Var.a = Boolean.valueOf(gmfVar.b.post(new bg1(gmfVar, x87Var3, x87Var4, qc1Var, (byte) 2)));
        } catch (Exception e) {
            rc1Var.l(e);
        }
        v87 v87Var3 = this.g;
        ob5 ob5Var2 = (ob5) ((WeakReference) v87Var3.j).get();
        if (ob5Var2 == null || ob5Var2.g != v87Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            v87Var3.a();
        } else {
            if (((sc1) v87Var3.k) != null) {
                ujd.b("future is already set");
                return;
            }
            v87Var3.k = sc1Var;
            u87 u87Var = new u87(v87Var3, (byte) 0);
            lb5 lb5Var = ob5Var2.a;
            Objects.requireNonNull(lb5Var);
            rc1Var.b(u87Var, new ti2(lb5Var, b));
        }
    }

    public final void i(x87 x87Var, int i) {
        if (!this.j.contains(x87Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + x87Var);
        } else {
            if (!x87Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + x87Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                q87 c = x87Var.c();
                a77 a77Var = this.r;
                if (c == a77Var && this.d != x87Var) {
                    a77Var.s(x87Var.b);
                    return;
                }
            }
            j(x87Var, i);
        }
    }

    public final void j(x87 x87Var, int i) {
        ww4 ww4Var;
        if (this.d == x87Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            o87 o87Var = this.y;
            if (o87Var != null) {
                o87Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (ww4Var = x87Var.a.e) != null && ww4Var.c) {
            o87 c = x87Var.c().c(x87Var.b);
            if (c != null) {
                Executor k = te.k(this.h);
                al3 al3Var = this.E;
                synchronized (c.a) {
                    if (k == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (al3Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = k;
                    c.c = al3Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        t77 t77Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new m87(c, al3Var, t77Var, arrayList2, (byte) 0));
                    }
                }
                this.x = x87Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + x87Var);
        }
        p87 d = x87Var.c().d(x87Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, x87Var, d, i, null, null);
            return;
        }
        this.d = x87Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(q28.k4, new hd8(null, x87Var));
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
        v77 v77Var;
        int i;
        boolean z;
        int i2;
        xs4 xs4Var = new xs4();
        dj2 dj2Var = this.t;
        long j = 0;
        dj2Var.a = 0L;
        int i3 = 0;
        dj2Var.c = false;
        dj2Var.b = SystemClock.elapsedRealtime();
        ((Handler) dj2Var.d).removeCallbacks((kb5) dj2Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (dj2Var.c) {
                    long j3 = dj2Var.a;
                    if (j3 > j2) {
                        ((Handler) dj2Var.d).postDelayed((kb5) dj2Var.e, j3);
                    }
                }
                boolean z4 = dj2Var.c;
                this.B = i4;
                r87 g = z2 ? xs4Var.g() : r87.c;
                r87 g2 = xs4Var.g();
                if (f()) {
                    v77 v77Var2 = this.A;
                    if (v77Var2 != null) {
                        v77Var2.a();
                        if (v77Var2.b.equals(g2)) {
                        }
                    }
                    if (!g2.d() || z4) {
                        v77Var = new v77(g2, z4);
                        this.A = v77Var;
                    } else if (this.A != null) {
                        this.A = null;
                        v77Var = null;
                    }
                    this.r.h(v77Var);
                }
                v77 v77Var3 = this.z;
                if (v77Var3 != null) {
                    v77Var3.a();
                    if (v77Var3.b.equals(g) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!g.d() || z4) {
                    this.z = new v77(g, z4);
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
                    q87 q87Var = ((w87) obj).a;
                    if (q87Var != this.r) {
                        q87Var.h(this.z);
                    }
                }
                return;
            }
            z87 z87Var = (z87) ((WeakReference) arrayList.get(size)).get();
            if (z87Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = z87Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    t87 t87Var = (t87) arrayList3.get(i6);
                    r87 r87Var = t87Var.c;
                    if (r87Var == null) {
                        no6.j("selector must not be null");
                        return;
                    }
                    xs4Var.f(r87Var.c());
                    long j4 = j;
                    int i7 = (t87Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = t87Var.e;
                    if (i7 == 0) {
                        dj2Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = dj2Var.b;
                        if (j6 - j5 < 30000) {
                            dj2Var.a = Math.max(dj2Var.a, (j5 + 30000) - j6);
                            z = true;
                            dj2Var.c = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = t87Var.d;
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
                    i2 = t87Var.d;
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
        x87 x87Var = this.d;
        if (x87Var == null) {
            s63 s63Var = this.C;
            if (s63Var != null) {
                s63Var.i();
                return;
            }
            return;
        }
        int i = x87Var.p;
        l25 l25Var = this.n;
        l25Var.a = i;
        l25Var.b = x87Var.q;
        l25Var.c = (!x87Var.e() || z87.g()) ? x87Var.o : 0;
        l25Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            l25Var.e = a77.p(this.e);
        } else {
            l25Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((nb5) arrayList.get(0)).getClass();
            throw null;
        }
        s63 s63Var2 = this.C;
        if (s63Var2 != null) {
            x87 x87Var2 = this.d;
            x87 x87Var3 = this.v;
            if (x87Var3 == null) {
                ujd.b("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (x87Var2 == x87Var3 || x87Var2 == this.w) {
                s63Var2.i();
                return;
            }
            int i2 = l25Var.c == 1 ? 2 : 0;
            int i3 = l25Var.b;
            int i4 = l25Var.a;
            String str = (String) l25Var.e;
            fa7 fa7Var = (fa7) s63Var2.b;
            if (fa7Var != null) {
                k54 k54Var = (k54) s63Var2.c;
                if (k54Var != null && i2 == 0 && i3 == 0) {
                    k54Var.c = i4;
                    nte.a(k54Var.b(), i4);
                } else {
                    k54 k54Var2 = new k54(s63Var2, i2, i3, i4, str);
                    s63Var2.c = k54Var2;
                    ((s97) fa7Var.b).a.setPlaybackToRemote(k54Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((ww4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(w87 w87Var, ww4 ww4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        ww4 ww4Var2 = w87Var.e;
        ArrayList arrayList = w87Var.b;
        if (ww4Var2 != ww4Var) {
            w87Var.e = ww4Var;
            ArrayList arrayList2 = this.j;
            lb5 lb5Var = this.a;
            if (ww4Var != null) {
                List list = ww4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    t77 t77Var = (t77) list.get(i2);
                    if (t77Var != null && t77Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    t77 t77Var2 = (t77) it2.next();
                    if (t77Var2 == null || !t77Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + t77Var2);
                    } else {
                        String d = t77Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((x87) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            x87 x87Var = new x87(w87Var, d, b(w87Var, d), t77Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, x87Var);
                            arrayList2.add(x87Var);
                            if (t77Var2.c().isEmpty()) {
                                x87Var.i(t77Var2);
                                lb5Var.b(q28.f4, x87Var);
                            } else {
                                arrayList3.add(new hd8(x87Var, t77Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + t77Var2);
                            } else {
                                x87 x87Var2 = (x87) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!t77Var2.c().isEmpty()) {
                                    arrayList4.add(new hd8(x87Var2, t77Var2));
                                } else if (n(x87Var2, t77Var2) != 0 && x87Var2 == this.d) {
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
                    hd8 hd8Var = (hd8) obj;
                    x87 x87Var3 = (x87) hd8Var.a;
                    x87Var3.i((t77) hd8Var.b);
                    lb5Var.b(q28.f4, x87Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    hd8 hd8Var2 = (hd8) obj2;
                    x87 x87Var4 = (x87) hd8Var2.a;
                    if (n(x87Var4, (t77) hd8Var2.b) != 0 && x87Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    x87 x87Var5 = (x87) arrayList.get(size);
                    x87Var5.i(null);
                    arrayList2.remove(x87Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    lb5Var.b(q28.g4, (x87) arrayList.remove(size2));
                }
                lb5Var.b(515, w87Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + ww4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            lb5Var.b(515, w87Var);
        }
    }

    public final int n(x87 x87Var, t77 t77Var) {
        int i = x87Var.i(t77Var);
        if (i != 0) {
            int i2 = i & 1;
            lb5 lb5Var = this.a;
            if (i2 != 0) {
                lb5Var.b(q28.h4, x87Var);
            }
            if ((i & 2) != 0) {
                lb5Var.b(q28.i4, x87Var);
            }
            if ((i & 4) != 0) {
                lb5Var.b(q28.j4, x87Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        x87 x87Var = this.v;
        if (x87Var != null && !x87Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        x87 x87Var2 = this.v;
        fv8 fv8Var = this.s;
        ArrayList arrayList = this.j;
        if (x87Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                x87 x87Var3 = (x87) obj;
                if (x87Var3.c() == fv8Var && x87Var3.b.equals("DEFAULT_ROUTE") && x87Var3.f()) {
                    this.v = x87Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        x87 x87Var4 = this.w;
        if (x87Var4 != null && !x87Var4.f()) {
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
                x87 x87Var5 = (x87) obj2;
                if (x87Var5.c() == fv8Var && x87Var5.m("android.media.intent.category.LIVE_AUDIO") && !x87Var5.m("android.media.intent.category.LIVE_VIDEO") && x87Var5.f()) {
                    this.w = x87Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        x87 x87Var6 = this.d;
        if (x87Var6 == null || !x87Var6.g) {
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
