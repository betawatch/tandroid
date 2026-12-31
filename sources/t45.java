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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class t45 {
    public static final /* synthetic */ int F = 0;
    public vy6 A;
    public int B;
    public oh2 C;
    public f17 D;
    public final b93 E;
    public final rg3 c;
    public xz6 d;
    public pz6 e;
    public mpg f;
    public vz6 g;
    public final Context h;
    public final xv4 n;
    public final bn3 o;
    public final boolean p;
    public final boolean q;
    public by6 r;
    public final tk8 s;
    public final ff2 t;
    public b07 u;
    public xz6 v;
    public xz6 w;
    public xz6 x;
    public oz6 y;
    public vy6 z;
    public final q45 a = new q45(this);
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
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t45(Context context) {
        boolean z;
        qz6 qz6Var;
        rg3 rg3Var;
        xv4 xv4Var = new xv4();
        xv4Var.c = 0;
        xv4Var.d = 3;
        this.n = xv4Var;
        this.o = new bn3((Object) this, (byte) 8);
        this.E = new b93(this);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = d47.b;
            Intent intent = new Intent(context, (Class<?>) d47.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = fkb.b;
                Intent intent2 = new Intent(context, (Class<?>) fkb.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new by6(context, new ej4(this, (byte) 5));
                tk8 pk8Var = i < 24 ? new pk8(context, this) : new tk8(context, this);
                this.s = pk8Var;
                lj4 lj4Var = new lj4(this, (byte) 29);
                ff2 ff2Var = new ff2();
                ff2Var.d = new Handler(Looper.getMainLooper());
                ff2Var.e = lj4Var;
                this.t = ff2Var;
                a(pk8Var, true);
                qz6Var = this.r;
                if (qz6Var != null) {
                    a(qz6Var, true);
                }
                rg3Var = new rg3(context, this);
                this.c = rg3Var;
                Handler handler = (Handler) rg3Var.d;
                if (rg3Var.a) {
                    rg3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) rg3Var.b).registerReceiver((il) rg3Var.g, intentFilter, null, handler);
                    handler.post((js6) rg3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = fkb.b;
        Intent intent22 = new Intent(context, (Class<?>) fkb.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new by6(context, new ej4(this, (byte) 5));
        if (i < 24) {
        }
        this.s = pk8Var;
        lj4 lj4Var2 = new lj4(this, (byte) 29);
        ff2 ff2Var2 = new ff2();
        ff2Var2.d = new Handler(Looper.getMainLooper());
        ff2Var2.e = lj4Var2;
        this.t = ff2Var2;
        a(pk8Var, true);
        qz6Var = this.r;
        if (qz6Var != null) {
        }
        rg3Var = new rg3(context, this);
        this.c = rg3Var;
        Handler handler2 = (Handler) rg3Var.d;
        if (rg3Var.a) {
        }
    }

    public final void a(qz6 qz6Var, boolean z) {
        if (d(qz6Var) == null) {
            wz6 wz6Var = new wz6(qz6Var, z);
            this.l.add(wz6Var);
            this.a.b(513, wz6Var);
            m(wz6Var, (lq4) qz6Var.n);
            zz6.b();
            qz6Var.f = this.o;
            qz6Var.h(this.z);
        }
    }

    public final String b(wz6 wz6Var, String str) {
        String flattenToShortString = ((ComponentName) wz6Var.d.b).flattenToShortString();
        boolean z = wz6Var.c;
        String s = z ? str : of4.s(flattenToShortString, ":", str);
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
                if (((xz6) arrayList.get(i)).c.equals(s)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", c50.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = s + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            i3 = -1;
                            break;
                        }
                        if (((xz6) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new v38(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new v38(flattenToShortString, str), s);
        return s;
    }

    public final xz6 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xz6 xz6Var = (xz6) obj;
            if (xz6Var != this.v && xz6Var.c() == this.s && xz6Var.m("android.media.intent.category.LIVE_AUDIO") && !xz6Var.m("android.media.intent.category.LIVE_VIDEO") && xz6Var.f()) {
                return xz6Var;
            }
        }
        return this.v;
    }

    public final wz6 d(qz6 qz6Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wz6 wz6Var = (wz6) obj;
            if (wz6Var.a == qz6Var) {
                return wz6Var;
            }
        }
        return null;
    }

    public final xz6 e() {
        xz6 xz6Var = this.d;
        if (xz6Var != null) {
            return xz6Var;
        }
        une.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        b07 b07Var = this.u;
        return b07Var == null || b07Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<xz6> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((xz6) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    pz6 pz6Var = (pz6) entry.getValue();
                    pz6Var.h(0);
                    pz6Var.d();
                    it2.remove();
                }
            }
            for (xz6 xz6Var : unmodifiableList) {
                if (!hashMap.containsKey(xz6Var.c)) {
                    pz6 e = xz6Var.c().e(xz6Var.b, this.d.b);
                    e.e();
                    hashMap.put(xz6Var.c, e);
                }
            }
        }
    }

    public final void h(t45 t45Var, xz6 xz6Var, pz6 pz6Var, int i, xz6 xz6Var2, ArrayList arrayList) {
        mpg mpgVar;
        vz6 vz6Var = this.g;
        if (vz6Var != null) {
            vz6Var.a();
            this.g = null;
        }
        vz6 vz6Var2 = new vz6(t45Var, xz6Var, pz6Var, i, xz6Var2, arrayList);
        this.g = vz6Var2;
        if (vz6Var2.b != 3 || (mpgVar = this.f) == null) {
            vz6Var2.b();
            return;
        }
        xz6 xz6Var3 = this.d;
        xz6 xz6Var4 = (xz6) vz6Var2.g;
        byte b = 1;
        mpg.c.b("Prepare transfer from Route(%s) to Route(%s)", xz6Var3, xz6Var4);
        va1 va1Var = new va1();
        va1Var.c = new zh9();
        xa1 xa1Var = new xa1(va1Var);
        wa1 wa1Var = xa1Var.b;
        va1Var.b = xa1Var;
        va1Var.a = oog.class;
        try {
            va1Var.a = Boolean.valueOf(mpgVar.b.post(new fe1(mpgVar, xz6Var3, xz6Var4, va1Var, (byte) 2)));
        } catch (Exception e) {
            wa1Var.l(e);
        }
        vz6 vz6Var3 = this.g;
        t45 t45Var2 = (t45) ((WeakReference) vz6Var3.j).get();
        if (t45Var2 == null || t45Var2.g != vz6Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            vz6Var3.a();
        } else {
            if (((xa1) vz6Var3.k) != null) {
                une.b("future is already set");
                return;
            }
            vz6Var3.k = xa1Var;
            uz6 uz6Var = new uz6(vz6Var3, (byte) 0);
            q45 q45Var = t45Var2.a;
            Objects.requireNonNull(q45Var);
            wa1Var.b(uz6Var, new xe2(q45Var, b));
        }
    }

    public final void i(xz6 xz6Var, int i) {
        if (!this.j.contains(xz6Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + xz6Var);
        } else {
            if (!xz6Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + xz6Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                qz6 c = xz6Var.c();
                by6 by6Var = this.r;
                if (c == by6Var && this.d != xz6Var) {
                    by6Var.s(xz6Var.b);
                    return;
                }
            }
            j(xz6Var, i);
        }
    }

    public final void j(xz6 xz6Var, int i) {
        lq4 lq4Var;
        if (this.d == xz6Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            oz6 oz6Var = this.y;
            if (oz6Var != null) {
                oz6Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (lq4Var = xz6Var.a.e) != null && lq4Var.c) {
            oz6 c = xz6Var.c().c(xz6Var.b);
            if (c != null) {
                Executor k = re.k(this.h);
                b93 b93Var = this.E;
                synchronized (c.a) {
                    if (k == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (b93Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = k;
                    c.c = b93Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        ty6 ty6Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new mz6(c, b93Var, ty6Var, arrayList2, (byte) 0));
                    }
                }
                this.x = xz6Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + xz6Var);
        }
        pz6 d = xz6Var.c().d(xz6Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, xz6Var, d, i, null, null);
            return;
        }
        this.d = xz6Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(ws7.k4, new v38(null, xz6Var));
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
        vy6 vy6Var;
        int i;
        boolean z;
        int i2;
        wc4 wc4Var = new wc4();
        ff2 ff2Var = this.t;
        long j = 0;
        ff2Var.a = 0L;
        int i3 = 0;
        ff2Var.c = false;
        ff2Var.b = SystemClock.elapsedRealtime();
        ((Handler) ff2Var.d).removeCallbacks((lj4) ff2Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (ff2Var.c) {
                    long j3 = ff2Var.a;
                    if (j3 > j2) {
                        ((Handler) ff2Var.d).postDelayed((lj4) ff2Var.e, j3);
                    }
                }
                boolean z4 = ff2Var.c;
                this.B = i4;
                rz6 b = z2 ? wc4Var.b() : rz6.c;
                rz6 b2 = wc4Var.b();
                if (f()) {
                    vy6 vy6Var2 = this.A;
                    if (vy6Var2 != null) {
                        vy6Var2.a();
                        if (vy6Var2.b.equals(b2)) {
                        }
                    }
                    if (!b2.d() || z4) {
                        vy6Var = new vy6(b2, z4);
                        this.A = vy6Var;
                    } else if (this.A != null) {
                        this.A = null;
                        vy6Var = null;
                    }
                    this.r.h(vy6Var);
                }
                vy6 vy6Var3 = this.z;
                if (vy6Var3 != null) {
                    vy6Var3.a();
                    if (vy6Var3.b.equals(b) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!b.d() || z4) {
                    this.z = new vy6(b, z4);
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
                    qz6 qz6Var = ((wz6) obj).a;
                    if (qz6Var != this.r) {
                        qz6Var.h(this.z);
                    }
                }
                return;
            }
            zz6 zz6Var = (zz6) ((WeakReference) arrayList.get(size)).get();
            if (zz6Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = zz6Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    tz6 tz6Var = (tz6) arrayList3.get(i6);
                    rz6 rz6Var = tz6Var.c;
                    if (rz6Var == null) {
                        qf6.j("selector must not be null");
                        return;
                    }
                    wc4Var.a(rz6Var.c());
                    long j4 = j;
                    int i7 = (tz6Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = tz6Var.e;
                    if (i7 == 0) {
                        ff2Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = ff2Var.b;
                        if (j6 - j5 < 30000) {
                            ff2Var.a = Math.max(ff2Var.a, (j5 + 30000) - j6);
                            z = true;
                            ff2Var.c = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = tz6Var.d;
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
                    i2 = tz6Var.d;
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
        xz6 xz6Var = this.d;
        if (xz6Var == null) {
            oh2 oh2Var = this.C;
            if (oh2Var != null) {
                oh2Var.i();
                return;
            }
            return;
        }
        int i = xz6Var.p;
        xv4 xv4Var = this.n;
        xv4Var.a = i;
        xv4Var.b = xz6Var.q;
        xv4Var.c = (!xz6Var.e() || zz6.g()) ? xz6Var.o : 0;
        xv4Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            xv4Var.e = by6.p(this.e);
        } else {
            xv4Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((s45) arrayList.get(0)).getClass();
            throw null;
        }
        oh2 oh2Var2 = this.C;
        if (oh2Var2 != null) {
            xz6 xz6Var2 = this.d;
            xz6 xz6Var3 = this.v;
            if (xz6Var3 == null) {
                une.b("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (xz6Var2 == xz6Var3 || xz6Var2 == this.w) {
                oh2Var2.i();
                return;
            }
            int i2 = xv4Var.c == 1 ? 2 : 0;
            int i3 = xv4Var.b;
            int i4 = xv4Var.a;
            String str = (String) xv4Var.e;
            f17 f17Var = (f17) oh2Var2.b;
            if (f17Var != null) {
                o04 o04Var = (o04) oh2Var2.c;
                if (o04Var != null && i2 == 0 && i3 == 0) {
                    o04Var.c = i4;
                    kxf.a(o04Var.b(), i4);
                } else {
                    o04 o04Var2 = new o04(i2, i3, i4, oh2Var2, str);
                    oh2Var2.c = o04Var2;
                    ((s07) f17Var.b).a.setPlaybackToRemote(o04Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((lq4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(wz6 wz6Var, lq4 lq4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        lq4 lq4Var2 = wz6Var.e;
        ArrayList arrayList = wz6Var.b;
        if (lq4Var2 != lq4Var) {
            wz6Var.e = lq4Var;
            ArrayList arrayList2 = this.j;
            q45 q45Var = this.a;
            if (lq4Var != null) {
                List list = lq4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    ty6 ty6Var = (ty6) list.get(i2);
                    if (ty6Var != null && ty6Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    ty6 ty6Var2 = (ty6) it2.next();
                    if (ty6Var2 == null || !ty6Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + ty6Var2);
                    } else {
                        String d = ty6Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((xz6) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            xz6 xz6Var = new xz6(wz6Var, d, b(wz6Var, d), ty6Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, xz6Var);
                            arrayList2.add(xz6Var);
                            if (ty6Var2.c().isEmpty()) {
                                xz6Var.i(ty6Var2);
                                q45Var.b(ws7.f4, xz6Var);
                            } else {
                                arrayList3.add(new v38(xz6Var, ty6Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + ty6Var2);
                            } else {
                                xz6 xz6Var2 = (xz6) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!ty6Var2.c().isEmpty()) {
                                    arrayList4.add(new v38(xz6Var2, ty6Var2));
                                } else if (n(xz6Var2, ty6Var2) != 0 && xz6Var2 == this.d) {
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
                    v38 v38Var = (v38) obj;
                    xz6 xz6Var3 = (xz6) v38Var.a;
                    xz6Var3.i((ty6) v38Var.b);
                    q45Var.b(ws7.f4, xz6Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    v38 v38Var2 = (v38) obj2;
                    xz6 xz6Var4 = (xz6) v38Var2.a;
                    if (n(xz6Var4, (ty6) v38Var2.b) != 0 && xz6Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    xz6 xz6Var5 = (xz6) arrayList.get(size);
                    xz6Var5.i(null);
                    arrayList2.remove(xz6Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    q45Var.b(ws7.g4, (xz6) arrayList.remove(size2));
                }
                q45Var.b(515, wz6Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + lq4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            q45Var.b(515, wz6Var);
        }
    }

    public final int n(xz6 xz6Var, ty6 ty6Var) {
        int i = xz6Var.i(ty6Var);
        if (i != 0) {
            int i2 = i & 1;
            q45 q45Var = this.a;
            if (i2 != 0) {
                q45Var.b(ws7.h4, xz6Var);
            }
            if ((i & 2) != 0) {
                q45Var.b(ws7.i4, xz6Var);
            }
            if ((i & 4) != 0) {
                q45Var.b(ws7.j4, xz6Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        xz6 xz6Var = this.v;
        if (xz6Var != null && !xz6Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        xz6 xz6Var2 = this.v;
        tk8 tk8Var = this.s;
        ArrayList arrayList = this.j;
        if (xz6Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                xz6 xz6Var3 = (xz6) obj;
                if (xz6Var3.c() == tk8Var && xz6Var3.b.equals("DEFAULT_ROUTE") && xz6Var3.f()) {
                    this.v = xz6Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        xz6 xz6Var4 = this.w;
        if (xz6Var4 != null && !xz6Var4.f()) {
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
                xz6 xz6Var5 = (xz6) obj2;
                if (xz6Var5.c() == tk8Var && xz6Var5.m("android.media.intent.category.LIVE_AUDIO") && !xz6Var5.m("android.media.intent.category.LIVE_VIDEO") && xz6Var5.f()) {
                    this.w = xz6Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        xz6 xz6Var6 = this.d;
        if (xz6Var6 == null || !xz6Var6.g) {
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
