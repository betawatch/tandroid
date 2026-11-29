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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class t15 {
    public static final /* synthetic */ int F = 0;
    public ex6 A;
    public int B;
    public wn3 C;
    public oz6 D;
    public final ci4 E;
    public final gg3 c;
    public gy6 d;
    public yx6 e;
    public xjd f;
    public ey6 g;
    public final Context h;
    public final mu4 n;
    public final tk3 o;
    public final boolean p;
    public final boolean q;
    public iw6 r;
    public final vh8 s;
    public final fg2 t;
    public ky6 u;
    public gy6 v;
    public gy6 w;
    public gy6 x;
    public xx6 y;
    public ex6 z;
    public final q15 a = new q15(this);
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
    public t15(Context context) {
        boolean z;
        zx6 zx6Var;
        gg3 gg3Var;
        mu4 mu4Var = new mu4();
        mu4Var.c = 0;
        mu4Var.d = 3;
        this.n = mu4Var;
        this.o = new tk3((Object) this, (byte) 8);
        this.E = new ci4((Object) this, (byte) 5);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = l27.b;
            Intent intent = new Intent(context, (Class<?>) l27.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = dkb.b;
                Intent intent2 = new Intent(context, (Class<?>) dkb.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new iw6(context, new dj4((Object) this, (byte) 4));
                vh8 rh8Var = i < 24 ? new rh8(context, this) : new vh8(context, this);
                this.s = rh8Var;
                qi4 qi4Var = new qi4(this, (byte) 23);
                fg2 fg2Var = new fg2();
                fg2Var.d = new Handler(Looper.getMainLooper());
                fg2Var.e = qi4Var;
                this.t = fg2Var;
                a(rh8Var, true);
                zx6Var = this.r;
                if (zx6Var != null) {
                    a(zx6Var, true);
                }
                gg3Var = new gg3(context, this);
                this.c = gg3Var;
                Handler handler = (Handler) gg3Var.d;
                if (gg3Var.a) {
                    gg3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) gg3Var.b).registerReceiver((al) gg3Var.g, intentFilter, null, handler);
                    handler.post((pk7) gg3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = dkb.b;
        Intent intent22 = new Intent(context, (Class<?>) dkb.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new iw6(context, new dj4((Object) this, (byte) 4));
        if (i < 24) {
        }
        this.s = rh8Var;
        qi4 qi4Var2 = new qi4(this, (byte) 23);
        fg2 fg2Var2 = new fg2();
        fg2Var2.d = new Handler(Looper.getMainLooper());
        fg2Var2.e = qi4Var2;
        this.t = fg2Var2;
        a(rh8Var, true);
        zx6Var = this.r;
        if (zx6Var != null) {
        }
        gg3Var = new gg3(context, this);
        this.c = gg3Var;
        Handler handler2 = (Handler) gg3Var.d;
        if (gg3Var.a) {
        }
    }

    public final void a(zx6 zx6Var, boolean z) {
        if (d(zx6Var) == null) {
            fy6 fy6Var = new fy6(zx6Var, z);
            this.l.add(fy6Var);
            this.a.b(513, fy6Var);
            m(fy6Var, (ip4) zx6Var.n);
            iy6.b();
            zx6Var.f = this.o;
            zx6Var.h(this.z);
        }
    }

    public final String b(fy6 fy6Var, String str) {
        String flattenToShortString = ((ComponentName) fy6Var.d.b).flattenToShortString();
        boolean z = fy6Var.c;
        String p = z ? str : te4.p(flattenToShortString, ":", str);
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
                if (((gy6) arrayList.get(i)).c.equals(p)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", b10.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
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
                        if (((gy6) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new b08(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new b08(flattenToShortString, str), p);
        return p;
    }

    public final gy6 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gy6 gy6Var = (gy6) obj;
            if (gy6Var != this.v && gy6Var.c() == this.s && gy6Var.m("android.media.intent.category.LIVE_AUDIO") && !gy6Var.m("android.media.intent.category.LIVE_VIDEO") && gy6Var.f()) {
                return gy6Var;
            }
        }
        return this.v;
    }

    public final fy6 d(zx6 zx6Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fy6 fy6Var = (fy6) obj;
            if (fy6Var.a == zx6Var) {
                return fy6Var;
            }
        }
        return null;
    }

    public final gy6 e() {
        gy6 gy6Var = this.d;
        if (gy6Var != null) {
            return gy6Var;
        }
        okb.g("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        ky6 ky6Var = this.u;
        return ky6Var == null || ky6Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<gy6> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((gy6) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    yx6 yx6Var = (yx6) entry.getValue();
                    yx6Var.h(0);
                    yx6Var.d();
                    it2.remove();
                }
            }
            for (gy6 gy6Var : unmodifiableList) {
                if (!hashMap.containsKey(gy6Var.c)) {
                    yx6 e = gy6Var.c().e(gy6Var.b, this.d.b);
                    e.e();
                    hashMap.put(gy6Var.c, e);
                }
            }
        }
    }

    public final void h(t15 t15Var, gy6 gy6Var, yx6 yx6Var, int i, gy6 gy6Var2, ArrayList arrayList) {
        xjd xjdVar;
        ey6 ey6Var = this.g;
        if (ey6Var != null) {
            ey6Var.f();
            this.g = null;
        }
        ey6 ey6Var2 = new ey6(t15Var, gy6Var, yx6Var, i, gy6Var2, arrayList);
        this.g = ey6Var2;
        if (ey6Var2.b != 3 || (xjdVar = this.f) == null) {
            ey6Var2.k();
            return;
        }
        gy6 gy6Var3 = this.d;
        gy6 gy6Var4 = (gy6) ey6Var2.h;
        byte b = 2;
        xjd.c.b("Prepare transfer from Route(%s) to Route(%s)", gy6Var3, gy6Var4);
        va1 va1Var = new va1();
        va1Var.c = new mg9();
        xa1 xa1Var = new xa1(va1Var);
        wa1 wa1Var = xa1Var.b;
        va1Var.b = xa1Var;
        va1Var.a = yid.class;
        try {
            va1Var.a = Boolean.valueOf(xjdVar.b.post(new ee1(xjdVar, gy6Var3, gy6Var4, va1Var, (byte) 1)));
        } catch (Exception e) {
            wa1Var.l(e);
        }
        ey6 ey6Var3 = this.g;
        t15 t15Var2 = (t15) ((WeakReference) ey6Var3.s).get();
        if (t15Var2 == null || t15Var2.g != ey6Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            ey6Var3.f();
        } else {
            if (((xa1) ey6Var3.w) != null) {
                okb.g("future is already set");
                return;
            }
            ey6Var3.w = xa1Var;
            dy6 dy6Var = new dy6(ey6Var3, (byte) 0);
            q15 q15Var = t15Var2.a;
            Objects.requireNonNull(q15Var);
            wa1Var.b(dy6Var, new vf2(q15Var, b));
        }
    }

    public final void i(gy6 gy6Var, int i) {
        if (!this.j.contains(gy6Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + gy6Var);
        } else {
            if (!gy6Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + gy6Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                zx6 c = gy6Var.c();
                iw6 iw6Var = this.r;
                if (c == iw6Var && this.d != gy6Var) {
                    iw6Var.s(gy6Var.b);
                    return;
                }
            }
            j(gy6Var, i);
        }
    }

    public final void j(gy6 gy6Var, int i) {
        ip4 ip4Var;
        if (this.d == gy6Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            xx6 xx6Var = this.y;
            if (xx6Var != null) {
                xx6Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (ip4Var = gy6Var.a.e) != null && ip4Var.c) {
            xx6 c = gy6Var.c().c(gy6Var.b);
            if (c != null) {
                Executor g = rs.g(this.h);
                ci4 ci4Var = this.E;
                synchronized (c.a) {
                    if (g == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (ci4Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = g;
                    c.c = ci4Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        cx6 cx6Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new vx6(c, ci4Var, cx6Var, arrayList2, (byte) 0));
                    }
                }
                this.x = gy6Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + gy6Var);
        }
        yx6 d = gy6Var.c().d(gy6Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, gy6Var, d, i, null, null);
            return;
        }
        this.d = gy6Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(op7.k4, new b08(null, gy6Var));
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
        ex6 ex6Var;
        int i;
        boolean z;
        int i2;
        xi2 xi2Var = new xi2();
        fg2 fg2Var = this.t;
        long j = 0;
        fg2Var.a = 0L;
        int i3 = 0;
        fg2Var.c = false;
        fg2Var.b = SystemClock.elapsedRealtime();
        ((Handler) fg2Var.d).removeCallbacks((qi4) fg2Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (fg2Var.c) {
                    long j3 = fg2Var.a;
                    if (j3 > j2) {
                        ((Handler) fg2Var.d).postDelayed((qi4) fg2Var.e, j3);
                    }
                }
                boolean z4 = fg2Var.c;
                this.B = i4;
                ay6 b = z2 ? xi2Var.b() : ay6.c;
                ay6 b2 = xi2Var.b();
                if (f()) {
                    ex6 ex6Var2 = this.A;
                    if (ex6Var2 != null) {
                        ex6Var2.a();
                        if (ex6Var2.b.equals(b2)) {
                        }
                    }
                    if (!b2.d() || z4) {
                        ex6Var = new ex6(b2, z4);
                        this.A = ex6Var;
                    } else if (this.A != null) {
                        this.A = null;
                        ex6Var = null;
                    }
                    this.r.h(ex6Var);
                }
                ex6 ex6Var3 = this.z;
                if (ex6Var3 != null) {
                    ex6Var3.a();
                    if (ex6Var3.b.equals(b) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!b.d() || z4) {
                    this.z = new ex6(b, z4);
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
                    zx6 zx6Var = ((fy6) obj).a;
                    if (zx6Var != this.r) {
                        zx6Var.h(this.z);
                    }
                }
                return;
            }
            iy6 iy6Var = (iy6) ((WeakReference) arrayList.get(size)).get();
            if (iy6Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = iy6Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    cy6 cy6Var = (cy6) arrayList3.get(i6);
                    ay6 ay6Var = cy6Var.c;
                    if (ay6Var == null) {
                        no5.i("selector must not be null");
                        return;
                    }
                    xi2Var.a(ay6Var.c());
                    long j4 = j;
                    int i7 = (cy6Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = cy6Var.e;
                    if (i7 == 0) {
                        fg2Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = fg2Var.b;
                        if (j6 - j5 < 30000) {
                            fg2Var.a = Math.max(fg2Var.a, (j5 + 30000) - j6);
                            z = true;
                            fg2Var.c = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = cy6Var.d;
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
                    i2 = cy6Var.d;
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
        gy6 gy6Var = this.d;
        if (gy6Var == null) {
            wn3 wn3Var = this.C;
            if (wn3Var != null) {
                wn3Var.o();
                return;
            }
            return;
        }
        int i = gy6Var.p;
        mu4 mu4Var = this.n;
        mu4Var.a = i;
        mu4Var.b = gy6Var.q;
        mu4Var.c = (!gy6Var.e() || iy6.g()) ? gy6Var.o : 0;
        mu4Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            mu4Var.e = iw6.p(this.e);
        } else {
            mu4Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((s15) arrayList.get(0)).getClass();
            throw null;
        }
        wn3 wn3Var2 = this.C;
        if (wn3Var2 != null) {
            gy6 gy6Var2 = this.d;
            gy6 gy6Var3 = this.v;
            if (gy6Var3 == null) {
                okb.g("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (gy6Var2 == gy6Var3 || gy6Var2 == this.w) {
                wn3Var2.o();
                return;
            }
            int i2 = mu4Var.c == 1 ? 2 : 0;
            int i3 = mu4Var.b;
            int i4 = mu4Var.a;
            String str = (String) mu4Var.e;
            oz6 oz6Var = (oz6) wn3Var2.b;
            if (oz6Var != null) {
                tz3 tz3Var = (tz3) wn3Var2.c;
                if (tz3Var != null && i2 == 0 && i3 == 0) {
                    tz3Var.c = i4;
                    mrc.a(tz3Var.b(), i4);
                } else {
                    tz3 tz3Var2 = new tz3(wn3Var2, i2, i3, i4, str);
                    wn3Var2.c = tz3Var2;
                    ((bz6) oz6Var.b).a.setPlaybackToRemote(tz3Var2.b());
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
    public final void m(fy6 fy6Var, ip4 ip4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        ip4 ip4Var2 = fy6Var.e;
        ArrayList arrayList = fy6Var.b;
        if (ip4Var2 != ip4Var) {
            fy6Var.e = ip4Var;
            ArrayList arrayList2 = this.j;
            q15 q15Var = this.a;
            if (ip4Var != null) {
                List list = ip4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    cx6 cx6Var = (cx6) list.get(i2);
                    if (cx6Var != null && cx6Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    cx6 cx6Var2 = (cx6) it2.next();
                    if (cx6Var2 == null || !cx6Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + cx6Var2);
                    } else {
                        String d = cx6Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((gy6) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            gy6 gy6Var = new gy6(fy6Var, d, b(fy6Var, d), cx6Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, gy6Var);
                            arrayList2.add(gy6Var);
                            if (cx6Var2.c().isEmpty()) {
                                gy6Var.i(cx6Var2);
                                q15Var.b(op7.f4, gy6Var);
                            } else {
                                arrayList3.add(new b08(gy6Var, cx6Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + cx6Var2);
                            } else {
                                gy6 gy6Var2 = (gy6) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!cx6Var2.c().isEmpty()) {
                                    arrayList4.add(new b08(gy6Var2, cx6Var2));
                                } else if (n(gy6Var2, cx6Var2) != 0 && gy6Var2 == this.d) {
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
                    b08 b08Var = (b08) obj;
                    gy6 gy6Var3 = (gy6) b08Var.a;
                    gy6Var3.i((cx6) b08Var.b);
                    q15Var.b(op7.f4, gy6Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    b08 b08Var2 = (b08) obj2;
                    gy6 gy6Var4 = (gy6) b08Var2.a;
                    if (n(gy6Var4, (cx6) b08Var2.b) != 0 && gy6Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    gy6 gy6Var5 = (gy6) arrayList.get(size);
                    gy6Var5.i(null);
                    arrayList2.remove(gy6Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    q15Var.b(op7.g4, (gy6) arrayList.remove(size2));
                }
                q15Var.b(515, fy6Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + ip4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            q15Var.b(515, fy6Var);
        }
    }

    public final int n(gy6 gy6Var, cx6 cx6Var) {
        int i = gy6Var.i(cx6Var);
        if (i != 0) {
            int i2 = i & 1;
            q15 q15Var = this.a;
            if (i2 != 0) {
                q15Var.b(op7.h4, gy6Var);
            }
            if ((i & 2) != 0) {
                q15Var.b(op7.i4, gy6Var);
            }
            if ((i & 4) != 0) {
                q15Var.b(op7.j4, gy6Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        gy6 gy6Var = this.v;
        if (gy6Var != null && !gy6Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        gy6 gy6Var2 = this.v;
        vh8 vh8Var = this.s;
        ArrayList arrayList = this.j;
        if (gy6Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                gy6 gy6Var3 = (gy6) obj;
                if (gy6Var3.c() == vh8Var && gy6Var3.b.equals("DEFAULT_ROUTE") && gy6Var3.f()) {
                    this.v = gy6Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        gy6 gy6Var4 = this.w;
        if (gy6Var4 != null && !gy6Var4.f()) {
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
                gy6 gy6Var5 = (gy6) obj2;
                if (gy6Var5.c() == vh8Var && gy6Var5.m("android.media.intent.category.LIVE_AUDIO") && !gy6Var5.m("android.media.intent.category.LIVE_VIDEO") && gy6Var5.f()) {
                    this.w = gy6Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        gy6 gy6Var6 = this.d;
        if (gy6Var6 == null || !gy6Var6.g) {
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
