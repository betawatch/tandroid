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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class sb5 {
    public static final /* synthetic */ int F = 0;
    public b87 A;
    public int B;
    public z63 C;
    public ma7 D;
    public final ci3 E;
    public final kl3 c;
    public e97 d;
    public v87 e;
    public f3e f;
    public c97 g;
    public final Context h;
    public final q25 n;
    public final jo4 o;
    public final boolean p;
    public final boolean q;
    public g77 r;
    public final kv8 s;
    public final lj2 t;
    public i97 u;
    public e97 v;
    public e97 w;
    public e97 x;
    public u87 y;
    public b87 z;
    public final pb5 a = new pb5(this);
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
    /* JADX WARN: Removed duplicated region for block: B:15:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sb5(Context context) {
        boolean z;
        w87 w87Var;
        kl3 kl3Var;
        q25 q25Var = new q25();
        q25Var.c = 0;
        q25Var.d = 3;
        this.n = q25Var;
        this.o = new jo4((Object) this, (byte) 7);
        this.E = new ci3(this);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = jd7.b;
            Intent intent = new Intent(context, (Class<?>) jd7.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = h0c.b;
                Intent intent2 = new Intent(context, (Class<?>) h0c.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new g77(context, new sp4((Object) this, (byte) 6));
                kv8 gv8Var = i < 24 ? new gv8(context, this) : new kv8(context, this);
                this.s = gv8Var;
                w85 w85Var = new w85(this, (byte) 2);
                lj2 lj2Var = new lj2();
                lj2Var.d = new Handler(Looper.getMainLooper());
                lj2Var.e = w85Var;
                this.t = lj2Var;
                a(gv8Var, true);
                w87Var = this.r;
                if (w87Var != null) {
                    a(w87Var, true);
                }
                kl3Var = new kl3(context, this);
                this.c = kl3Var;
                Handler handler = (Handler) kl3Var.d;
                if (kl3Var.a) {
                    kl3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) kl3Var.b).registerReceiver((vl) kl3Var.g, intentFilter, null, handler);
                    handler.post((vj7) kl3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = h0c.b;
        Intent intent22 = new Intent(context, (Class<?>) h0c.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new g77(context, new sp4((Object) this, (byte) 6));
        if (i < 24) {
        }
        this.s = gv8Var;
        w85 w85Var2 = new w85(this, (byte) 2);
        lj2 lj2Var2 = new lj2();
        lj2Var2.d = new Handler(Looper.getMainLooper());
        lj2Var2.e = w85Var2;
        this.t = lj2Var2;
        a(gv8Var, true);
        w87Var = this.r;
        if (w87Var != null) {
        }
        kl3Var = new kl3(context, this);
        this.c = kl3Var;
        Handler handler2 = (Handler) kl3Var.d;
        if (kl3Var.a) {
        }
    }

    public final void a(w87 w87Var, boolean z) {
        if (d(w87Var) == null) {
            d97 d97Var = new d97(w87Var, z);
            this.l.add(d97Var);
            this.a.b(513, d97Var);
            m(d97Var, (bx4) w87Var.n);
            g97.b();
            w87Var.f = this.o;
            w87Var.h(this.z);
        }
    }

    public final String b(d97 d97Var, String str) {
        String flattenToShortString = ((ComponentName) d97Var.d.b).flattenToShortString();
        boolean z = d97Var.c;
        String r = z ? str : pl4.r(flattenToShortString, ":", str);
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
                if (((e97) arrayList.get(i)).c.equals(r)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", y50.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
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
                        if (((e97) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new md8(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new md8(flattenToShortString, str), r);
        return r;
    }

    public final e97 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e97 e97Var = (e97) obj;
            if (e97Var != this.v && e97Var.c() == this.s && e97Var.m("android.media.intent.category.LIVE_AUDIO") && !e97Var.m("android.media.intent.category.LIVE_VIDEO") && e97Var.f()) {
                return e97Var;
            }
        }
        return this.v;
    }

    public final d97 d(w87 w87Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            d97 d97Var = (d97) obj;
            if (d97Var.a == w87Var) {
                return d97Var;
            }
        }
        return null;
    }

    public final e97 e() {
        e97 e97Var = this.d;
        if (e97Var != null) {
            return e97Var;
        }
        qac.g("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        i97 i97Var = this.u;
        return i97Var == null || i97Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<e97> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((e97) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    v87 v87Var = (v87) entry.getValue();
                    v87Var.h(0);
                    v87Var.d();
                    it2.remove();
                }
            }
            for (e97 e97Var : unmodifiableList) {
                if (!hashMap.containsKey(e97Var.c)) {
                    v87 e = e97Var.c().e(e97Var.b, this.d.b);
                    e.e();
                    hashMap.put(e97Var.c, e);
                }
            }
        }
    }

    public final void h(sb5 sb5Var, e97 e97Var, v87 v87Var, int i, e97 e97Var2, ArrayList arrayList) {
        f3e f3eVar;
        c97 c97Var = this.g;
        if (c97Var != null) {
            c97Var.a();
            this.g = null;
        }
        c97 c97Var2 = new c97(sb5Var, e97Var, v87Var, i, e97Var2, arrayList);
        this.g = c97Var2;
        if (c97Var2.b != 3 || (f3eVar = this.f) == null) {
            c97Var2.b();
            return;
        }
        e97 e97Var3 = this.d;
        e97 e97Var4 = (e97) c97Var2.g;
        byte b = 1;
        f3e.c.b("Prepare transfer from Route(%s) to Route(%s)", e97Var3, e97Var4);
        vc1 vc1Var = new vc1();
        vc1Var.c = new eu9();
        xc1 xc1Var = new xc1(vc1Var);
        wc1 wc1Var = xc1Var.b;
        vc1Var.b = xc1Var;
        vc1Var.a = h2e.class;
        try {
            vc1Var.a = Boolean.valueOf(f3eVar.b.post(new gg1(f3eVar, e97Var3, e97Var4, vc1Var, (byte) 2)));
        } catch (Exception e) {
            wc1Var.l(e);
        }
        c97 c97Var3 = this.g;
        sb5 sb5Var2 = (sb5) ((WeakReference) c97Var3.j).get();
        if (sb5Var2 == null || sb5Var2.g != c97Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            c97Var3.a();
        } else {
            if (((xc1) c97Var3.k) != null) {
                qac.g("future is already set");
                return;
            }
            c97Var3.k = xc1Var;
            b97 b97Var = new b97(c97Var3, (byte) 0);
            pb5 pb5Var = sb5Var2.a;
            Objects.requireNonNull(pb5Var);
            wc1Var.b(b97Var, new bj2(pb5Var, b));
        }
    }

    public final void i(e97 e97Var, int i) {
        if (!this.j.contains(e97Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + e97Var);
        } else {
            if (!e97Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + e97Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                w87 c = e97Var.c();
                g77 g77Var = this.r;
                if (c == g77Var && this.d != e97Var) {
                    g77Var.s(e97Var.b);
                    return;
                }
            }
            j(e97Var, i);
        }
    }

    public final void j(e97 e97Var, int i) {
        bx4 bx4Var;
        if (this.d == e97Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            u87 u87Var = this.y;
            if (u87Var != null) {
                u87Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (bx4Var = e97Var.a.e) != null && bx4Var.c) {
            u87 c = e97Var.c().c(e97Var.b);
            if (c != null) {
                Executor k = ue.k(this.h);
                ci3 ci3Var = this.E;
                synchronized (c.a) {
                    if (k == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (ci3Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = k;
                    c.c = ci3Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        z77 z77Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new s87(c, ci3Var, z77Var, arrayList2, (byte) 0));
                    }
                }
                this.x = e97Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + e97Var);
        }
        v87 d = e97Var.c().d(e97Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, e97Var, d, i, null, null);
            return;
        }
        this.d = e97Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(v28.k4, new md8(null, e97Var));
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
        b87 b87Var;
        int i;
        boolean z;
        int i2;
        x87 x87Var = new x87();
        lj2 lj2Var = this.t;
        long j = 0;
        lj2Var.a = 0L;
        int i3 = 0;
        lj2Var.c = false;
        lj2Var.b = SystemClock.elapsedRealtime();
        ((Handler) lj2Var.d).removeCallbacks((w85) lj2Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (lj2Var.c) {
                    long j3 = lj2Var.a;
                    if (j3 > j2) {
                        ((Handler) lj2Var.d).postDelayed((w85) lj2Var.e, j3);
                    }
                }
                boolean z4 = lj2Var.c;
                this.B = i4;
                y87 g = z2 ? x87Var.g() : y87.c;
                y87 g2 = x87Var.g();
                if (f()) {
                    b87 b87Var2 = this.A;
                    if (b87Var2 != null) {
                        b87Var2.a();
                        if (b87Var2.b.equals(g2)) {
                        }
                    }
                    if (!g2.d() || z4) {
                        b87Var = new b87(g2, z4);
                        this.A = b87Var;
                    } else if (this.A != null) {
                        this.A = null;
                        b87Var = null;
                    }
                    this.r.h(b87Var);
                }
                b87 b87Var3 = this.z;
                if (b87Var3 != null) {
                    b87Var3.a();
                    if (b87Var3.b.equals(g) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!g.d() || z4) {
                    this.z = new b87(g, z4);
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
                    w87 w87Var = ((d97) obj).a;
                    if (w87Var != this.r) {
                        w87Var.h(this.z);
                    }
                }
                return;
            }
            g97 g97Var = (g97) ((WeakReference) arrayList.get(size)).get();
            if (g97Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = g97Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    a97 a97Var = (a97) arrayList3.get(i6);
                    y87 y87Var = a97Var.c;
                    if (y87Var == null) {
                        to6.k("selector must not be null");
                        return;
                    }
                    x87Var.f(y87Var.c());
                    long j4 = j;
                    int i7 = (a97Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = a97Var.e;
                    if (i7 == 0) {
                        lj2Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = lj2Var.b;
                        if (j6 - j5 < 30000) {
                            lj2Var.a = Math.max(lj2Var.a, (j5 + 30000) - j6);
                            z = true;
                            lj2Var.c = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = a97Var.d;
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
                    i2 = a97Var.d;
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
        e97 e97Var = this.d;
        if (e97Var == null) {
            z63 z63Var = this.C;
            if (z63Var != null) {
                z63Var.i();
                return;
            }
            return;
        }
        int i = e97Var.p;
        q25 q25Var = this.n;
        q25Var.a = i;
        q25Var.b = e97Var.q;
        q25Var.c = (!e97Var.e() || g97.g()) ? e97Var.o : 0;
        q25Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            q25Var.e = g77.p(this.e);
        } else {
            q25Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((rb5) arrayList.get(0)).getClass();
            throw null;
        }
        z63 z63Var2 = this.C;
        if (z63Var2 != null) {
            e97 e97Var2 = this.d;
            e97 e97Var3 = this.v;
            if (e97Var3 == null) {
                qac.g("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (e97Var2 == e97Var3 || e97Var2 == this.w) {
                z63Var2.i();
                return;
            }
            int i2 = q25Var.c == 1 ? 2 : 0;
            int i3 = q25Var.b;
            int i4 = q25Var.a;
            String str = (String) q25Var.e;
            ma7 ma7Var = (ma7) z63Var2.b;
            if (ma7Var != null) {
                p54 p54Var = (p54) z63Var2.c;
                if (p54Var != null && i2 == 0 && i3 == 0) {
                    p54Var.c = i4;
                    kad.a(p54Var.b(), i4);
                } else {
                    p54 p54Var2 = new p54(z63Var2, i2, i3, i4, str);
                    z63Var2.c = p54Var2;
                    ((z97) ma7Var.b).a.setPlaybackToRemote(p54Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((bx4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(d97 d97Var, bx4 bx4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        bx4 bx4Var2 = d97Var.e;
        ArrayList arrayList = d97Var.b;
        if (bx4Var2 != bx4Var) {
            d97Var.e = bx4Var;
            ArrayList arrayList2 = this.j;
            pb5 pb5Var = this.a;
            if (bx4Var != null) {
                List list = bx4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    z77 z77Var = (z77) list.get(i2);
                    if (z77Var != null && z77Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    z77 z77Var2 = (z77) it2.next();
                    if (z77Var2 == null || !z77Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + z77Var2);
                    } else {
                        String d = z77Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((e97) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            e97 e97Var = new e97(d97Var, d, b(d97Var, d), z77Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, e97Var);
                            arrayList2.add(e97Var);
                            if (z77Var2.c().isEmpty()) {
                                e97Var.i(z77Var2);
                                pb5Var.b(v28.f4, e97Var);
                            } else {
                                arrayList3.add(new md8(e97Var, z77Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + z77Var2);
                            } else {
                                e97 e97Var2 = (e97) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!z77Var2.c().isEmpty()) {
                                    arrayList4.add(new md8(e97Var2, z77Var2));
                                } else if (n(e97Var2, z77Var2) != 0 && e97Var2 == this.d) {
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
                    md8 md8Var = (md8) obj;
                    e97 e97Var3 = (e97) md8Var.a;
                    e97Var3.i((z77) md8Var.b);
                    pb5Var.b(v28.f4, e97Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    md8 md8Var2 = (md8) obj2;
                    e97 e97Var4 = (e97) md8Var2.a;
                    if (n(e97Var4, (z77) md8Var2.b) != 0 && e97Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    e97 e97Var5 = (e97) arrayList.get(size);
                    e97Var5.i(null);
                    arrayList2.remove(e97Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    pb5Var.b(v28.g4, (e97) arrayList.remove(size2));
                }
                pb5Var.b(515, d97Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + bx4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            pb5Var.b(515, d97Var);
        }
    }

    public final int n(e97 e97Var, z77 z77Var) {
        int i = e97Var.i(z77Var);
        if (i != 0) {
            int i2 = i & 1;
            pb5 pb5Var = this.a;
            if (i2 != 0) {
                pb5Var.b(v28.h4, e97Var);
            }
            if ((i & 2) != 0) {
                pb5Var.b(v28.i4, e97Var);
            }
            if ((i & 4) != 0) {
                pb5Var.b(v28.j4, e97Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        e97 e97Var = this.v;
        if (e97Var != null && !e97Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        e97 e97Var2 = this.v;
        kv8 kv8Var = this.s;
        ArrayList arrayList = this.j;
        if (e97Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                e97 e97Var3 = (e97) obj;
                if (e97Var3.c() == kv8Var && e97Var3.b.equals("DEFAULT_ROUTE") && e97Var3.f()) {
                    this.v = e97Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        e97 e97Var4 = this.w;
        if (e97Var4 != null && !e97Var4.f()) {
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
                e97 e97Var5 = (e97) obj2;
                if (e97Var5.c() == kv8Var && e97Var5.m("android.media.intent.category.LIVE_AUDIO") && !e97Var5.m("android.media.intent.category.LIVE_VIDEO") && e97Var5.f()) {
                    this.w = e97Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        e97 e97Var6 = this.d;
        if (e97Var6 == null || !e97Var6.g) {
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
