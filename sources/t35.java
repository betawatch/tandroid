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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class t35 {
    public static final /* synthetic */ int F = 0;
    public oz6 A;
    public int B;
    public oo3 C;
    public z17 D;
    public final ap3 E;
    public final wg3 c;
    public r07 d;
    public i07 e;
    public wod f;
    public p07 g;
    public final Context h;
    public final lw4 n;
    public final yi4 o;
    public final boolean p;
    public final boolean q;
    public ty6 r;
    public final xl8 s;
    public final pg2 t;
    public v07 u;
    public r07 v;
    public r07 w;
    public r07 x;
    public h07 y;
    public oz6 z;
    public final q35 a = new q35(this);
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
    /* JADX WARN: Removed duplicated region for block: B:15:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t35(Context context) {
        boolean z;
        j07 j07Var;
        wg3 wg3Var;
        lw4 lw4Var = new lw4();
        lw4Var.c = 0;
        lw4Var.d = 3;
        this.n = lw4Var;
        this.o = new yi4((Object) this, (byte) 6);
        this.E = new ap3(this);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = w47.b;
            Intent intent = new Intent(context, (Class<?>) w47.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = mob.b;
                Intent intent2 = new Intent(context, (Class<?>) mob.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new ty6(context, new or3(this));
                xl8 tl8Var = i < 24 ? new tl8(context, this) : new xl8(context, this);
                this.s = tl8Var;
                qk4 qk4Var = new qk4(this, (byte) 23);
                pg2 pg2Var = new pg2();
                pg2Var.d = new Handler(Looper.getMainLooper());
                pg2Var.e = qk4Var;
                this.t = pg2Var;
                a(tl8Var, true);
                j07Var = this.r;
                if (j07Var != null) {
                    a(j07Var, true);
                }
                wg3Var = new wg3(context, this);
                this.c = wg3Var;
                Handler handler = (Handler) wg3Var.d;
                if (wg3Var.a) {
                    wg3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) wg3Var.b).registerReceiver((ik) wg3Var.g, intentFilter, null, handler);
                    handler.post((k97) wg3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = mob.b;
        Intent intent22 = new Intent(context, (Class<?>) mob.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new ty6(context, new or3(this));
        if (i < 24) {
        }
        this.s = tl8Var;
        qk4 qk4Var2 = new qk4(this, (byte) 23);
        pg2 pg2Var2 = new pg2();
        pg2Var2.d = new Handler(Looper.getMainLooper());
        pg2Var2.e = qk4Var2;
        this.t = pg2Var2;
        a(tl8Var, true);
        j07Var = this.r;
        if (j07Var != null) {
        }
        wg3Var = new wg3(context, this);
        this.c = wg3Var;
        Handler handler2 = (Handler) wg3Var.d;
        if (wg3Var.a) {
        }
    }

    public final void a(j07 j07Var, boolean z) {
        if (d(j07Var) == null) {
            q07 q07Var = new q07(j07Var, z);
            this.l.add(q07Var);
            this.a.b(513, q07Var);
            m(q07Var, (hr4) j07Var.n);
            t07.b();
            j07Var.f = this.o;
            j07Var.h(this.z);
        }
    }

    public final String b(q07 q07Var, String str) {
        String flattenToShortString = ((ComponentName) q07Var.d.b).flattenToShortString();
        boolean z = q07Var.c;
        String q = z ? str : tg4.q(flattenToShortString, ":", str);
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
                if (((r07) arrayList.get(i)).c.equals(q)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", a10.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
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
                        if (((r07) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new z38(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new z38(flattenToShortString, str), q);
        return q;
    }

    public final r07 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            r07 r07Var = (r07) obj;
            if (r07Var != this.v && r07Var.c() == this.s && r07Var.m("android.media.intent.category.LIVE_AUDIO") && !r07Var.m("android.media.intent.category.LIVE_VIDEO") && r07Var.f()) {
                return r07Var;
            }
        }
        return this.v;
    }

    public final q07 d(j07 j07Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            q07 q07Var = (q07) obj;
            if (q07Var.a == j07Var) {
                return q07Var;
            }
        }
        return null;
    }

    public final r07 e() {
        r07 r07Var = this.d;
        if (r07Var != null) {
            return r07Var;
        }
        xob.c("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        v07 v07Var = this.u;
        return v07Var == null || v07Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<r07> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((r07) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    i07 i07Var = (i07) entry.getValue();
                    i07Var.h(0);
                    i07Var.d();
                    it2.remove();
                }
            }
            for (r07 r07Var : unmodifiableList) {
                if (!hashMap.containsKey(r07Var.c)) {
                    i07 e = r07Var.c().e(r07Var.b, this.d.b);
                    e.e();
                    hashMap.put(r07Var.c, e);
                }
            }
        }
    }

    public final void h(t35 t35Var, r07 r07Var, i07 i07Var, int i, r07 r07Var2, ArrayList arrayList) {
        wod wodVar;
        p07 p07Var = this.g;
        if (p07Var != null) {
            p07Var.f();
            this.g = null;
        }
        p07 p07Var2 = new p07(t35Var, r07Var, i07Var, i, r07Var2, arrayList);
        this.g = p07Var2;
        if (p07Var2.b != 3 || (wodVar = this.f) == null) {
            p07Var2.m();
            return;
        }
        r07 r07Var3 = this.d;
        r07 r07Var4 = (r07) p07Var2.h;
        byte b = 2;
        wod.c.b("Prepare transfer from Route(%s) to Route(%s)", r07Var3, r07Var4);
        ua1 ua1Var = new ua1();
        ua1Var.c = new jk9();
        wa1 wa1Var = new wa1(ua1Var);
        va1 va1Var = wa1Var.b;
        ua1Var.b = wa1Var;
        ua1Var.a = xnd.class;
        try {
            ua1Var.a = Boolean.valueOf(wodVar.b.post(new ee1(wodVar, r07Var3, r07Var4, ua1Var, (byte) 2)));
        } catch (Exception e) {
            va1Var.l(e);
        }
        p07 p07Var3 = this.g;
        t35 t35Var2 = (t35) ((WeakReference) p07Var3.s).get();
        if (t35Var2 == null || t35Var2.g != p07Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            p07Var3.f();
        } else {
            if (((wa1) p07Var3.w) != null) {
                xob.c("future is already set");
                return;
            }
            p07Var3.w = wa1Var;
            o07 o07Var = new o07(p07Var3, (byte) 0);
            q35 q35Var = t35Var2.a;
            Objects.requireNonNull(q35Var);
            va1Var.b(o07Var, new fg2(q35Var, b));
        }
    }

    public final void i(r07 r07Var, int i) {
        if (!this.j.contains(r07Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + r07Var);
        } else {
            if (!r07Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + r07Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                j07 c = r07Var.c();
                ty6 ty6Var = this.r;
                if (c == ty6Var && this.d != r07Var) {
                    ty6Var.s(r07Var.b);
                    return;
                }
            }
            j(r07Var, i);
        }
    }

    public final void j(r07 r07Var, int i) {
        hr4 hr4Var;
        if (this.d == r07Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            h07 h07Var = this.y;
            if (h07Var != null) {
                h07Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (hr4Var = r07Var.a.e) != null && hr4Var.c) {
            h07 c = r07Var.c().c(r07Var.b);
            if (c != null) {
                Executor g = es.g(this.h);
                ap3 ap3Var = this.E;
                synchronized (c.a) {
                    if (g == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (ap3Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = g;
                    c.c = ap3Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        mz6 mz6Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new f07(c, ap3Var, mz6Var, arrayList2, (byte) 0));
                    }
                }
                this.x = r07Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + r07Var);
        }
        i07 d = r07Var.c().d(r07Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, r07Var, d, i, null, null);
            return;
        }
        this.d = r07Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(rt7.k4, new z38(null, r07Var));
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
        oz6 oz6Var;
        int i;
        boolean z;
        int i2;
        k07 k07Var = new k07();
        pg2 pg2Var = this.t;
        long j = 0;
        pg2Var.a = 0L;
        int i3 = 0;
        pg2Var.c = false;
        pg2Var.b = SystemClock.elapsedRealtime();
        ((Handler) pg2Var.d).removeCallbacks((qk4) pg2Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (pg2Var.c) {
                    long j3 = pg2Var.a;
                    if (j3 > j2) {
                        ((Handler) pg2Var.d).postDelayed((qk4) pg2Var.e, j3);
                    }
                }
                boolean z4 = pg2Var.c;
                this.B = i4;
                l07 g = z2 ? k07Var.g() : l07.c;
                l07 g2 = k07Var.g();
                if (f()) {
                    oz6 oz6Var2 = this.A;
                    if (oz6Var2 != null) {
                        oz6Var2.a();
                        if (oz6Var2.b.equals(g2)) {
                        }
                    }
                    if (!g2.d() || z4) {
                        oz6Var = new oz6(g2, z4);
                        this.A = oz6Var;
                    } else if (this.A != null) {
                        this.A = null;
                        oz6Var = null;
                    }
                    this.r.h(oz6Var);
                }
                oz6 oz6Var3 = this.z;
                if (oz6Var3 != null) {
                    oz6Var3.a();
                    if (oz6Var3.b.equals(g) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!g.d() || z4) {
                    this.z = new oz6(g, z4);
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
                    j07 j07Var = ((q07) obj).a;
                    if (j07Var != this.r) {
                        j07Var.h(this.z);
                    }
                }
                return;
            }
            t07 t07Var = (t07) ((WeakReference) arrayList.get(size)).get();
            if (t07Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = t07Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    n07 n07Var = (n07) arrayList3.get(i6);
                    l07 l07Var = n07Var.c;
                    if (l07Var == null) {
                        zf6.i("selector must not be null");
                        return;
                    }
                    k07Var.f(l07Var.c());
                    long j4 = j;
                    int i7 = (n07Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = n07Var.e;
                    if (i7 == 0) {
                        pg2Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = pg2Var.b;
                        if (j6 - j5 < 30000) {
                            pg2Var.a = Math.max(pg2Var.a, (j5 + 30000) - j6);
                            z = true;
                            pg2Var.c = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = n07Var.d;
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
                    i2 = n07Var.d;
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
        r07 r07Var = this.d;
        if (r07Var == null) {
            oo3 oo3Var = this.C;
            if (oo3Var != null) {
                oo3Var.o();
                return;
            }
            return;
        }
        int i = r07Var.p;
        lw4 lw4Var = this.n;
        lw4Var.a = i;
        lw4Var.b = r07Var.q;
        lw4Var.c = (!r07Var.e() || t07.g()) ? r07Var.o : 0;
        lw4Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            lw4Var.e = ty6.p(this.e);
        } else {
            lw4Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((s35) arrayList.get(0)).getClass();
            throw null;
        }
        oo3 oo3Var2 = this.C;
        if (oo3Var2 != null) {
            r07 r07Var2 = this.d;
            r07 r07Var3 = this.v;
            if (r07Var3 == null) {
                xob.c("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (r07Var2 == r07Var3 || r07Var2 == this.w) {
                oo3Var2.o();
                return;
            }
            int i2 = lw4Var.c == 1 ? 2 : 0;
            int i3 = lw4Var.b;
            int i4 = lw4Var.a;
            String str = (String) lw4Var.e;
            z17 z17Var = (z17) oo3Var2.b;
            if (z17Var != null) {
                s04 s04Var = (s04) oo3Var2.c;
                if (s04Var != null && i2 == 0 && i3 == 0) {
                    s04Var.c = i4;
                    bwc.a(s04Var.b(), i4);
                } else {
                    s04 s04Var2 = new s04(oo3Var2, i2, i3, i4, str);
                    oo3Var2.c = s04Var2;
                    ((m17) z17Var.b).a.setPlaybackToRemote(s04Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((hr4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(q07 q07Var, hr4 hr4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        hr4 hr4Var2 = q07Var.e;
        ArrayList arrayList = q07Var.b;
        if (hr4Var2 != hr4Var) {
            q07Var.e = hr4Var;
            ArrayList arrayList2 = this.j;
            q35 q35Var = this.a;
            if (hr4Var != null) {
                List list = hr4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    mz6 mz6Var = (mz6) list.get(i2);
                    if (mz6Var != null && mz6Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    mz6 mz6Var2 = (mz6) it2.next();
                    if (mz6Var2 == null || !mz6Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + mz6Var2);
                    } else {
                        String d = mz6Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((r07) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            r07 r07Var = new r07(q07Var, d, b(q07Var, d), mz6Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, r07Var);
                            arrayList2.add(r07Var);
                            if (mz6Var2.c().isEmpty()) {
                                r07Var.i(mz6Var2);
                                q35Var.b(rt7.f4, r07Var);
                            } else {
                                arrayList3.add(new z38(r07Var, mz6Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + mz6Var2);
                            } else {
                                r07 r07Var2 = (r07) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!mz6Var2.c().isEmpty()) {
                                    arrayList4.add(new z38(r07Var2, mz6Var2));
                                } else if (n(r07Var2, mz6Var2) != 0 && r07Var2 == this.d) {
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
                    z38 z38Var = (z38) obj;
                    r07 r07Var3 = (r07) z38Var.a;
                    r07Var3.i((mz6) z38Var.b);
                    q35Var.b(rt7.f4, r07Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    z38 z38Var2 = (z38) obj2;
                    r07 r07Var4 = (r07) z38Var2.a;
                    if (n(r07Var4, (mz6) z38Var2.b) != 0 && r07Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    r07 r07Var5 = (r07) arrayList.get(size);
                    r07Var5.i(null);
                    arrayList2.remove(r07Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    q35Var.b(rt7.g4, (r07) arrayList.remove(size2));
                }
                q35Var.b(515, q07Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + hr4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            q35Var.b(515, q07Var);
        }
    }

    public final int n(r07 r07Var, mz6 mz6Var) {
        int i = r07Var.i(mz6Var);
        if (i != 0) {
            int i2 = i & 1;
            q35 q35Var = this.a;
            if (i2 != 0) {
                q35Var.b(rt7.h4, r07Var);
            }
            if ((i & 2) != 0) {
                q35Var.b(rt7.i4, r07Var);
            }
            if ((i & 4) != 0) {
                q35Var.b(rt7.j4, r07Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        r07 r07Var = this.v;
        if (r07Var != null && !r07Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        r07 r07Var2 = this.v;
        xl8 xl8Var = this.s;
        ArrayList arrayList = this.j;
        if (r07Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                r07 r07Var3 = (r07) obj;
                if (r07Var3.c() == xl8Var && r07Var3.b.equals("DEFAULT_ROUTE") && r07Var3.f()) {
                    this.v = r07Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        r07 r07Var4 = this.w;
        if (r07Var4 != null && !r07Var4.f()) {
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
                r07 r07Var5 = (r07) obj2;
                if (r07Var5.c() == xl8Var && r07Var5.m("android.media.intent.category.LIVE_AUDIO") && !r07Var5.m("android.media.intent.category.LIVE_VIDEO") && r07Var5.f()) {
                    this.w = r07Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        r07 r07Var6 = this.d;
        if (r07Var6 == null || !r07Var6.g) {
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
