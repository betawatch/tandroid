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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class t55 {
    public static final /* synthetic */ int F = 0;
    public h17 A;
    public int B;
    public jp3 C;
    public s37 D;
    public final t64 E;
    public final sh3 c;
    public j27 d;
    public b27 e;
    public frd f;
    public h27 g;
    public final Context h;
    public final gx4 n;
    public final ul4 o;
    public final boolean p;
    public final boolean q;
    public m07 r;
    public final bo8 s;
    public final gh2 t;
    public n27 u;
    public j27 v;
    public j27 w;
    public j27 x;
    public a27 y;
    public h17 z;
    public final q55 a = new q55(this);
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
    public t55(Context context) {
        boolean z;
        c27 c27Var;
        sh3 sh3Var;
        gx4 gx4Var = new gx4();
        gx4Var.c = 0;
        gx4Var.d = 3;
        this.n = gx4Var;
        this.o = new ul4((Object) this, (byte) 6);
        this.E = new t64(this);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = p67.b;
            Intent intent = new Intent(context, (Class<?>) p67.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = xqb.b;
                Intent intent2 = new Intent(context, (Class<?>) xqb.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new m07(context, new pd3(this, (byte) 11));
                byte b = 24;
                bo8 xn8Var = i < 24 ? new xn8(context, this) : new bo8(context, this);
                this.s = xn8Var;
                il4 il4Var = new il4(this, b);
                gh2 gh2Var = new gh2();
                gh2Var.d = new Handler(Looper.getMainLooper());
                gh2Var.e = il4Var;
                this.t = gh2Var;
                a(xn8Var, true);
                c27Var = this.r;
                if (c27Var != null) {
                    a(c27Var, true);
                }
                sh3Var = new sh3(context, this);
                this.c = sh3Var;
                Handler handler = (Handler) sh3Var.d;
                if (sh3Var.a) {
                    sh3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) sh3Var.b).registerReceiver((uk) sh3Var.g, intentFilter, null, handler);
                    handler.post((dd7) sh3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = xqb.b;
        Intent intent22 = new Intent(context, (Class<?>) xqb.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new m07(context, new pd3(this, (byte) 11));
        byte b2 = 24;
        if (i < 24) {
        }
        this.s = xn8Var;
        il4 il4Var2 = new il4(this, b2);
        gh2 gh2Var2 = new gh2();
        gh2Var2.d = new Handler(Looper.getMainLooper());
        gh2Var2.e = il4Var2;
        this.t = gh2Var2;
        a(xn8Var, true);
        c27Var = this.r;
        if (c27Var != null) {
        }
        sh3Var = new sh3(context, this);
        this.c = sh3Var;
        Handler handler2 = (Handler) sh3Var.d;
        if (sh3Var.a) {
        }
    }

    public final void a(c27 c27Var, boolean z) {
        if (d(c27Var) == null) {
            i27 i27Var = new i27(c27Var, z);
            this.l.add(i27Var);
            this.a.b(513, i27Var);
            m(i27Var, (as4) c27Var.n);
            l27.b();
            c27Var.f = this.o;
            c27Var.h(this.z);
        }
    }

    public final String b(i27 i27Var, String str) {
        String flattenToShortString = ((ComponentName) i27Var.d.b).flattenToShortString();
        boolean z = i27Var.c;
        String p = z ? str : go4.p(flattenToShortString, ":", str);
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
                if (((j27) arrayList.get(i)).c.equals(p)) {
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
                        if (((j27) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new d68(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new d68(flattenToShortString, str), p);
        return p;
    }

    public final j27 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            j27 j27Var = (j27) obj;
            if (j27Var != this.v && j27Var.c() == this.s && j27Var.m("android.media.intent.category.LIVE_AUDIO") && !j27Var.m("android.media.intent.category.LIVE_VIDEO") && j27Var.f()) {
                return j27Var;
            }
        }
        return this.v;
    }

    public final i27 d(c27 c27Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            i27 i27Var = (i27) obj;
            if (i27Var.a == c27Var) {
                return i27Var;
            }
        }
        return null;
    }

    public final j27 e() {
        j27 j27Var = this.d;
        if (j27Var != null) {
            return j27Var;
        }
        irb.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        n27 n27Var = this.u;
        return n27Var == null || n27Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<j27> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((j27) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    b27 b27Var = (b27) entry.getValue();
                    b27Var.h(0);
                    b27Var.d();
                    it2.remove();
                }
            }
            for (j27 j27Var : unmodifiableList) {
                if (!hashMap.containsKey(j27Var.c)) {
                    b27 e = j27Var.c().e(j27Var.b, this.d.b);
                    e.e();
                    hashMap.put(j27Var.c, e);
                }
            }
        }
    }

    public final void h(t55 t55Var, j27 j27Var, b27 b27Var, int i, j27 j27Var2, ArrayList arrayList) {
        frd frdVar;
        h27 h27Var = this.g;
        if (h27Var != null) {
            h27Var.a();
            this.g = null;
        }
        h27 h27Var2 = new h27(t55Var, j27Var, b27Var, i, j27Var2, arrayList);
        this.g = h27Var2;
        if (h27Var2.b != 3 || (frdVar = this.f) == null) {
            h27Var2.b();
            return;
        }
        j27 j27Var3 = this.d;
        j27 j27Var4 = (j27) h27Var2.g;
        byte b = 2;
        frd.c.b("Prepare transfer from Route(%s) to Route(%s)", j27Var3, j27Var4);
        hb1 hb1Var = new hb1();
        hb1Var.c = new jm9();
        jb1 jb1Var = new jb1(hb1Var);
        ib1 ib1Var = jb1Var.b;
        hb1Var.b = jb1Var;
        hb1Var.a = gqd.class;
        try {
            hb1Var.a = Boolean.valueOf(frdVar.b.post(new re1(frdVar, j27Var3, j27Var4, hb1Var, (byte) 2)));
        } catch (Exception e) {
            ib1Var.l(e);
        }
        h27 h27Var3 = this.g;
        t55 t55Var2 = (t55) ((WeakReference) h27Var3.j).get();
        if (t55Var2 == null || t55Var2.g != h27Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            h27Var3.a();
        } else {
            if (((jb1) h27Var3.k) != null) {
                irb.b("future is already set");
                return;
            }
            h27Var3.k = jb1Var;
            g27 g27Var = new g27(h27Var3, (byte) 0);
            q55 q55Var = t55Var2.a;
            Objects.requireNonNull(q55Var);
            ib1Var.b(g27Var, new wg2(q55Var, b));
        }
    }

    public final void i(j27 j27Var, int i) {
        if (!this.j.contains(j27Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + j27Var);
        } else {
            if (!j27Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + j27Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                c27 c = j27Var.c();
                m07 m07Var = this.r;
                if (c == m07Var && this.d != j27Var) {
                    m07Var.s(j27Var.b);
                    return;
                }
            }
            j(j27Var, i);
        }
    }

    public final void j(j27 j27Var, int i) {
        as4 as4Var;
        if (this.d == j27Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            a27 a27Var = this.y;
            if (a27Var != null) {
                a27Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (as4Var = j27Var.a.e) != null && as4Var.c) {
            a27 c = j27Var.c().c(j27Var.b);
            if (c != null) {
                Executor g = td.g(this.h);
                t64 t64Var = this.E;
                synchronized (c.a) {
                    if (g == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (t64Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = g;
                    c.c = t64Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        f17 f17Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new y17(c, t64Var, f17Var, arrayList2, (byte) 0));
                    }
                }
                this.x = j27Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + j27Var);
        }
        b27 d = j27Var.c().d(j27Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, j27Var, d, i, null, null);
            return;
        }
        this.d = j27Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(ov7.k4, new d68(null, j27Var));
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
        h17 h17Var;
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
        ((Handler) gh2Var.d).removeCallbacks((il4) gh2Var.e);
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
                        ((Handler) gh2Var.d).postDelayed((il4) gh2Var.e, j3);
                    }
                }
                boolean z4 = gh2Var.c;
                this.B = i4;
                d27 b = z2 ? ak2Var.b() : d27.c;
                d27 b2 = ak2Var.b();
                if (f()) {
                    h17 h17Var2 = this.A;
                    if (h17Var2 != null) {
                        h17Var2.a();
                        if (h17Var2.b.equals(b2)) {
                        }
                    }
                    if (!b2.d() || z4) {
                        h17Var = new h17(b2, z4);
                        this.A = h17Var;
                    } else if (this.A != null) {
                        this.A = null;
                        h17Var = null;
                    }
                    this.r.h(h17Var);
                }
                h17 h17Var3 = this.z;
                if (h17Var3 != null) {
                    h17Var3.a();
                    if (h17Var3.b.equals(b) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!b.d() || z4) {
                    this.z = new h17(b, z4);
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
                    c27 c27Var = ((i27) obj).a;
                    if (c27Var != this.r) {
                        c27Var.h(this.z);
                    }
                }
                return;
            }
            l27 l27Var = (l27) ((WeakReference) arrayList.get(size)).get();
            if (l27Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = l27Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    f27 f27Var = (f27) arrayList3.get(i6);
                    d27 d27Var = f27Var.c;
                    if (d27Var == null) {
                        ei6.j("selector must not be null");
                        return;
                    }
                    ak2Var.a(d27Var.c());
                    long j4 = j;
                    int i7 = (f27Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = f27Var.e;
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
                            i2 = f27Var.d;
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
                    i2 = f27Var.d;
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
        j27 j27Var = this.d;
        if (j27Var == null) {
            jp3 jp3Var = this.C;
            if (jp3Var != null) {
                jp3Var.o();
                return;
            }
            return;
        }
        int i = j27Var.p;
        gx4 gx4Var = this.n;
        gx4Var.a = i;
        gx4Var.b = j27Var.q;
        gx4Var.c = (!j27Var.e() || l27.g()) ? j27Var.o : 0;
        gx4Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            gx4Var.e = m07.p(this.e);
        } else {
            gx4Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((s55) arrayList.get(0)).getClass();
            throw null;
        }
        jp3 jp3Var2 = this.C;
        if (jp3Var2 != null) {
            j27 j27Var2 = this.d;
            j27 j27Var3 = this.v;
            if (j27Var3 == null) {
                irb.b("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (j27Var2 == j27Var3 || j27Var2 == this.w) {
                jp3Var2.o();
                return;
            }
            int i2 = gx4Var.c == 1 ? 2 : 0;
            int i3 = gx4Var.b;
            int i4 = gx4Var.a;
            String str = (String) gx4Var.e;
            s37 s37Var = (s37) jp3Var2.b;
            if (s37Var != null) {
                m14 m14Var = (m14) jp3Var2.c;
                if (m14Var != null && i2 == 0 && i3 == 0) {
                    m14Var.c = i4;
                    myc.a(m14Var.b(), i4);
                } else {
                    m14 m14Var2 = new m14(jp3Var2, i2, i3, i4, str);
                    jp3Var2.c = m14Var2;
                    ((f37) s37Var.b).a.setPlaybackToRemote(m14Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((as4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(i27 i27Var, as4 as4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        as4 as4Var2 = i27Var.e;
        ArrayList arrayList = i27Var.b;
        if (as4Var2 != as4Var) {
            i27Var.e = as4Var;
            ArrayList arrayList2 = this.j;
            q55 q55Var = this.a;
            if (as4Var != null) {
                List list = as4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    f17 f17Var = (f17) list.get(i2);
                    if (f17Var != null && f17Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    f17 f17Var2 = (f17) it2.next();
                    if (f17Var2 == null || !f17Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + f17Var2);
                    } else {
                        String d = f17Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((j27) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            j27 j27Var = new j27(i27Var, d, b(i27Var, d), f17Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, j27Var);
                            arrayList2.add(j27Var);
                            if (f17Var2.c().isEmpty()) {
                                j27Var.i(f17Var2);
                                q55Var.b(ov7.f4, j27Var);
                            } else {
                                arrayList3.add(new d68(j27Var, f17Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + f17Var2);
                            } else {
                                j27 j27Var2 = (j27) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!f17Var2.c().isEmpty()) {
                                    arrayList4.add(new d68(j27Var2, f17Var2));
                                } else if (n(j27Var2, f17Var2) != 0 && j27Var2 == this.d) {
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
                    d68 d68Var = (d68) obj;
                    j27 j27Var3 = (j27) d68Var.a;
                    j27Var3.i((f17) d68Var.b);
                    q55Var.b(ov7.f4, j27Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    d68 d68Var2 = (d68) obj2;
                    j27 j27Var4 = (j27) d68Var2.a;
                    if (n(j27Var4, (f17) d68Var2.b) != 0 && j27Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    j27 j27Var5 = (j27) arrayList.get(size);
                    j27Var5.i(null);
                    arrayList2.remove(j27Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    q55Var.b(ov7.g4, (j27) arrayList.remove(size2));
                }
                q55Var.b(515, i27Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + as4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            q55Var.b(515, i27Var);
        }
    }

    public final int n(j27 j27Var, f17 f17Var) {
        int i = j27Var.i(f17Var);
        if (i != 0) {
            int i2 = i & 1;
            q55 q55Var = this.a;
            if (i2 != 0) {
                q55Var.b(ov7.h4, j27Var);
            }
            if ((i & 2) != 0) {
                q55Var.b(ov7.i4, j27Var);
            }
            if ((i & 4) != 0) {
                q55Var.b(ov7.j4, j27Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        j27 j27Var = this.v;
        if (j27Var != null && !j27Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        j27 j27Var2 = this.v;
        bo8 bo8Var = this.s;
        ArrayList arrayList = this.j;
        if (j27Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                j27 j27Var3 = (j27) obj;
                if (j27Var3.c() == bo8Var && j27Var3.b.equals("DEFAULT_ROUTE") && j27Var3.f()) {
                    this.v = j27Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        j27 j27Var4 = this.w;
        if (j27Var4 != null && !j27Var4.f()) {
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
                j27 j27Var5 = (j27) obj2;
                if (j27Var5.c() == bo8Var && j27Var5.m("android.media.intent.category.LIVE_AUDIO") && !j27Var5.m("android.media.intent.category.LIVE_VIDEO") && j27Var5.f()) {
                    this.w = j27Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        j27 j27Var6 = this.d;
        if (j27Var6 == null || !j27Var6.g) {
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
