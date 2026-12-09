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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class e55 {
    public static final /* synthetic */ int F = 0;
    public z07 A;
    public int B;
    public xo3 C;
    public j37 D;
    public final cv4 E;
    public final hh3 c;
    public b27 d;
    public t17 e;
    public upd f;
    public z17 g;
    public final Context h;
    public final vw4 n;
    public final wr3 o;
    public final boolean p;
    public final boolean q;
    public d07 r;
    public final ln8 s;
    public final yg2 t;
    public f27 u;
    public b27 v;
    public b27 w;
    public b27 x;
    public s17 y;
    public z07 z;
    public final b55 a = new b55(this);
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
    public e55(Context context) {
        boolean z;
        u17 u17Var;
        hh3 hh3Var;
        vw4 vw4Var = new vw4();
        vw4Var.c = 0;
        vw4Var.d = 3;
        this.n = vw4Var;
        this.o = new wr3((Object) this, (byte) 8);
        this.E = new cv4(this);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = g67.b;
            Intent intent = new Intent(context, (Class<?>) g67.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = qpb.b;
                Intent intent2 = new Intent(context, (Class<?>) qpb.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new d07(context, new tm4((Object) this, (byte) 5));
                ln8 hn8Var = i < 24 ? new hn8(context, this) : new ln8(context, this);
                this.s = hn8Var;
                ok4 ok4Var = new ok4(this, (byte) 27);
                yg2 yg2Var = new yg2();
                yg2Var.d = new Handler(Looper.getMainLooper());
                yg2Var.e = ok4Var;
                this.t = yg2Var;
                a(hn8Var, true);
                u17Var = this.r;
                if (u17Var != null) {
                    a(u17Var, true);
                }
                hh3Var = new hh3(context, this);
                this.c = hh3Var;
                Handler handler = (Handler) hh3Var.d;
                if (hh3Var.a) {
                    hh3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) hh3Var.b).registerReceiver((uk) hh3Var.g, intentFilter, null, handler);
                    handler.post((va7) hh3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = qpb.b;
        Intent intent22 = new Intent(context, (Class<?>) qpb.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new d07(context, new tm4((Object) this, (byte) 5));
        if (i < 24) {
        }
        this.s = hn8Var;
        ok4 ok4Var2 = new ok4(this, (byte) 27);
        yg2 yg2Var2 = new yg2();
        yg2Var2.d = new Handler(Looper.getMainLooper());
        yg2Var2.e = ok4Var2;
        this.t = yg2Var2;
        a(hn8Var, true);
        u17Var = this.r;
        if (u17Var != null) {
        }
        hh3Var = new hh3(context, this);
        this.c = hh3Var;
        Handler handler2 = (Handler) hh3Var.d;
        if (hh3Var.a) {
        }
    }

    public final void a(u17 u17Var, boolean z) {
        if (d(u17Var) == null) {
            a27 a27Var = new a27(u17Var, z);
            this.l.add(a27Var);
            this.a.b(513, a27Var);
            m(a27Var, (pr4) u17Var.n);
            d27.b();
            u17Var.f = this.o;
            u17Var.h(this.z);
        }
    }

    public final String b(a27 a27Var, String str) {
        String flattenToShortString = ((ComponentName) a27Var.d.b).flattenToShortString();
        boolean z = a27Var.c;
        String p = z ? str : bh4.p(flattenToShortString, ":", str);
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
                if (((b27) arrayList.get(i)).c.equals(p)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", k10.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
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
                        if (((b27) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new n58(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new n58(flattenToShortString, str), p);
        return p;
    }

    public final b27 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b27 b27Var = (b27) obj;
            if (b27Var != this.v && b27Var.c() == this.s && b27Var.m("android.media.intent.category.LIVE_AUDIO") && !b27Var.m("android.media.intent.category.LIVE_VIDEO") && b27Var.f()) {
                return b27Var;
            }
        }
        return this.v;
    }

    public final a27 d(u17 u17Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            a27 a27Var = (a27) obj;
            if (a27Var.a == u17Var) {
                return a27Var;
            }
        }
        return null;
    }

    public final b27 e() {
        b27 b27Var = this.d;
        if (b27Var != null) {
            return b27Var;
        }
        bqb.d("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        f27 f27Var = this.u;
        return f27Var == null || f27Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<b27> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((b27) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    t17 t17Var = (t17) entry.getValue();
                    t17Var.h(0);
                    t17Var.d();
                    it2.remove();
                }
            }
            for (b27 b27Var : unmodifiableList) {
                if (!hashMap.containsKey(b27Var.c)) {
                    t17 e = b27Var.c().e(b27Var.b, this.d.b);
                    e.e();
                    hashMap.put(b27Var.c, e);
                }
            }
        }
    }

    public final void h(e55 e55Var, b27 b27Var, t17 t17Var, int i, b27 b27Var2, ArrayList arrayList) {
        upd updVar;
        z17 z17Var = this.g;
        if (z17Var != null) {
            z17Var.d();
            this.g = null;
        }
        z17 z17Var2 = new z17(e55Var, b27Var, t17Var, i, b27Var2, arrayList);
        this.g = z17Var2;
        if (z17Var2.b != 3 || (updVar = this.f) == null) {
            z17Var2.m();
            return;
        }
        b27 b27Var3 = this.d;
        b27 b27Var4 = (b27) z17Var2.h;
        byte b = 2;
        upd.c.b("Prepare transfer from Route(%s) to Route(%s)", b27Var3, b27Var4);
        eb1 eb1Var = new eb1();
        eb1Var.c = new ol9();
        gb1 gb1Var = new gb1(eb1Var);
        fb1 fb1Var = gb1Var.b;
        eb1Var.b = gb1Var;
        eb1Var.a = vod.class;
        try {
            eb1Var.a = Boolean.valueOf(updVar.b.post(new oe1(updVar, b27Var3, b27Var4, eb1Var, (byte) 2)));
        } catch (Exception e) {
            fb1Var.l(e);
        }
        z17 z17Var3 = this.g;
        e55 e55Var2 = (e55) ((WeakReference) z17Var3.s).get();
        if (e55Var2 == null || e55Var2.g != z17Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            z17Var3.d();
        } else {
            if (((gb1) z17Var3.w) != null) {
                bqb.d("future is already set");
                return;
            }
            z17Var3.w = gb1Var;
            y17 y17Var = new y17(z17Var3, (byte) 0);
            b55 b55Var = e55Var2.a;
            Objects.requireNonNull(b55Var);
            fb1Var.b(y17Var, new og2(b55Var, b));
        }
    }

    public final void i(b27 b27Var, int i) {
        if (!this.j.contains(b27Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + b27Var);
        } else {
            if (!b27Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + b27Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                u17 c = b27Var.c();
                d07 d07Var = this.r;
                if (c == d07Var && this.d != b27Var) {
                    d07Var.s(b27Var.b);
                    return;
                }
            }
            j(b27Var, i);
        }
    }

    public final void j(b27 b27Var, int i) {
        pr4 pr4Var;
        if (this.d == b27Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            s17 s17Var = this.y;
            if (s17Var != null) {
                s17Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (pr4Var = b27Var.a.e) != null && pr4Var.c) {
            s17 c = b27Var.c().c(b27Var.b);
            if (c != null) {
                Executor g = td.g(this.h);
                cv4 cv4Var = this.E;
                synchronized (c.a) {
                    if (g == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (cv4Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = g;
                    c.c = cv4Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        x07 x07Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new q17(c, cv4Var, x07Var, arrayList2, (byte) 0));
                    }
                }
                this.x = b27Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + b27Var);
        }
        t17 d = b27Var.c().d(b27Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, b27Var, d, i, null, null);
            return;
        }
        this.d = b27Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(dv7.k4, new n58(null, b27Var));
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
        z07 z07Var;
        int i;
        boolean z;
        int i2;
        oj2 oj2Var = new oj2();
        yg2 yg2Var = this.t;
        long j = 0;
        yg2Var.a = 0L;
        int i3 = 0;
        yg2Var.c = false;
        yg2Var.b = SystemClock.elapsedRealtime();
        ((Handler) yg2Var.d).removeCallbacks((ok4) yg2Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (yg2Var.c) {
                    long j3 = yg2Var.a;
                    if (j3 > j2) {
                        ((Handler) yg2Var.d).postDelayed((ok4) yg2Var.e, j3);
                    }
                }
                boolean z4 = yg2Var.c;
                this.B = i4;
                v17 b = z2 ? oj2Var.b() : v17.c;
                v17 b2 = oj2Var.b();
                if (f()) {
                    z07 z07Var2 = this.A;
                    if (z07Var2 != null) {
                        z07Var2.a();
                        if (z07Var2.b.equals(b2)) {
                        }
                    }
                    if (!b2.d() || z4) {
                        z07Var = new z07(b2, z4);
                        this.A = z07Var;
                    } else if (this.A != null) {
                        this.A = null;
                        z07Var = null;
                    }
                    this.r.h(z07Var);
                }
                z07 z07Var3 = this.z;
                if (z07Var3 != null) {
                    z07Var3.a();
                    if (z07Var3.b.equals(b) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!b.d() || z4) {
                    this.z = new z07(b, z4);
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
                    u17 u17Var = ((a27) obj).a;
                    if (u17Var != this.r) {
                        u17Var.h(this.z);
                    }
                }
                return;
            }
            d27 d27Var = (d27) ((WeakReference) arrayList.get(size)).get();
            if (d27Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = d27Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    x17 x17Var = (x17) arrayList3.get(i6);
                    v17 v17Var = x17Var.c;
                    if (v17Var == null) {
                        jh6.j("selector must not be null");
                        return;
                    }
                    oj2Var.a(v17Var.c());
                    long j4 = j;
                    int i7 = (x17Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = x17Var.e;
                    if (i7 == 0) {
                        yg2Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = yg2Var.b;
                        if (j6 - j5 < 30000) {
                            yg2Var.a = Math.max(yg2Var.a, (j5 + 30000) - j6);
                            z = true;
                            yg2Var.c = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = x17Var.d;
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
                    i2 = x17Var.d;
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
        b27 b27Var = this.d;
        if (b27Var == null) {
            xo3 xo3Var = this.C;
            if (xo3Var != null) {
                xo3Var.o();
                return;
            }
            return;
        }
        int i = b27Var.p;
        vw4 vw4Var = this.n;
        vw4Var.a = i;
        vw4Var.b = b27Var.q;
        vw4Var.c = (!b27Var.e() || d27.g()) ? b27Var.o : 0;
        vw4Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            vw4Var.e = d07.p(this.e);
        } else {
            vw4Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((d55) arrayList.get(0)).getClass();
            throw null;
        }
        xo3 xo3Var2 = this.C;
        if (xo3Var2 != null) {
            b27 b27Var2 = this.d;
            b27 b27Var3 = this.v;
            if (b27Var3 == null) {
                bqb.d("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (b27Var2 == b27Var3 || b27Var2 == this.w) {
                xo3Var2.o();
                return;
            }
            int i2 = vw4Var.c == 1 ? 2 : 0;
            int i3 = vw4Var.b;
            int i4 = vw4Var.a;
            String str = (String) vw4Var.e;
            j37 j37Var = (j37) xo3Var2.b;
            if (j37Var != null) {
                b14 b14Var = (b14) xo3Var2.c;
                if (b14Var != null && i2 == 0 && i3 == 0) {
                    b14Var.c = i4;
                    cxc.a(b14Var.b(), i4);
                } else {
                    b14 b14Var2 = new b14(xo3Var2, i2, i3, i4, str);
                    xo3Var2.c = b14Var2;
                    ((w27) j37Var.b).a.setPlaybackToRemote(b14Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((pr4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(a27 a27Var, pr4 pr4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        pr4 pr4Var2 = a27Var.e;
        ArrayList arrayList = a27Var.b;
        if (pr4Var2 != pr4Var) {
            a27Var.e = pr4Var;
            ArrayList arrayList2 = this.j;
            b55 b55Var = this.a;
            if (pr4Var != null) {
                List list = pr4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    x07 x07Var = (x07) list.get(i2);
                    if (x07Var != null && x07Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    x07 x07Var2 = (x07) it2.next();
                    if (x07Var2 == null || !x07Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + x07Var2);
                    } else {
                        String d = x07Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((b27) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            b27 b27Var = new b27(a27Var, d, b(a27Var, d), x07Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, b27Var);
                            arrayList2.add(b27Var);
                            if (x07Var2.c().isEmpty()) {
                                b27Var.i(x07Var2);
                                b55Var.b(dv7.f4, b27Var);
                            } else {
                                arrayList3.add(new n58(b27Var, x07Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + x07Var2);
                            } else {
                                b27 b27Var2 = (b27) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!x07Var2.c().isEmpty()) {
                                    arrayList4.add(new n58(b27Var2, x07Var2));
                                } else if (n(b27Var2, x07Var2) != 0 && b27Var2 == this.d) {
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
                    n58 n58Var = (n58) obj;
                    b27 b27Var3 = (b27) n58Var.a;
                    b27Var3.i((x07) n58Var.b);
                    b55Var.b(dv7.f4, b27Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    n58 n58Var2 = (n58) obj2;
                    b27 b27Var4 = (b27) n58Var2.a;
                    if (n(b27Var4, (x07) n58Var2.b) != 0 && b27Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    b27 b27Var5 = (b27) arrayList.get(size);
                    b27Var5.i(null);
                    arrayList2.remove(b27Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    b55Var.b(dv7.g4, (b27) arrayList.remove(size2));
                }
                b55Var.b(515, a27Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + pr4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            b55Var.b(515, a27Var);
        }
    }

    public final int n(b27 b27Var, x07 x07Var) {
        int i = b27Var.i(x07Var);
        if (i != 0) {
            int i2 = i & 1;
            b55 b55Var = this.a;
            if (i2 != 0) {
                b55Var.b(dv7.h4, b27Var);
            }
            if ((i & 2) != 0) {
                b55Var.b(dv7.i4, b27Var);
            }
            if ((i & 4) != 0) {
                b55Var.b(dv7.j4, b27Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        b27 b27Var = this.v;
        if (b27Var != null && !b27Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        b27 b27Var2 = this.v;
        ln8 ln8Var = this.s;
        ArrayList arrayList = this.j;
        if (b27Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                b27 b27Var3 = (b27) obj;
                if (b27Var3.c() == ln8Var && b27Var3.b.equals("DEFAULT_ROUTE") && b27Var3.f()) {
                    this.v = b27Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        b27 b27Var4 = this.w;
        if (b27Var4 != null && !b27Var4.f()) {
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
                b27 b27Var5 = (b27) obj2;
                if (b27Var5.c() == ln8Var && b27Var5.m("android.media.intent.category.LIVE_AUDIO") && !b27Var5.m("android.media.intent.category.LIVE_VIDEO") && b27Var5.f()) {
                    this.w = b27Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        b27 b27Var6 = this.d;
        if (b27Var6 == null || !b27Var6.g) {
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
