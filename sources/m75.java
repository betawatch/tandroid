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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class m75 {
    public static final /* synthetic */ int F = 0;
    public l17 A;
    public int B;
    public bl2 C;
    public w37 D;
    public final yd3 E;
    public final ii3 c;
    public o27 d;
    public f27 e;
    public deg f;
    public m27 g;
    public final Context h;
    public final my4 n;
    public final mk4 o;
    public final boolean p;
    public final boolean q;
    public r07 r;
    public final vn8 s;
    public final rg2 t;
    public s27 u;
    public o27 v;
    public o27 w;
    public o27 x;
    public e27 y;
    public l17 z;
    public final j75 a = new j75(this);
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
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m75(Context context) {
        boolean z;
        g27 g27Var;
        ii3 ii3Var;
        my4 my4Var = new my4();
        my4Var.c = 0;
        my4Var.d = 3;
        this.n = my4Var;
        this.o = new mk4(this);
        this.E = new yd3((Object) this, (byte) 12);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = t67.b;
            Intent intent = new Intent(context, (Class<?>) t67.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = jpb.b;
                Intent intent2 = new Intent(context, (Class<?>) jpb.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new r07(context, new ae3((Object) this, (byte) 10));
                vn8 rn8Var = i < 24 ? new rn8(context, this) : new vn8(context, this);
                this.s = rn8Var;
                r45 r45Var = new r45(this, (byte) 2);
                rg2 rg2Var = new rg2();
                rg2Var.d = new Handler(Looper.getMainLooper());
                rg2Var.e = r45Var;
                this.t = rg2Var;
                a(rn8Var, true);
                g27Var = this.r;
                if (g27Var != null) {
                    a(g27Var, true);
                }
                ii3Var = new ii3(context, this);
                this.c = ii3Var;
                Handler handler = (Handler) ii3Var.d;
                if (ii3Var.a) {
                    ii3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) ii3Var.b).registerReceiver((gl) ii3Var.g, intentFilter, null, handler);
                    handler.post((bv6) ii3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = jpb.b;
        Intent intent22 = new Intent(context, (Class<?>) jpb.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new r07(context, new ae3((Object) this, (byte) 10));
        if (i < 24) {
        }
        this.s = rn8Var;
        r45 r45Var2 = new r45(this, (byte) 2);
        rg2 rg2Var2 = new rg2();
        rg2Var2.d = new Handler(Looper.getMainLooper());
        rg2Var2.e = r45Var2;
        this.t = rg2Var2;
        a(rn8Var, true);
        g27Var = this.r;
        if (g27Var != null) {
        }
        ii3Var = new ii3(context, this);
        this.c = ii3Var;
        Handler handler2 = (Handler) ii3Var.d;
        if (ii3Var.a) {
        }
    }

    public final void a(g27 g27Var, boolean z) {
        if (d(g27Var) == null) {
            n27 n27Var = new n27(g27Var, z);
            this.l.add(n27Var);
            this.a.b(513, n27Var);
            m(n27Var, (ys4) g27Var.n);
            q27.b();
            g27Var.f = this.o;
            g27Var.h(this.z);
        }
    }

    public final String b(n27 n27Var, String str) {
        String flattenToShortString = ((ComponentName) n27Var.d.b).flattenToShortString();
        boolean z = n27Var.c;
        String r = z ? str : rh4.r(flattenToShortString, ":", str);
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
                if (((o27) arrayList.get(i)).c.equals(r)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", h50.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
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
                        if (((o27) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new n68(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new n68(flattenToShortString, str), r);
        return r;
    }

    public final o27 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            o27 o27Var = (o27) obj;
            if (o27Var != this.v && o27Var.c() == this.s && o27Var.m("android.media.intent.category.LIVE_AUDIO") && !o27Var.m("android.media.intent.category.LIVE_VIDEO") && o27Var.f()) {
                return o27Var;
            }
        }
        return this.v;
    }

    public final n27 d(g27 g27Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            n27 n27Var = (n27) obj;
            if (n27Var.a == g27Var) {
                return n27Var;
            }
        }
        return null;
    }

    public final o27 e() {
        o27 o27Var = this.d;
        if (o27Var != null) {
            return o27Var;
        }
        vce.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        s27 s27Var = this.u;
        return s27Var == null || s27Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<o27> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((o27) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    f27 f27Var = (f27) entry.getValue();
                    f27Var.h(0);
                    f27Var.d();
                    it2.remove();
                }
            }
            for (o27 o27Var : unmodifiableList) {
                if (!hashMap.containsKey(o27Var.c)) {
                    f27 e = o27Var.c().e(o27Var.b, this.d.b);
                    e.e();
                    hashMap.put(o27Var.c, e);
                }
            }
        }
    }

    public final void h(m75 m75Var, o27 o27Var, f27 f27Var, int i, o27 o27Var2, ArrayList arrayList) {
        deg degVar;
        m27 m27Var = this.g;
        if (m27Var != null) {
            m27Var.a();
            this.g = null;
        }
        m27 m27Var2 = new m27(m75Var, o27Var, f27Var, i, o27Var2, arrayList);
        this.g = m27Var2;
        if (m27Var2.b != 3 || (degVar = this.f) == null) {
            m27Var2.b();
            return;
        }
        o27 o27Var3 = this.d;
        o27 o27Var4 = (o27) m27Var2.g;
        byte b = 1;
        deg.c.b("Prepare transfer from Route(%s) to Route(%s)", o27Var3, o27Var4);
        jb1 jb1Var = new jb1();
        jb1Var.c = new tl9();
        lb1 lb1Var = new lb1(jb1Var);
        kb1 kb1Var = lb1Var.b;
        jb1Var.b = lb1Var;
        jb1Var.a = fdg.class;
        try {
            jb1Var.a = Boolean.valueOf(degVar.b.post(new te1(degVar, o27Var3, o27Var4, jb1Var, (byte) 2)));
        } catch (Exception e) {
            kb1Var.l(e);
        }
        m27 m27Var3 = this.g;
        m75 m75Var2 = (m75) ((WeakReference) m27Var3.j).get();
        if (m75Var2 == null || m75Var2.g != m27Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            m27Var3.a();
        } else {
            if (((lb1) m27Var3.k) != null) {
                vce.b("future is already set");
                return;
            }
            m27Var3.k = lb1Var;
            l27 l27Var = new l27(m27Var3, (byte) 0);
            j75 j75Var = m75Var2.a;
            Objects.requireNonNull(j75Var);
            kb1Var.b(l27Var, new ig2(j75Var, b));
        }
    }

    public final void i(o27 o27Var, int i) {
        if (!this.j.contains(o27Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + o27Var);
        } else {
            if (!o27Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + o27Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                g27 c = o27Var.c();
                r07 r07Var = this.r;
                if (c == r07Var && this.d != o27Var) {
                    r07Var.s(o27Var.b);
                    return;
                }
            }
            j(o27Var, i);
        }
    }

    public final void j(o27 o27Var, int i) {
        ys4 ys4Var;
        if (this.d == o27Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            e27 e27Var = this.y;
            if (e27Var != null) {
                e27Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (ys4Var = o27Var.a.e) != null && ys4Var.c) {
            e27 c = o27Var.c().c(o27Var.b);
            if (c != null) {
                Executor k = pe.k(this.h);
                yd3 yd3Var = this.E;
                synchronized (c.a) {
                    if (k == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (yd3Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = k;
                    c.c = yd3Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        j17 j17Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new c27(c, yd3Var, j17Var, arrayList2, (byte) 0));
                    }
                }
                this.x = o27Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + o27Var);
        }
        f27 d = o27Var.c().d(o27Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, o27Var, d, i, null, null);
            return;
        }
        this.d = o27Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(yv7.k4, new n68(null, o27Var));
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
        l17 l17Var;
        int i;
        boolean z;
        int i2;
        h27 h27Var = new h27();
        rg2 rg2Var = this.t;
        long j = 0;
        rg2Var.a = 0L;
        int i3 = 0;
        rg2Var.c = false;
        rg2Var.b = SystemClock.elapsedRealtime();
        ((Handler) rg2Var.d).removeCallbacks((r45) rg2Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (rg2Var.c) {
                    long j3 = rg2Var.a;
                    if (j3 > j2) {
                        ((Handler) rg2Var.d).postDelayed((r45) rg2Var.e, j3);
                    }
                }
                boolean z4 = rg2Var.c;
                this.B = i4;
                i27 b = z2 ? h27Var.b() : i27.c;
                i27 b2 = h27Var.b();
                if (f()) {
                    l17 l17Var2 = this.A;
                    if (l17Var2 != null) {
                        l17Var2.a();
                        if (l17Var2.b.equals(b2)) {
                        }
                    }
                    if (!b2.d() || z4) {
                        l17Var = new l17(b2, z4);
                        this.A = l17Var;
                    } else if (this.A != null) {
                        this.A = null;
                        l17Var = null;
                    }
                    this.r.h(l17Var);
                }
                l17 l17Var3 = this.z;
                if (l17Var3 != null) {
                    l17Var3.a();
                    if (l17Var3.b.equals(b) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!b.d() || z4) {
                    this.z = new l17(b, z4);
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
                    g27 g27Var = ((n27) obj).a;
                    if (g27Var != this.r) {
                        g27Var.h(this.z);
                    }
                }
                return;
            }
            q27 q27Var = (q27) ((WeakReference) arrayList.get(size)).get();
            if (q27Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = q27Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    k27 k27Var = (k27) arrayList3.get(i6);
                    i27 i27Var = k27Var.c;
                    if (i27Var == null) {
                        ji6.l("selector must not be null");
                        return;
                    }
                    h27Var.a(i27Var.c());
                    long j4 = j;
                    int i7 = (k27Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = k27Var.e;
                    if (i7 == 0) {
                        rg2Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = rg2Var.b;
                        if (j6 - j5 < 30000) {
                            rg2Var.a = Math.max(rg2Var.a, (j5 + 30000) - j6);
                            z = true;
                            rg2Var.c = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = k27Var.d;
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
                    i2 = k27Var.d;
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
        o27 o27Var = this.d;
        if (o27Var == null) {
            bl2 bl2Var = this.C;
            if (bl2Var != null) {
                bl2Var.i();
                return;
            }
            return;
        }
        int i = o27Var.p;
        my4 my4Var = this.n;
        my4Var.a = i;
        my4Var.b = o27Var.q;
        my4Var.c = (!o27Var.e() || q27.g()) ? o27Var.o : 0;
        my4Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            my4Var.e = r07.p(this.e);
        } else {
            my4Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((l75) arrayList.get(0)).getClass();
            throw null;
        }
        bl2 bl2Var2 = this.C;
        if (bl2Var2 != null) {
            o27 o27Var2 = this.d;
            o27 o27Var3 = this.v;
            if (o27Var3 == null) {
                vce.b("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (o27Var2 == o27Var3 || o27Var2 == this.w) {
                bl2Var2.i();
                return;
            }
            int i2 = my4Var.c == 1 ? 2 : 0;
            int i3 = my4Var.b;
            int i4 = my4Var.a;
            String str = (String) my4Var.e;
            w37 w37Var = (w37) bl2Var2.b;
            if (w37Var != null) {
                h24 h24Var = (h24) bl2Var2.c;
                if (h24Var != null && i2 == 0 && i3 == 0) {
                    h24Var.c = i4;
                    nlf.a(h24Var.b(), i4);
                } else {
                    h24 h24Var2 = new h24(i2, i3, i4, bl2Var2, str);
                    bl2Var2.c = h24Var2;
                    ((j37) w37Var.b).a.setPlaybackToRemote(h24Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((ys4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(n27 n27Var, ys4 ys4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        ys4 ys4Var2 = n27Var.e;
        ArrayList arrayList = n27Var.b;
        if (ys4Var2 != ys4Var) {
            n27Var.e = ys4Var;
            ArrayList arrayList2 = this.j;
            j75 j75Var = this.a;
            if (ys4Var != null) {
                List list = ys4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    j17 j17Var = (j17) list.get(i2);
                    if (j17Var != null && j17Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    j17 j17Var2 = (j17) it2.next();
                    if (j17Var2 == null || !j17Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + j17Var2);
                    } else {
                        String d = j17Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((o27) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            o27 o27Var = new o27(n27Var, d, b(n27Var, d), j17Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, o27Var);
                            arrayList2.add(o27Var);
                            if (j17Var2.c().isEmpty()) {
                                o27Var.i(j17Var2);
                                j75Var.b(yv7.f4, o27Var);
                            } else {
                                arrayList3.add(new n68(o27Var, j17Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + j17Var2);
                            } else {
                                o27 o27Var2 = (o27) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!j17Var2.c().isEmpty()) {
                                    arrayList4.add(new n68(o27Var2, j17Var2));
                                } else if (n(o27Var2, j17Var2) != 0 && o27Var2 == this.d) {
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
                    n68 n68Var = (n68) obj;
                    o27 o27Var3 = (o27) n68Var.a;
                    o27Var3.i((j17) n68Var.b);
                    j75Var.b(yv7.f4, o27Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    n68 n68Var2 = (n68) obj2;
                    o27 o27Var4 = (o27) n68Var2.a;
                    if (n(o27Var4, (j17) n68Var2.b) != 0 && o27Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    o27 o27Var5 = (o27) arrayList.get(size);
                    o27Var5.i(null);
                    arrayList2.remove(o27Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    j75Var.b(yv7.g4, (o27) arrayList.remove(size2));
                }
                j75Var.b(515, n27Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + ys4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            j75Var.b(515, n27Var);
        }
    }

    public final int n(o27 o27Var, j17 j17Var) {
        int i = o27Var.i(j17Var);
        if (i != 0) {
            int i2 = i & 1;
            j75 j75Var = this.a;
            if (i2 != 0) {
                j75Var.b(yv7.h4, o27Var);
            }
            if ((i & 2) != 0) {
                j75Var.b(yv7.i4, o27Var);
            }
            if ((i & 4) != 0) {
                j75Var.b(yv7.j4, o27Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        o27 o27Var = this.v;
        if (o27Var != null && !o27Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        o27 o27Var2 = this.v;
        vn8 vn8Var = this.s;
        ArrayList arrayList = this.j;
        if (o27Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                o27 o27Var3 = (o27) obj;
                if (o27Var3.c() == vn8Var && o27Var3.b.equals("DEFAULT_ROUTE") && o27Var3.f()) {
                    this.v = o27Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        o27 o27Var4 = this.w;
        if (o27Var4 != null && !o27Var4.f()) {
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
                o27 o27Var5 = (o27) obj2;
                if (o27Var5.c() == vn8Var && o27Var5.m("android.media.intent.category.LIVE_AUDIO") && !o27Var5.m("android.media.intent.category.LIVE_VIDEO") && o27Var5.f()) {
                    this.w = o27Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        o27 o27Var6 = this.d;
        if (o27Var6 == null || !o27Var6.g) {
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
