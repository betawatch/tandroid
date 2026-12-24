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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class h65 {
    public static final /* synthetic */ int F = 0;
    public q27 A;
    public int B;
    public ue3 C;
    public b57 D;
    public final zd3 E;
    public final qh3 c;
    public s37 d;
    public k37 e;
    public bvd f;
    public q37 g;
    public final Context h;
    public final qx4 n;
    public final pr4 o;
    public final boolean p;
    public final boolean q;
    public u17 r;
    public final xp8 s;
    public final gh2 t;
    public w37 u;
    public s37 v;
    public s37 w;
    public s37 x;
    public j37 y;
    public q27 z;
    public final e65 a = new e65(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h65(Context context) {
        boolean z;
        l37 l37Var;
        qh3 qh3Var;
        qx4 qx4Var = new qx4();
        qx4Var.c = 0;
        qx4Var.d = 3;
        this.n = qx4Var;
        byte b = 4;
        this.o = new pr4(this, b);
        this.E = new zd3(this);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = y77.b;
            Intent intent = new Intent(context, (Class<?>) y77.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = qtb.b;
                Intent intent2 = new Intent(context, (Class<?>) qtb.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new u17(context, new en4(this, b));
                byte b2 = 24;
                xp8 tp8Var = i < 24 ? new tp8(context, this) : new xp8(context, this);
                this.s = tp8Var;
                mn4 mn4Var = new mn4(this, b2);
                gh2 gh2Var = new gh2();
                gh2Var.d = new Handler(Looper.getMainLooper());
                gh2Var.e = mn4Var;
                this.t = gh2Var;
                a(tp8Var, true);
                l37Var = this.r;
                if (l37Var != null) {
                    a(l37Var, true);
                }
                qh3Var = new qh3(context, this);
                this.c = qh3Var;
                Handler handler = (Handler) qh3Var.d;
                if (qh3Var.a) {
                    qh3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) qh3Var.b).registerReceiver((uk) qh3Var.g, intentFilter, null, handler);
                    handler.post((ke7) qh3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = qtb.b;
        Intent intent22 = new Intent(context, (Class<?>) qtb.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new u17(context, new en4(this, b));
        byte b22 = 24;
        if (i < 24) {
        }
        this.s = tp8Var;
        mn4 mn4Var2 = new mn4(this, b22);
        gh2 gh2Var2 = new gh2();
        gh2Var2.d = new Handler(Looper.getMainLooper());
        gh2Var2.e = mn4Var2;
        this.t = gh2Var2;
        a(tp8Var, true);
        l37Var = this.r;
        if (l37Var != null) {
        }
        qh3Var = new qh3(context, this);
        this.c = qh3Var;
        Handler handler2 = (Handler) qh3Var.d;
        if (qh3Var.a) {
        }
    }

    public final void a(l37 l37Var, boolean z) {
        if (d(l37Var) == null) {
            r37 r37Var = new r37(l37Var, z);
            this.l.add(r37Var);
            this.a.b(513, r37Var);
            m(r37Var, (ds4) l37Var.n);
            u37.b();
            l37Var.f = this.o;
            l37Var.h(this.z);
        }
    }

    public final String b(r37 r37Var, String str) {
        String flattenToShortString = ((ComponentName) r37Var.d.b).flattenToShortString();
        boolean z = r37Var.c;
        String p = z ? str : ho4.p(flattenToShortString, ":", str);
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
                if (((s37) arrayList.get(i)).c.equals(p)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", o40.k("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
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
                        if (((s37) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new a88(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new a88(flattenToShortString, str), p);
        return p;
    }

    public final s37 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            s37 s37Var = (s37) obj;
            if (s37Var != this.v && s37Var.c() == this.s && s37Var.m("android.media.intent.category.LIVE_AUDIO") && !s37Var.m("android.media.intent.category.LIVE_VIDEO") && s37Var.f()) {
                return s37Var;
            }
        }
        return this.v;
    }

    public final r37 d(l37 l37Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            r37 r37Var = (r37) obj;
            if (r37Var.a == l37Var) {
                return r37Var;
            }
        }
        return null;
    }

    public final s37 e() {
        s37 s37Var = this.d;
        if (s37Var != null) {
            return s37Var;
        }
        cub.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        w37 w37Var = this.u;
        return w37Var == null || w37Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<s37> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((s37) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    k37 k37Var = (k37) entry.getValue();
                    k37Var.h(0);
                    k37Var.d();
                    it2.remove();
                }
            }
            for (s37 s37Var : unmodifiableList) {
                if (!hashMap.containsKey(s37Var.c)) {
                    k37 e = s37Var.c().e(s37Var.b, this.d.b);
                    e.e();
                    hashMap.put(s37Var.c, e);
                }
            }
        }
    }

    public final void h(h65 h65Var, s37 s37Var, k37 k37Var, int i, s37 s37Var2, ArrayList arrayList) {
        bvd bvdVar;
        q37 q37Var = this.g;
        if (q37Var != null) {
            q37Var.a();
            this.g = null;
        }
        q37 q37Var2 = new q37(h65Var, s37Var, k37Var, i, s37Var2, arrayList);
        this.g = q37Var2;
        if (q37Var2.b != 3 || (bvdVar = this.f) == null) {
            q37Var2.b();
            return;
        }
        s37 s37Var3 = this.d;
        s37 s37Var4 = (s37) q37Var2.g;
        byte b = 2;
        bvd.c.b("Prepare transfer from Route(%s) to Route(%s)", s37Var3, s37Var4);
        eb1 eb1Var = new eb1();
        eb1Var.c = new mo9();
        gb1 gb1Var = new gb1(eb1Var);
        fb1 fb1Var = gb1Var.b;
        eb1Var.b = gb1Var;
        eb1Var.a = cud.class;
        try {
            eb1Var.a = Boolean.valueOf(bvdVar.b.post(new ne1(bvdVar, s37Var3, s37Var4, eb1Var, (byte) 2)));
        } catch (Exception e) {
            fb1Var.l(e);
        }
        q37 q37Var3 = this.g;
        h65 h65Var2 = (h65) ((WeakReference) q37Var3.j).get();
        if (h65Var2 == null || h65Var2.g != q37Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            q37Var3.a();
        } else {
            if (((gb1) q37Var3.k) != null) {
                cub.b("future is already set");
                return;
            }
            q37Var3.k = gb1Var;
            p37 p37Var = new p37(q37Var3, (byte) 0);
            e65 e65Var = h65Var2.a;
            Objects.requireNonNull(e65Var);
            fb1Var.b(p37Var, new wg2(e65Var, b));
        }
    }

    public final void i(s37 s37Var, int i) {
        if (!this.j.contains(s37Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + s37Var);
        } else {
            if (!s37Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + s37Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                l37 c = s37Var.c();
                u17 u17Var = this.r;
                if (c == u17Var && this.d != s37Var) {
                    u17Var.s(s37Var.b);
                    return;
                }
            }
            j(s37Var, i);
        }
    }

    public final void j(s37 s37Var, int i) {
        ds4 ds4Var;
        if (this.d == s37Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            j37 j37Var = this.y;
            if (j37Var != null) {
                j37Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (ds4Var = s37Var.a.e) != null && ds4Var.c) {
            j37 c = s37Var.c().c(s37Var.b);
            if (c != null) {
                Executor g = td.g(this.h);
                zd3 zd3Var = this.E;
                synchronized (c.a) {
                    if (g == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (zd3Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = g;
                    c.c = zd3Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        o27 o27Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new h37(c, zd3Var, o27Var, arrayList2, (byte) 0));
                    }
                }
                this.x = s37Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + s37Var);
        }
        k37 d = s37Var.c().d(s37Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, s37Var, d, i, null, null);
            return;
        }
        this.d = s37Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(xw7.k4, new a88(null, s37Var));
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
        q27 q27Var;
        int i;
        boolean z;
        int i2;
        ak2 ak2Var = new ak2();
        gh2 gh2Var = this.t;
        long j = 0;
        gh2Var.a = 0L;
        int i3 = 0;
        gh2Var.c = false;
        gh2Var.b = SystemClock.elapsedRealtime();
        ((Handler) gh2Var.d).removeCallbacks((mn4) gh2Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (gh2Var.c) {
                    long j3 = gh2Var.a;
                    if (j3 > j2) {
                        ((Handler) gh2Var.d).postDelayed((mn4) gh2Var.e, j3);
                    }
                }
                boolean z4 = gh2Var.c;
                this.B = i4;
                m37 b = z2 ? ak2Var.b() : m37.c;
                m37 b2 = ak2Var.b();
                if (f()) {
                    q27 q27Var2 = this.A;
                    if (q27Var2 != null) {
                        q27Var2.a();
                        if (q27Var2.b.equals(b2)) {
                        }
                    }
                    if (!b2.d() || z4) {
                        q27Var = new q27(b2, z4);
                        this.A = q27Var;
                    } else if (this.A != null) {
                        this.A = null;
                        q27Var = null;
                    }
                    this.r.h(q27Var);
                }
                q27 q27Var3 = this.z;
                if (q27Var3 != null) {
                    q27Var3.a();
                    if (q27Var3.b.equals(b) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!b.d() || z4) {
                    this.z = new q27(b, z4);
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
                    l37 l37Var = ((r37) obj).a;
                    if (l37Var != this.r) {
                        l37Var.h(this.z);
                    }
                }
                return;
            }
            u37 u37Var = (u37) ((WeakReference) arrayList.get(size)).get();
            if (u37Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = u37Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    o37 o37Var = (o37) arrayList3.get(i6);
                    m37 m37Var = o37Var.c;
                    if (m37Var == null) {
                        vi6.i("selector must not be null");
                        return;
                    }
                    ak2Var.a(m37Var.c());
                    long j4 = j;
                    int i7 = (o37Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = o37Var.e;
                    if (i7 == 0) {
                        gh2Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = gh2Var.b;
                        if (j6 - j5 < 30000) {
                            gh2Var.a = Math.max(gh2Var.a, (j5 + 30000) - j6);
                            z = true;
                            gh2Var.c = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = o37Var.d;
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
                    i2 = o37Var.d;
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
        s37 s37Var = this.d;
        if (s37Var == null) {
            ue3 ue3Var = this.C;
            if (ue3Var != null) {
                ue3Var.o();
                return;
            }
            return;
        }
        int i = s37Var.p;
        qx4 qx4Var = this.n;
        qx4Var.a = i;
        qx4Var.b = s37Var.q;
        qx4Var.c = (!s37Var.e() || u37.g()) ? s37Var.o : 0;
        qx4Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            qx4Var.e = u17.p(this.e);
        } else {
            qx4Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((g65) arrayList.get(0)).getClass();
            throw null;
        }
        ue3 ue3Var2 = this.C;
        if (ue3Var2 != null) {
            s37 s37Var2 = this.d;
            s37 s37Var3 = this.v;
            if (s37Var3 == null) {
                cub.b("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (s37Var2 == s37Var3 || s37Var2 == this.w) {
                ue3Var2.o();
                return;
            }
            int i2 = qx4Var.c == 1 ? 2 : 0;
            int i3 = qx4Var.b;
            int i4 = qx4Var.a;
            String str = (String) qx4Var.e;
            b57 b57Var = (b57) ue3Var2.b;
            if (b57Var != null) {
                o14 o14Var = (o14) ue3Var2.c;
                if (o14Var != null && i2 == 0 && i3 == 0) {
                    o14Var.c = i4;
                    g2d.a(o14Var.b(), i4);
                } else {
                    o14 o14Var2 = new o14(ue3Var2, i2, i3, i4, str);
                    ue3Var2.c = o14Var2;
                    ((o47) b57Var.b).a.setPlaybackToRemote(o14Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((ds4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(r37 r37Var, ds4 ds4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        ds4 ds4Var2 = r37Var.e;
        ArrayList arrayList = r37Var.b;
        if (ds4Var2 != ds4Var) {
            r37Var.e = ds4Var;
            ArrayList arrayList2 = this.j;
            e65 e65Var = this.a;
            if (ds4Var != null) {
                List list = ds4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    o27 o27Var = (o27) list.get(i2);
                    if (o27Var != null && o27Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    o27 o27Var2 = (o27) it2.next();
                    if (o27Var2 == null || !o27Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + o27Var2);
                    } else {
                        String d = o27Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((s37) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            s37 s37Var = new s37(r37Var, d, b(r37Var, d), o27Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, s37Var);
                            arrayList2.add(s37Var);
                            if (o27Var2.c().isEmpty()) {
                                s37Var.i(o27Var2);
                                e65Var.b(xw7.f4, s37Var);
                            } else {
                                arrayList3.add(new a88(s37Var, o27Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + o27Var2);
                            } else {
                                s37 s37Var2 = (s37) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!o27Var2.c().isEmpty()) {
                                    arrayList4.add(new a88(s37Var2, o27Var2));
                                } else if (n(s37Var2, o27Var2) != 0 && s37Var2 == this.d) {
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
                    a88 a88Var = (a88) obj;
                    s37 s37Var3 = (s37) a88Var.a;
                    s37Var3.i((o27) a88Var.b);
                    e65Var.b(xw7.f4, s37Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    a88 a88Var2 = (a88) obj2;
                    s37 s37Var4 = (s37) a88Var2.a;
                    if (n(s37Var4, (o27) a88Var2.b) != 0 && s37Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    s37 s37Var5 = (s37) arrayList.get(size);
                    s37Var5.i(null);
                    arrayList2.remove(s37Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    e65Var.b(xw7.g4, (s37) arrayList.remove(size2));
                }
                e65Var.b(515, r37Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + ds4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            e65Var.b(515, r37Var);
        }
    }

    public final int n(s37 s37Var, o27 o27Var) {
        int i = s37Var.i(o27Var);
        if (i != 0) {
            int i2 = i & 1;
            e65 e65Var = this.a;
            if (i2 != 0) {
                e65Var.b(xw7.h4, s37Var);
            }
            if ((i & 2) != 0) {
                e65Var.b(xw7.i4, s37Var);
            }
            if ((i & 4) != 0) {
                e65Var.b(xw7.j4, s37Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        s37 s37Var = this.v;
        if (s37Var != null && !s37Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        s37 s37Var2 = this.v;
        xp8 xp8Var = this.s;
        ArrayList arrayList = this.j;
        if (s37Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                s37 s37Var3 = (s37) obj;
                if (s37Var3.c() == xp8Var && s37Var3.b.equals("DEFAULT_ROUTE") && s37Var3.f()) {
                    this.v = s37Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        s37 s37Var4 = this.w;
        if (s37Var4 != null && !s37Var4.f()) {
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
                s37 s37Var5 = (s37) obj2;
                if (s37Var5.c() == xp8Var && s37Var5.m("android.media.intent.category.LIVE_AUDIO") && !s37Var5.m("android.media.intent.category.LIVE_VIDEO") && s37Var5.f()) {
                    this.w = s37Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        s37 s37Var6 = this.d;
        if (s37Var6 == null || !s37Var6.g) {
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
