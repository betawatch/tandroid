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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class la5 {
    public static final /* synthetic */ int F = 0;
    public f77 A;
    public int B;
    public re3 C;
    public p97 D;
    public final ah3 E;
    public final hk3 c;
    public h87 d;
    public z77 e;
    public a2e f;
    public f87 g;
    public final Context h;
    public final o15 n;
    public final hn4 o;
    public final boolean p;
    public final boolean q;
    public j67 r;
    public final xu8 s;
    public final ji2 t;
    public l87 u;
    public h87 v;
    public h87 w;
    public h87 x;
    public y77 y;
    public f77 z;
    public final ia5 a = new ia5(this);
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
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public la5(Context context) {
        boolean z;
        a87 a87Var;
        hk3 hk3Var;
        o15 o15Var = new o15();
        o15Var.c = 0;
        o15Var.d = 3;
        this.n = o15Var;
        this.o = new hn4((Object) this, (byte) 6);
        this.E = new ah3(this);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = lc7.b;
            Intent intent = new Intent(context, (Class<?>) lc7.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = mzb.b;
                Intent intent2 = new Intent(context, (Class<?>) mzb.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new j67(context, new br4((Object) this, (byte) 4));
                xu8 tu8Var = i < 24 ? new tu8(context, this) : new xu8(context, this);
                this.s = tu8Var;
                cp4 cp4Var = new cp4(this, (byte) 25);
                ji2 ji2Var = new ji2();
                ji2Var.d = new Handler(Looper.getMainLooper());
                ji2Var.e = cp4Var;
                this.t = ji2Var;
                a(tu8Var, true);
                a87Var = this.r;
                if (a87Var != null) {
                    a(a87Var, true);
                }
                hk3Var = new hk3(context, this);
                this.c = hk3Var;
                Handler handler = (Handler) hk3Var.d;
                if (hk3Var.a) {
                    hk3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) hk3Var.b).registerReceiver((vk) hk3Var.g, intentFilter, null, handler);
                    handler.post((zi7) hk3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = mzb.b;
        Intent intent22 = new Intent(context, (Class<?>) mzb.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new j67(context, new br4((Object) this, (byte) 4));
        if (i < 24) {
        }
        this.s = tu8Var;
        cp4 cp4Var2 = new cp4(this, (byte) 25);
        ji2 ji2Var2 = new ji2();
        ji2Var2.d = new Handler(Looper.getMainLooper());
        ji2Var2.e = cp4Var2;
        this.t = ji2Var2;
        a(tu8Var, true);
        a87Var = this.r;
        if (a87Var != null) {
        }
        hk3Var = new hk3(context, this);
        this.c = hk3Var;
        Handler handler2 = (Handler) hk3Var.d;
        if (hk3Var.a) {
        }
    }

    public final void a(a87 a87Var, boolean z) {
        if (d(a87Var) == null) {
            g87 g87Var = new g87(a87Var, z);
            this.l.add(g87Var);
            this.a.b(513, g87Var);
            m(g87Var, (zv4) a87Var.n);
            j87.b();
            a87Var.f = this.o;
            a87Var.h(this.z);
        }
    }

    public final String b(g87 g87Var, String str) {
        String flattenToShortString = ((ComponentName) g87Var.d.b).flattenToShortString();
        boolean z = g87Var.c;
        String r = z ? str : nk4.r(flattenToShortString, ":", str);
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
                if (((h87) arrayList.get(i)).c.equals(r)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", y40.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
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
                        if (((h87) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new xc8(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new xc8(flattenToShortString, str), r);
        return r;
    }

    public final h87 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h87 h87Var = (h87) obj;
            if (h87Var != this.v && h87Var.c() == this.s && h87Var.m("android.media.intent.category.LIVE_AUDIO") && !h87Var.m("android.media.intent.category.LIVE_VIDEO") && h87Var.f()) {
                return h87Var;
            }
        }
        return this.v;
    }

    public final g87 d(a87 a87Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            g87 g87Var = (g87) obj;
            if (g87Var.a == a87Var) {
                return g87Var;
            }
        }
        return null;
    }

    public final h87 e() {
        h87 h87Var = this.d;
        if (h87Var != null) {
            return h87Var;
        }
        wzb.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        l87 l87Var = this.u;
        return l87Var == null || l87Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<h87> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((h87) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    z77 z77Var = (z77) entry.getValue();
                    z77Var.h(0);
                    z77Var.d();
                    it2.remove();
                }
            }
            for (h87 h87Var : unmodifiableList) {
                if (!hashMap.containsKey(h87Var.c)) {
                    z77 e = h87Var.c().e(h87Var.b, this.d.b);
                    e.e();
                    hashMap.put(h87Var.c, e);
                }
            }
        }
    }

    public final void h(la5 la5Var, h87 h87Var, z77 z77Var, int i, h87 h87Var2, ArrayList arrayList) {
        a2e a2eVar;
        f87 f87Var = this.g;
        if (f87Var != null) {
            f87Var.a();
            this.g = null;
        }
        f87 f87Var2 = new f87(la5Var, h87Var, z77Var, i, h87Var2, arrayList);
        this.g = f87Var2;
        if (f87Var2.b != 3 || (a2eVar = this.f) == null) {
            f87Var2.b();
            return;
        }
        h87 h87Var3 = this.d;
        h87 h87Var4 = (h87) f87Var2.g;
        byte b = 1;
        a2e.c.b("Prepare transfer from Route(%s) to Route(%s)", h87Var3, h87Var4);
        yb1 yb1Var = new yb1();
        yb1Var.c = new nt9();
        ac1 ac1Var = new ac1(yb1Var);
        zb1 zb1Var = ac1Var.b;
        yb1Var.b = ac1Var;
        yb1Var.a = c1e.class;
        try {
            yb1Var.a = Boolean.valueOf(a2eVar.b.post(new if1(a2eVar, h87Var3, h87Var4, yb1Var, (byte) 2)));
        } catch (Exception e) {
            zb1Var.l(e);
        }
        f87 f87Var3 = this.g;
        la5 la5Var2 = (la5) ((WeakReference) f87Var3.j).get();
        if (la5Var2 == null || la5Var2.g != f87Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            f87Var3.a();
        } else {
            if (((ac1) f87Var3.k) != null) {
                wzb.b("future is already set");
                return;
            }
            f87Var3.k = ac1Var;
            e87 e87Var = new e87(f87Var3, (byte) 0);
            ia5 ia5Var = la5Var2.a;
            Objects.requireNonNull(ia5Var);
            zb1Var.b(e87Var, new zh2(ia5Var, b));
        }
    }

    public final void i(h87 h87Var, int i) {
        if (!this.j.contains(h87Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + h87Var);
        } else {
            if (!h87Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + h87Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                a87 c = h87Var.c();
                j67 j67Var = this.r;
                if (c == j67Var && this.d != h87Var) {
                    j67Var.s(h87Var.b);
                    return;
                }
            }
            j(h87Var, i);
        }
    }

    public final void j(h87 h87Var, int i) {
        zv4 zv4Var;
        if (this.d == h87Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            y77 y77Var = this.y;
            if (y77Var != null) {
                y77Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (zv4Var = h87Var.a.e) != null && zv4Var.c) {
            y77 c = h87Var.c().c(h87Var.b);
            if (c != null) {
                Executor k = ud.k(this.h);
                ah3 ah3Var = this.E;
                synchronized (c.a) {
                    if (k == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (ah3Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = k;
                    c.c = ah3Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        d77 d77Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new w77(c, ah3Var, d77Var, arrayList2, (byte) 0));
                    }
                }
                this.x = h87Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + h87Var);
        }
        z77 d = h87Var.c().d(h87Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, h87Var, d, i, null, null);
            return;
        }
        this.d = h87Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(v18.k4, new xc8(null, h87Var));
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
        f77 f77Var;
        int i;
        boolean z;
        int i2;
        kn4 kn4Var = new kn4();
        ji2 ji2Var = this.t;
        long j = 0;
        ji2Var.a = 0L;
        int i3 = 0;
        ji2Var.c = false;
        ji2Var.b = SystemClock.elapsedRealtime();
        ((Handler) ji2Var.d).removeCallbacks((cp4) ji2Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (ji2Var.c) {
                    long j3 = ji2Var.a;
                    if (j3 > j2) {
                        ((Handler) ji2Var.d).postDelayed((cp4) ji2Var.e, j3);
                    }
                }
                boolean z4 = ji2Var.c;
                this.B = i4;
                b87 m = z2 ? kn4Var.m() : b87.c;
                b87 m2 = kn4Var.m();
                if (f()) {
                    f77 f77Var2 = this.A;
                    if (f77Var2 != null) {
                        f77Var2.a();
                        if (f77Var2.b.equals(m2)) {
                        }
                    }
                    if (!m2.d() || z4) {
                        f77Var = new f77(m2, z4);
                        this.A = f77Var;
                    } else if (this.A != null) {
                        this.A = null;
                        f77Var = null;
                    }
                    this.r.h(f77Var);
                }
                f77 f77Var3 = this.z;
                if (f77Var3 != null) {
                    f77Var3.a();
                    if (f77Var3.b.equals(m) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!m.d() || z4) {
                    this.z = new f77(m, z4);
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
                    a87 a87Var = ((g87) obj).a;
                    if (a87Var != this.r) {
                        a87Var.h(this.z);
                    }
                }
                return;
            }
            j87 j87Var = (j87) ((WeakReference) arrayList.get(size)).get();
            if (j87Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = j87Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    d87 d87Var = (d87) arrayList3.get(i6);
                    b87 b87Var = d87Var.c;
                    if (b87Var == null) {
                        nn6.k("selector must not be null");
                        return;
                    }
                    kn4Var.k(b87Var.c());
                    long j4 = j;
                    int i7 = (d87Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = d87Var.e;
                    if (i7 == 0) {
                        ji2Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = ji2Var.b;
                        if (j6 - j5 < 30000) {
                            ji2Var.a = Math.max(ji2Var.a, (j5 + 30000) - j6);
                            z = true;
                            ji2Var.c = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = d87Var.d;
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
                    i2 = d87Var.d;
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
        h87 h87Var = this.d;
        if (h87Var == null) {
            re3 re3Var = this.C;
            if (re3Var != null) {
                re3Var.k();
                return;
            }
            return;
        }
        int i = h87Var.p;
        o15 o15Var = this.n;
        o15Var.a = i;
        o15Var.b = h87Var.q;
        o15Var.c = (!h87Var.e() || j87.g()) ? h87Var.o : 0;
        o15Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            o15Var.e = j67.p(this.e);
        } else {
            o15Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((ka5) arrayList.get(0)).getClass();
            throw null;
        }
        re3 re3Var2 = this.C;
        if (re3Var2 != null) {
            h87 h87Var2 = this.d;
            h87 h87Var3 = this.v;
            if (h87Var3 == null) {
                wzb.b("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (h87Var2 == h87Var3 || h87Var2 == this.w) {
                re3Var2.k();
                return;
            }
            int i2 = o15Var.c == 1 ? 2 : 0;
            int i3 = o15Var.b;
            int i4 = o15Var.a;
            String str = (String) o15Var.e;
            p97 p97Var = (p97) re3Var2.b;
            if (p97Var != null) {
                k44 k44Var = (k44) re3Var2.c;
                if (k44Var != null && i2 == 0 && i3 == 0) {
                    k44Var.c = i4;
                    i9d.a(k44Var.b(), i4);
                } else {
                    k44 k44Var2 = new k44(re3Var2, i2, i3, i4, str);
                    re3Var2.c = k44Var2;
                    ((c97) p97Var.b).a.setPlaybackToRemote(k44Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((zv4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(g87 g87Var, zv4 zv4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        zv4 zv4Var2 = g87Var.e;
        ArrayList arrayList = g87Var.b;
        if (zv4Var2 != zv4Var) {
            g87Var.e = zv4Var;
            ArrayList arrayList2 = this.j;
            ia5 ia5Var = this.a;
            if (zv4Var != null) {
                List list = zv4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    d77 d77Var = (d77) list.get(i2);
                    if (d77Var != null && d77Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    d77 d77Var2 = (d77) it2.next();
                    if (d77Var2 == null || !d77Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + d77Var2);
                    } else {
                        String d = d77Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((h87) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            h87 h87Var = new h87(g87Var, d, b(g87Var, d), d77Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, h87Var);
                            arrayList2.add(h87Var);
                            if (d77Var2.c().isEmpty()) {
                                h87Var.i(d77Var2);
                                ia5Var.b(v18.f4, h87Var);
                            } else {
                                arrayList3.add(new xc8(h87Var, d77Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + d77Var2);
                            } else {
                                h87 h87Var2 = (h87) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!d77Var2.c().isEmpty()) {
                                    arrayList4.add(new xc8(h87Var2, d77Var2));
                                } else if (n(h87Var2, d77Var2) != 0 && h87Var2 == this.d) {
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
                    xc8 xc8Var = (xc8) obj;
                    h87 h87Var3 = (h87) xc8Var.a;
                    h87Var3.i((d77) xc8Var.b);
                    ia5Var.b(v18.f4, h87Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    xc8 xc8Var2 = (xc8) obj2;
                    h87 h87Var4 = (h87) xc8Var2.a;
                    if (n(h87Var4, (d77) xc8Var2.b) != 0 && h87Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    h87 h87Var5 = (h87) arrayList.get(size);
                    h87Var5.i(null);
                    arrayList2.remove(h87Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    ia5Var.b(v18.g4, (h87) arrayList.remove(size2));
                }
                ia5Var.b(515, g87Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + zv4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            ia5Var.b(515, g87Var);
        }
    }

    public final int n(h87 h87Var, d77 d77Var) {
        int i = h87Var.i(d77Var);
        if (i != 0) {
            int i2 = i & 1;
            ia5 ia5Var = this.a;
            if (i2 != 0) {
                ia5Var.b(v18.h4, h87Var);
            }
            if ((i & 2) != 0) {
                ia5Var.b(v18.i4, h87Var);
            }
            if ((i & 4) != 0) {
                ia5Var.b(v18.j4, h87Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        h87 h87Var = this.v;
        if (h87Var != null && !h87Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        h87 h87Var2 = this.v;
        xu8 xu8Var = this.s;
        ArrayList arrayList = this.j;
        if (h87Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                h87 h87Var3 = (h87) obj;
                if (h87Var3.c() == xu8Var && h87Var3.b.equals("DEFAULT_ROUTE") && h87Var3.f()) {
                    this.v = h87Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        h87 h87Var4 = this.w;
        if (h87Var4 != null && !h87Var4.f()) {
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
                h87 h87Var5 = (h87) obj2;
                if (h87Var5.c() == xu8Var && h87Var5.m("android.media.intent.category.LIVE_AUDIO") && !h87Var5.m("android.media.intent.category.LIVE_VIDEO") && h87Var5.f()) {
                    this.w = h87Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        h87 h87Var6 = this.d;
        if (h87Var6 == null || !h87Var6.g) {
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
