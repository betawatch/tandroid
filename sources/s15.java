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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class s15 {
    public static final /* synthetic */ int F = 0;
    public mx6 A;
    public int B;
    public cn3 C;
    public wz6 D;
    public final zh4 E;
    public final kf3 c;
    public oy6 d;
    public gy6 e;
    public dld f;
    public my6 g;
    public final Context h;
    public final mu4 n;
    public final yj3 o;
    public final boolean p;
    public final boolean q;
    public rw6 r;
    public final ui8 s;
    public final jf2 t;
    public sy6 u;
    public oy6 v;
    public oy6 w;
    public oy6 x;
    public fy6 y;
    public mx6 z;
    public final p15 a = new p15(this);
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
    public s15(Context context) {
        boolean z;
        hy6 hy6Var;
        kf3 kf3Var;
        mu4 mu4Var = new mu4();
        mu4Var.c = 0;
        mu4Var.d = 3;
        this.n = mu4Var;
        this.o = new yj3((Object) this, (byte) 8);
        this.E = new zh4((Object) this, (byte) 5);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = t27.b;
            Intent intent = new Intent(context, (Class<?>) t27.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = alb.b;
                Intent intent2 = new Intent(context, (Class<?>) alb.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new rw6(context, new bj4((Object) this, (byte) 4));
                ui8 qi8Var = i < 24 ? new qi8(context, this) : new ui8(context, this);
                this.s = qi8Var;
                qm4 qm4Var = new qm4(this, (byte) 20);
                jf2 jf2Var = new jf2();
                jf2Var.d = new Handler(Looper.getMainLooper());
                jf2Var.e = qm4Var;
                this.t = jf2Var;
                a(qi8Var, true);
                hy6Var = this.r;
                if (hy6Var != null) {
                    a(hy6Var, true);
                }
                kf3Var = new kf3(context, this);
                this.c = kf3Var;
                Handler handler = (Handler) kf3Var.d;
                if (kf3Var.a) {
                    kf3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) kf3Var.b).registerReceiver((ak) kf3Var.g, intentFilter, null, handler);
                    handler.post((wk7) kf3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = alb.b;
        Intent intent22 = new Intent(context, (Class<?>) alb.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new rw6(context, new bj4((Object) this, (byte) 4));
        if (i < 24) {
        }
        this.s = qi8Var;
        qm4 qm4Var2 = new qm4(this, (byte) 20);
        jf2 jf2Var2 = new jf2();
        jf2Var2.d = new Handler(Looper.getMainLooper());
        jf2Var2.e = qm4Var2;
        this.t = jf2Var2;
        a(qi8Var, true);
        hy6Var = this.r;
        if (hy6Var != null) {
        }
        kf3Var = new kf3(context, this);
        this.c = kf3Var;
        Handler handler2 = (Handler) kf3Var.d;
        if (kf3Var.a) {
        }
    }

    public final void a(hy6 hy6Var, boolean z) {
        if (d(hy6Var) == null) {
            ny6 ny6Var = new ny6(hy6Var, z);
            this.l.add(ny6Var);
            this.a.b(513, ny6Var);
            m(ny6Var, (ip4) hy6Var.n);
            qy6.b();
            hy6Var.f = this.o;
            hy6Var.h(this.z);
        }
    }

    public final String b(ny6 ny6Var, String str) {
        String flattenToShortString = ((ComponentName) ny6Var.d.b).flattenToShortString();
        boolean z = ny6Var.c;
        String q = z ? str : se4.q(flattenToShortString, ":", str);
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
                if (((oy6) arrayList.get(i)).c.equals(q)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", b00.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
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
                        if (((oy6) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new w08(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new w08(flattenToShortString, str), q);
        return q;
    }

    public final oy6 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oy6 oy6Var = (oy6) obj;
            if (oy6Var != this.v && oy6Var.c() == this.s && oy6Var.m("android.media.intent.category.LIVE_AUDIO") && !oy6Var.m("android.media.intent.category.LIVE_VIDEO") && oy6Var.f()) {
                return oy6Var;
            }
        }
        return this.v;
    }

    public final ny6 d(hy6 hy6Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ny6 ny6Var = (ny6) obj;
            if (ny6Var.a == hy6Var) {
                return ny6Var;
            }
        }
        return null;
    }

    public final oy6 e() {
        oy6 oy6Var = this.d;
        if (oy6Var != null) {
            return oy6Var;
        }
        llb.g("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        sy6 sy6Var = this.u;
        return sy6Var == null || sy6Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<oy6> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((oy6) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    gy6 gy6Var = (gy6) entry.getValue();
                    gy6Var.h(0);
                    gy6Var.d();
                    it2.remove();
                }
            }
            for (oy6 oy6Var : unmodifiableList) {
                if (!hashMap.containsKey(oy6Var.c)) {
                    gy6 e = oy6Var.c().e(oy6Var.b, this.d.b);
                    e.e();
                    hashMap.put(oy6Var.c, e);
                }
            }
        }
    }

    public final void h(s15 s15Var, oy6 oy6Var, gy6 gy6Var, int i, oy6 oy6Var2, ArrayList arrayList) {
        dld dldVar;
        my6 my6Var = this.g;
        if (my6Var != null) {
            my6Var.e();
            this.g = null;
        }
        my6 my6Var2 = new my6(s15Var, oy6Var, gy6Var, i, oy6Var2, arrayList);
        this.g = my6Var2;
        if (my6Var2.b != 3 || (dldVar = this.f) == null) {
            my6Var2.j();
            return;
        }
        oy6 oy6Var3 = this.d;
        oy6 oy6Var4 = (oy6) my6Var2.h;
        byte b = 2;
        dld.c.b("Prepare transfer from Route(%s) to Route(%s)", oy6Var3, oy6Var4);
        v91 v91Var = new v91();
        v91Var.c = new jh9();
        x91 x91Var = new x91(v91Var);
        w91 w91Var = x91Var.b;
        v91Var.b = x91Var;
        v91Var.a = ekd.class;
        try {
            v91Var.a = Boolean.valueOf(dldVar.b.post(new fd1(dldVar, oy6Var3, oy6Var4, v91Var, (byte) 1)));
        } catch (Exception e) {
            w91Var.l(e);
        }
        my6 my6Var3 = this.g;
        s15 s15Var2 = (s15) ((WeakReference) my6Var3.s).get();
        if (s15Var2 == null || s15Var2.g != my6Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            my6Var3.e();
        } else {
            if (((x91) my6Var3.w) != null) {
                llb.g("future is already set");
                return;
            }
            my6Var3.w = x91Var;
            ly6 ly6Var = new ly6(my6Var3, (byte) 0);
            p15 p15Var = s15Var2.a;
            Objects.requireNonNull(p15Var);
            w91Var.b(ly6Var, new ze2(p15Var, b));
        }
    }

    public final void i(oy6 oy6Var, int i) {
        if (!this.j.contains(oy6Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + oy6Var);
        } else {
            if (!oy6Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + oy6Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                hy6 c = oy6Var.c();
                rw6 rw6Var = this.r;
                if (c == rw6Var && this.d != oy6Var) {
                    rw6Var.s(oy6Var.b);
                    return;
                }
            }
            j(oy6Var, i);
        }
    }

    public final void j(oy6 oy6Var, int i) {
        ip4 ip4Var;
        if (this.d == oy6Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            fy6 fy6Var = this.y;
            if (fy6Var != null) {
                fy6Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (ip4Var = oy6Var.a.e) != null && ip4Var.c) {
            fy6 c = oy6Var.c().c(oy6Var.b);
            if (c != null) {
                Executor g = rr.g(this.h);
                zh4 zh4Var = this.E;
                synchronized (c.a) {
                    if (g == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (zh4Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = g;
                    c.c = zh4Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        kx6 kx6Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new dy6(c, zh4Var, kx6Var, arrayList2, (byte) 0));
                    }
                }
                this.x = oy6Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + oy6Var);
        }
        gy6 d = oy6Var.c().d(oy6Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, oy6Var, d, i, null, null);
            return;
        }
        this.d = oy6Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(lq7.k4, new w08(null, oy6Var));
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
        mx6 mx6Var;
        int i;
        boolean z;
        int i2;
        zh2 zh2Var = new zh2();
        jf2 jf2Var = this.t;
        long j = 0;
        jf2Var.a = 0L;
        int i3 = 0;
        jf2Var.c = false;
        jf2Var.b = SystemClock.elapsedRealtime();
        ((Handler) jf2Var.d).removeCallbacks((qm4) jf2Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (jf2Var.c) {
                    long j3 = jf2Var.a;
                    if (j3 > j2) {
                        ((Handler) jf2Var.d).postDelayed((qm4) jf2Var.e, j3);
                    }
                }
                boolean z4 = jf2Var.c;
                this.B = i4;
                iy6 b = z2 ? zh2Var.b() : iy6.c;
                iy6 b2 = zh2Var.b();
                if (f()) {
                    mx6 mx6Var2 = this.A;
                    if (mx6Var2 != null) {
                        mx6Var2.a();
                        if (mx6Var2.b.equals(b2)) {
                        }
                    }
                    if (!b2.d() || z4) {
                        mx6Var = new mx6(b2, z4);
                        this.A = mx6Var;
                    } else if (this.A != null) {
                        this.A = null;
                        mx6Var = null;
                    }
                    this.r.h(mx6Var);
                }
                mx6 mx6Var3 = this.z;
                if (mx6Var3 != null) {
                    mx6Var3.a();
                    if (mx6Var3.b.equals(b) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!b.d() || z4) {
                    this.z = new mx6(b, z4);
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
                    hy6 hy6Var = ((ny6) obj).a;
                    if (hy6Var != this.r) {
                        hy6Var.h(this.z);
                    }
                }
                return;
            }
            qy6 qy6Var = (qy6) ((WeakReference) arrayList.get(size)).get();
            if (qy6Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = qy6Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    ky6 ky6Var = (ky6) arrayList3.get(i6);
                    iy6 iy6Var = ky6Var.c;
                    if (iy6Var == null) {
                        wd6.i("selector must not be null");
                        return;
                    }
                    zh2Var.a(iy6Var.c());
                    long j4 = j;
                    int i7 = (ky6Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = ky6Var.e;
                    if (i7 == 0) {
                        jf2Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = jf2Var.b;
                        if (j6 - j5 < 30000) {
                            jf2Var.a = Math.max(jf2Var.a, (j5 + 30000) - j6);
                            z = true;
                            jf2Var.c = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = ky6Var.d;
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
                    i2 = ky6Var.d;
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
        oy6 oy6Var = this.d;
        if (oy6Var == null) {
            cn3 cn3Var = this.C;
            if (cn3Var != null) {
                cn3Var.o();
                return;
            }
            return;
        }
        int i = oy6Var.p;
        mu4 mu4Var = this.n;
        mu4Var.a = i;
        mu4Var.b = oy6Var.q;
        mu4Var.c = (!oy6Var.e() || qy6.g()) ? oy6Var.o : 0;
        mu4Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            mu4Var.e = rw6.p(this.e);
        } else {
            mu4Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((r15) arrayList.get(0)).getClass();
            throw null;
        }
        cn3 cn3Var2 = this.C;
        if (cn3Var2 != null) {
            oy6 oy6Var2 = this.d;
            oy6 oy6Var3 = this.v;
            if (oy6Var3 == null) {
                llb.g("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (oy6Var2 == oy6Var3 || oy6Var2 == this.w) {
                cn3Var2.o();
                return;
            }
            int i2 = mu4Var.c == 1 ? 2 : 0;
            int i3 = mu4Var.b;
            int i4 = mu4Var.a;
            String str = (String) mu4Var.e;
            wz6 wz6Var = (wz6) cn3Var2.b;
            if (wz6Var != null) {
                az3 az3Var = (az3) cn3Var2.c;
                if (az3Var != null && i2 == 0 && i3 == 0) {
                    az3Var.c = i4;
                    msc.a(az3Var.b(), i4);
                } else {
                    az3 az3Var2 = new az3(cn3Var2, i2, i3, i4, str);
                    cn3Var2.c = az3Var2;
                    ((jz6) wz6Var.b).a.setPlaybackToRemote(az3Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((ip4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(ny6 ny6Var, ip4 ip4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        ip4 ip4Var2 = ny6Var.e;
        ArrayList arrayList = ny6Var.b;
        if (ip4Var2 != ip4Var) {
            ny6Var.e = ip4Var;
            ArrayList arrayList2 = this.j;
            p15 p15Var = this.a;
            if (ip4Var != null) {
                List list = ip4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    kx6 kx6Var = (kx6) list.get(i2);
                    if (kx6Var != null && kx6Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    kx6 kx6Var2 = (kx6) it2.next();
                    if (kx6Var2 == null || !kx6Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + kx6Var2);
                    } else {
                        String d = kx6Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((oy6) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            oy6 oy6Var = new oy6(ny6Var, d, b(ny6Var, d), kx6Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, oy6Var);
                            arrayList2.add(oy6Var);
                            if (kx6Var2.c().isEmpty()) {
                                oy6Var.i(kx6Var2);
                                p15Var.b(lq7.f4, oy6Var);
                            } else {
                                arrayList3.add(new w08(oy6Var, kx6Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + kx6Var2);
                            } else {
                                oy6 oy6Var2 = (oy6) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!kx6Var2.c().isEmpty()) {
                                    arrayList4.add(new w08(oy6Var2, kx6Var2));
                                } else if (n(oy6Var2, kx6Var2) != 0 && oy6Var2 == this.d) {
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
                    w08 w08Var = (w08) obj;
                    oy6 oy6Var3 = (oy6) w08Var.a;
                    oy6Var3.i((kx6) w08Var.b);
                    p15Var.b(lq7.f4, oy6Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    w08 w08Var2 = (w08) obj2;
                    oy6 oy6Var4 = (oy6) w08Var2.a;
                    if (n(oy6Var4, (kx6) w08Var2.b) != 0 && oy6Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    oy6 oy6Var5 = (oy6) arrayList.get(size);
                    oy6Var5.i(null);
                    arrayList2.remove(oy6Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    p15Var.b(lq7.g4, (oy6) arrayList.remove(size2));
                }
                p15Var.b(515, ny6Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + ip4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            p15Var.b(515, ny6Var);
        }
    }

    public final int n(oy6 oy6Var, kx6 kx6Var) {
        int i = oy6Var.i(kx6Var);
        if (i != 0) {
            int i2 = i & 1;
            p15 p15Var = this.a;
            if (i2 != 0) {
                p15Var.b(lq7.h4, oy6Var);
            }
            if ((i & 2) != 0) {
                p15Var.b(lq7.i4, oy6Var);
            }
            if ((i & 4) != 0) {
                p15Var.b(lq7.j4, oy6Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        oy6 oy6Var = this.v;
        if (oy6Var != null && !oy6Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        oy6 oy6Var2 = this.v;
        ui8 ui8Var = this.s;
        ArrayList arrayList = this.j;
        if (oy6Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                oy6 oy6Var3 = (oy6) obj;
                if (oy6Var3.c() == ui8Var && oy6Var3.b.equals("DEFAULT_ROUTE") && oy6Var3.f()) {
                    this.v = oy6Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        oy6 oy6Var4 = this.w;
        if (oy6Var4 != null && !oy6Var4.f()) {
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
                oy6 oy6Var5 = (oy6) obj2;
                if (oy6Var5.c() == ui8Var && oy6Var5.m("android.media.intent.category.LIVE_AUDIO") && !oy6Var5.m("android.media.intent.category.LIVE_VIDEO") && oy6Var5.f()) {
                    this.w = oy6Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        oy6 oy6Var6 = this.d;
        if (oy6Var6 == null || !oy6Var6.g) {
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
