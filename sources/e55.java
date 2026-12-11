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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class e55 {
    public static final /* synthetic */ int F = 0;
    public n07 A;
    public int B;
    public wo3 C;
    public x27 D;
    public final av4 E;
    public final gh3 c;
    public p17 d;
    public h17 e;
    public npd f;
    public n17 g;
    public final Context h;
    public final tw4 n;
    public final dd3 o;
    public final boolean p;
    public final boolean q;
    public rz6 r;
    public final bn8 s;
    public final xg2 t;
    public t17 u;
    public p17 v;
    public p17 w;
    public p17 x;
    public g17 y;
    public n07 z;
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

    /* JADX WARN: Removed duplicated region for block: B:12:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e55(Context context) {
        boolean z;
        i17 i17Var;
        gh3 gh3Var;
        tw4 tw4Var = new tw4();
        tw4Var.c = 0;
        tw4Var.d = 3;
        this.n = tw4Var;
        this.o = new dd3((Object) this, (byte) 10);
        this.E = new av4(this);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = u57.b;
            Intent intent = new Intent(context, (Class<?>) u57.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = mpb.b;
                Intent intent2 = new Intent(context, (Class<?>) mpb.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new rz6(context, new w64((Object) this, (byte) 8));
                byte b = 24;
                bn8 xm8Var = i < 24 ? new xm8(context, this) : new bn8(context, this);
                this.s = xm8Var;
                wk4 wk4Var = new wk4(this, b);
                xg2 xg2Var = new xg2();
                xg2Var.d = new Handler(Looper.getMainLooper());
                xg2Var.e = wk4Var;
                this.t = xg2Var;
                a(xm8Var, true);
                i17Var = this.r;
                if (i17Var != null) {
                    a(i17Var, true);
                }
                gh3Var = new gh3(context, this);
                this.c = gh3Var;
                Handler handler = (Handler) gh3Var.d;
                if (gh3Var.a) {
                    gh3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) gh3Var.b).registerReceiver((tk) gh3Var.g, intentFilter, null, handler);
                    handler.post((ic7) gh3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = mpb.b;
        Intent intent22 = new Intent(context, (Class<?>) mpb.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new rz6(context, new w64((Object) this, (byte) 8));
        byte b2 = 24;
        if (i < 24) {
        }
        this.s = xm8Var;
        wk4 wk4Var2 = new wk4(this, b2);
        xg2 xg2Var2 = new xg2();
        xg2Var2.d = new Handler(Looper.getMainLooper());
        xg2Var2.e = wk4Var2;
        this.t = xg2Var2;
        a(xm8Var, true);
        i17Var = this.r;
        if (i17Var != null) {
        }
        gh3Var = new gh3(context, this);
        this.c = gh3Var;
        Handler handler2 = (Handler) gh3Var.d;
        if (gh3Var.a) {
        }
    }

    public final void a(i17 i17Var, boolean z) {
        if (d(i17Var) == null) {
            o17 o17Var = new o17(i17Var, z);
            this.l.add(o17Var);
            this.a.b(513, o17Var);
            m(o17Var, (nr4) i17Var.n);
            r17.b();
            i17Var.f = this.o;
            i17Var.h(this.z);
        }
    }

    public final String b(o17 o17Var, String str) {
        String flattenToShortString = ((ComponentName) o17Var.d.b).flattenToShortString();
        boolean z = o17Var.c;
        String p = z ? str : ah4.p(flattenToShortString, ":", str);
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
                if (((p17) arrayList.get(i)).c.equals(p)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", j10.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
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
                        if (((p17) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new c58(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new c58(flattenToShortString, str), p);
        return p;
    }

    public final p17 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p17 p17Var = (p17) obj;
            if (p17Var != this.v && p17Var.c() == this.s && p17Var.m("android.media.intent.category.LIVE_AUDIO") && !p17Var.m("android.media.intent.category.LIVE_VIDEO") && p17Var.f()) {
                return p17Var;
            }
        }
        return this.v;
    }

    public final o17 d(i17 i17Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            o17 o17Var = (o17) obj;
            if (o17Var.a == i17Var) {
                return o17Var;
            }
        }
        return null;
    }

    public final p17 e() {
        p17 p17Var = this.d;
        if (p17Var != null) {
            return p17Var;
        }
        xpb.d("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        t17 t17Var = this.u;
        return t17Var == null || t17Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<p17> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((p17) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    h17 h17Var = (h17) entry.getValue();
                    h17Var.h(0);
                    h17Var.d();
                    it2.remove();
                }
            }
            for (p17 p17Var : unmodifiableList) {
                if (!hashMap.containsKey(p17Var.c)) {
                    h17 e = p17Var.c().e(p17Var.b, this.d.b);
                    e.e();
                    hashMap.put(p17Var.c, e);
                }
            }
        }
    }

    public final void h(e55 e55Var, p17 p17Var, h17 h17Var, int i, p17 p17Var2, ArrayList arrayList) {
        npd npdVar;
        n17 n17Var = this.g;
        if (n17Var != null) {
            n17Var.a();
            this.g = null;
        }
        n17 n17Var2 = new n17(e55Var, p17Var, h17Var, i, p17Var2, arrayList);
        this.g = n17Var2;
        if (n17Var2.b != 3 || (npdVar = this.f) == null) {
            n17Var2.b();
            return;
        }
        p17 p17Var3 = this.d;
        p17 p17Var4 = (p17) n17Var2.g;
        byte b = 2;
        npd.c.b("Prepare transfer from Route(%s) to Route(%s)", p17Var3, p17Var4);
        eb1 eb1Var = new eb1();
        eb1Var.c = new gl9();
        gb1 gb1Var = new gb1(eb1Var);
        fb1 fb1Var = gb1Var.b;
        eb1Var.b = gb1Var;
        eb1Var.a = ood.class;
        try {
            eb1Var.a = Boolean.valueOf(npdVar.b.post(new ne1(npdVar, p17Var3, p17Var4, eb1Var, (byte) 2)));
        } catch (Exception e) {
            fb1Var.l(e);
        }
        n17 n17Var3 = this.g;
        e55 e55Var2 = (e55) ((WeakReference) n17Var3.j).get();
        if (e55Var2 == null || e55Var2.g != n17Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            n17Var3.a();
        } else {
            if (((gb1) n17Var3.k) != null) {
                xpb.d("future is already set");
                return;
            }
            n17Var3.k = gb1Var;
            m17 m17Var = new m17(n17Var3, (byte) 0);
            b55 b55Var = e55Var2.a;
            Objects.requireNonNull(b55Var);
            fb1Var.b(m17Var, new ng2(b55Var, b));
        }
    }

    public final void i(p17 p17Var, int i) {
        if (!this.j.contains(p17Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + p17Var);
        } else {
            if (!p17Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + p17Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                i17 c = p17Var.c();
                rz6 rz6Var = this.r;
                if (c == rz6Var && this.d != p17Var) {
                    rz6Var.s(p17Var.b);
                    return;
                }
            }
            j(p17Var, i);
        }
    }

    public final void j(p17 p17Var, int i) {
        nr4 nr4Var;
        if (this.d == p17Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            g17 g17Var = this.y;
            if (g17Var != null) {
                g17Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (nr4Var = p17Var.a.e) != null && nr4Var.c) {
            g17 c = p17Var.c().c(p17Var.b);
            if (c != null) {
                Executor g = sd.g(this.h);
                av4 av4Var = this.E;
                synchronized (c.a) {
                    if (g == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (av4Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = g;
                    c.c = av4Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        l07 l07Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new e17(c, av4Var, l07Var, arrayList2, (byte) 0));
                    }
                }
                this.x = p17Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + p17Var);
        }
        h17 d = p17Var.c().d(p17Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, p17Var, d, i, null, null);
            return;
        }
        this.d = p17Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(ru7.k4, new c58(null, p17Var));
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
        n07 n07Var;
        int i;
        boolean z;
        int i2;
        oj2 oj2Var = new oj2();
        xg2 xg2Var = this.t;
        long j = 0;
        xg2Var.a = 0L;
        int i3 = 0;
        xg2Var.c = false;
        xg2Var.b = SystemClock.elapsedRealtime();
        ((Handler) xg2Var.d).removeCallbacks((wk4) xg2Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (xg2Var.c) {
                    long j3 = xg2Var.a;
                    if (j3 > j2) {
                        ((Handler) xg2Var.d).postDelayed((wk4) xg2Var.e, j3);
                    }
                }
                boolean z4 = xg2Var.c;
                this.B = i4;
                j17 b = z2 ? oj2Var.b() : j17.c;
                j17 b2 = oj2Var.b();
                if (f()) {
                    n07 n07Var2 = this.A;
                    if (n07Var2 != null) {
                        n07Var2.a();
                        if (n07Var2.b.equals(b2)) {
                        }
                    }
                    if (!b2.d() || z4) {
                        n07Var = new n07(b2, z4);
                        this.A = n07Var;
                    } else if (this.A != null) {
                        this.A = null;
                        n07Var = null;
                    }
                    this.r.h(n07Var);
                }
                n07 n07Var3 = this.z;
                if (n07Var3 != null) {
                    n07Var3.a();
                    if (n07Var3.b.equals(b) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!b.d() || z4) {
                    this.z = new n07(b, z4);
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
                    i17 i17Var = ((o17) obj).a;
                    if (i17Var != this.r) {
                        i17Var.h(this.z);
                    }
                }
                return;
            }
            r17 r17Var = (r17) ((WeakReference) arrayList.get(size)).get();
            if (r17Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = r17Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    l17 l17Var = (l17) arrayList3.get(i6);
                    j17 j17Var = l17Var.c;
                    if (j17Var == null) {
                        ih6.i("selector must not be null");
                        return;
                    }
                    oj2Var.a(j17Var.c());
                    long j4 = j;
                    int i7 = (l17Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = l17Var.e;
                    if (i7 == 0) {
                        xg2Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = xg2Var.b;
                        if (j6 - j5 < 30000) {
                            xg2Var.a = Math.max(xg2Var.a, (j5 + 30000) - j6);
                            z = true;
                            xg2Var.c = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = l17Var.d;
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
                    i2 = l17Var.d;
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
        p17 p17Var = this.d;
        if (p17Var == null) {
            wo3 wo3Var = this.C;
            if (wo3Var != null) {
                wo3Var.o();
                return;
            }
            return;
        }
        int i = p17Var.p;
        tw4 tw4Var = this.n;
        tw4Var.a = i;
        tw4Var.b = p17Var.q;
        tw4Var.c = (!p17Var.e() || r17.g()) ? p17Var.o : 0;
        tw4Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            tw4Var.e = rz6.p(this.e);
        } else {
            tw4Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((d55) arrayList.get(0)).getClass();
            throw null;
        }
        wo3 wo3Var2 = this.C;
        if (wo3Var2 != null) {
            p17 p17Var2 = this.d;
            p17 p17Var3 = this.v;
            if (p17Var3 == null) {
                xpb.d("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (p17Var2 == p17Var3 || p17Var2 == this.w) {
                wo3Var2.o();
                return;
            }
            int i2 = tw4Var.c == 1 ? 2 : 0;
            int i3 = tw4Var.b;
            int i4 = tw4Var.a;
            String str = (String) tw4Var.e;
            x27 x27Var = (x27) wo3Var2.b;
            if (x27Var != null) {
                z04 z04Var = (z04) wo3Var2.c;
                if (z04Var != null && i2 == 0 && i3 == 0) {
                    z04Var.c = i4;
                    twc.a(z04Var.b(), i4);
                } else {
                    z04 z04Var2 = new z04(wo3Var2, i2, i3, i4, str);
                    wo3Var2.c = z04Var2;
                    ((k27) x27Var.b).a.setPlaybackToRemote(z04Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((nr4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(o17 o17Var, nr4 nr4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        nr4 nr4Var2 = o17Var.e;
        ArrayList arrayList = o17Var.b;
        if (nr4Var2 != nr4Var) {
            o17Var.e = nr4Var;
            ArrayList arrayList2 = this.j;
            b55 b55Var = this.a;
            if (nr4Var != null) {
                List list = nr4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    l07 l07Var = (l07) list.get(i2);
                    if (l07Var != null && l07Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    l07 l07Var2 = (l07) it2.next();
                    if (l07Var2 == null || !l07Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + l07Var2);
                    } else {
                        String d = l07Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((p17) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            p17 p17Var = new p17(o17Var, d, b(o17Var, d), l07Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, p17Var);
                            arrayList2.add(p17Var);
                            if (l07Var2.c().isEmpty()) {
                                p17Var.i(l07Var2);
                                b55Var.b(ru7.f4, p17Var);
                            } else {
                                arrayList3.add(new c58(p17Var, l07Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + l07Var2);
                            } else {
                                p17 p17Var2 = (p17) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!l07Var2.c().isEmpty()) {
                                    arrayList4.add(new c58(p17Var2, l07Var2));
                                } else if (n(p17Var2, l07Var2) != 0 && p17Var2 == this.d) {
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
                    c58 c58Var = (c58) obj;
                    p17 p17Var3 = (p17) c58Var.a;
                    p17Var3.i((l07) c58Var.b);
                    b55Var.b(ru7.f4, p17Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    c58 c58Var2 = (c58) obj2;
                    p17 p17Var4 = (p17) c58Var2.a;
                    if (n(p17Var4, (l07) c58Var2.b) != 0 && p17Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    p17 p17Var5 = (p17) arrayList.get(size);
                    p17Var5.i(null);
                    arrayList2.remove(p17Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    b55Var.b(ru7.g4, (p17) arrayList.remove(size2));
                }
                b55Var.b(515, o17Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + nr4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            b55Var.b(515, o17Var);
        }
    }

    public final int n(p17 p17Var, l07 l07Var) {
        int i = p17Var.i(l07Var);
        if (i != 0) {
            int i2 = i & 1;
            b55 b55Var = this.a;
            if (i2 != 0) {
                b55Var.b(ru7.h4, p17Var);
            }
            if ((i & 2) != 0) {
                b55Var.b(ru7.i4, p17Var);
            }
            if ((i & 4) != 0) {
                b55Var.b(ru7.j4, p17Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        p17 p17Var = this.v;
        if (p17Var != null && !p17Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        p17 p17Var2 = this.v;
        bn8 bn8Var = this.s;
        ArrayList arrayList = this.j;
        if (p17Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                p17 p17Var3 = (p17) obj;
                if (p17Var3.c() == bn8Var && p17Var3.b.equals("DEFAULT_ROUTE") && p17Var3.f()) {
                    this.v = p17Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        p17 p17Var4 = this.w;
        if (p17Var4 != null && !p17Var4.f()) {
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
                p17 p17Var5 = (p17) obj2;
                if (p17Var5.c() == bn8Var && p17Var5.m("android.media.intent.category.LIVE_AUDIO") && !p17Var5.m("android.media.intent.category.LIVE_VIDEO") && p17Var5.f()) {
                    this.w = p17Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        p17 p17Var6 = this.d;
        if (p17Var6 == null || !p17Var6.g) {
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
