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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class n75 {
    public static final /* synthetic */ int F = 0;
    public s27 A;
    public int B;
    public cl2 C;
    public d57 D;
    public final zd3 E;
    public final ji3 c;
    public v37 d;
    public m37 e;
    public xhg f;
    public t37 g;
    public final Context h;
    public final ny4 n;
    public final nk4 o;
    public final boolean p;
    public final boolean q;
    public y17 r;
    public final np8 s;
    public final sg2 t;
    public z37 u;
    public v37 v;
    public v37 w;
    public v37 x;
    public l37 y;
    public s27 z;
    public final k75 a = new k75(this);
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
    public n75(Context context) {
        boolean z;
        n37 n37Var;
        ji3 ji3Var;
        ny4 ny4Var = new ny4();
        ny4Var.c = 0;
        ny4Var.d = 3;
        this.n = ny4Var;
        this.o = new nk4(this);
        this.E = new zd3((Object) this, (byte) 12);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = a87.b;
            Intent intent = new Intent(context, (Class<?>) a87.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = qrb.b;
                Intent intent2 = new Intent(context, (Class<?>) qrb.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new y17(context, new be3((Object) this, (byte) 10));
                np8 jp8Var = i < 24 ? new jp8(context, this) : new np8(context, this);
                this.s = jp8Var;
                s45 s45Var = new s45(this, (byte) 2);
                sg2 sg2Var = new sg2();
                sg2Var.d = new Handler(Looper.getMainLooper());
                sg2Var.e = s45Var;
                this.t = sg2Var;
                a(jp8Var, true);
                n37Var = this.r;
                if (n37Var != null) {
                    a(n37Var, true);
                }
                ji3Var = new ji3(context, this);
                this.c = ji3Var;
                Handler handler = (Handler) ji3Var.d;
                if (ji3Var.a) {
                    ji3Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) ji3Var.b).registerReceiver((gl) ji3Var.g, intentFilter, null, handler);
                    handler.post((hw6) ji3Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = qrb.b;
        Intent intent22 = new Intent(context, (Class<?>) qrb.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new y17(context, new be3((Object) this, (byte) 10));
        if (i < 24) {
        }
        this.s = jp8Var;
        s45 s45Var2 = new s45(this, (byte) 2);
        sg2 sg2Var2 = new sg2();
        sg2Var2.d = new Handler(Looper.getMainLooper());
        sg2Var2.e = s45Var2;
        this.t = sg2Var2;
        a(jp8Var, true);
        n37Var = this.r;
        if (n37Var != null) {
        }
        ji3Var = new ji3(context, this);
        this.c = ji3Var;
        Handler handler2 = (Handler) ji3Var.d;
        if (ji3Var.a) {
        }
    }

    public final void a(n37 n37Var, boolean z) {
        if (d(n37Var) == null) {
            u37 u37Var = new u37(n37Var, z);
            this.l.add(u37Var);
            this.a.b(513, u37Var);
            m(u37Var, (zs4) n37Var.n);
            x37.b();
            n37Var.f = this.o;
            n37Var.h(this.z);
        }
    }

    public final String b(u37 u37Var, String str) {
        String flattenToShortString = ((ComponentName) u37Var.d.b).flattenToShortString();
        boolean z = u37Var.c;
        String r = z ? str : sh4.r(flattenToShortString, ":", str);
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
                if (((v37) arrayList.get(i)).c.equals(r)) {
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
                        if (((v37) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new f88(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new f88(flattenToShortString, str), r);
        return r;
    }

    public final v37 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            v37 v37Var = (v37) obj;
            if (v37Var != this.v && v37Var.c() == this.s && v37Var.m("android.media.intent.category.LIVE_AUDIO") && !v37Var.m("android.media.intent.category.LIVE_VIDEO") && v37Var.f()) {
                return v37Var;
            }
        }
        return this.v;
    }

    public final u37 d(n37 n37Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u37 u37Var = (u37) obj;
            if (u37Var.a == n37Var) {
                return u37Var;
            }
        }
        return null;
    }

    public final v37 e() {
        v37 v37Var = this.d;
        if (v37Var != null) {
            return v37Var;
        }
        rfe.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        z37 z37Var = this.u;
        return z37Var == null || z37Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<v37> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((v37) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    m37 m37Var = (m37) entry.getValue();
                    m37Var.h(0);
                    m37Var.d();
                    it2.remove();
                }
            }
            for (v37 v37Var : unmodifiableList) {
                if (!hashMap.containsKey(v37Var.c)) {
                    m37 e = v37Var.c().e(v37Var.b, this.d.b);
                    e.e();
                    hashMap.put(v37Var.c, e);
                }
            }
        }
    }

    public final void h(n75 n75Var, v37 v37Var, m37 m37Var, int i, v37 v37Var2, ArrayList arrayList) {
        xhg xhgVar;
        t37 t37Var = this.g;
        if (t37Var != null) {
            t37Var.a();
            this.g = null;
        }
        t37 t37Var2 = new t37(n75Var, v37Var, m37Var, i, v37Var2, arrayList);
        this.g = t37Var2;
        if (t37Var2.b != 3 || (xhgVar = this.f) == null) {
            t37Var2.b();
            return;
        }
        v37 v37Var3 = this.d;
        v37 v37Var4 = (v37) t37Var2.g;
        byte b = 1;
        xhg.c.b("Prepare transfer from Route(%s) to Route(%s)", v37Var3, v37Var4);
        kb1 kb1Var = new kb1();
        kb1Var.c = new mn9();
        mb1 mb1Var = new mb1(kb1Var);
        lb1 lb1Var = mb1Var.b;
        kb1Var.b = mb1Var;
        kb1Var.a = zgg.class;
        try {
            kb1Var.a = Boolean.valueOf(xhgVar.b.post(new ue1(xhgVar, v37Var3, v37Var4, kb1Var, (byte) 2)));
        } catch (Exception e) {
            lb1Var.l(e);
        }
        t37 t37Var3 = this.g;
        n75 n75Var2 = (n75) ((WeakReference) t37Var3.j).get();
        if (n75Var2 == null || n75Var2.g != t37Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            t37Var3.a();
        } else {
            if (((mb1) t37Var3.k) != null) {
                rfe.b("future is already set");
                return;
            }
            t37Var3.k = mb1Var;
            s37 s37Var = new s37(t37Var3, (byte) 0);
            k75 k75Var = n75Var2.a;
            Objects.requireNonNull(k75Var);
            lb1Var.b(s37Var, new jg2(k75Var, b));
        }
    }

    public final void i(v37 v37Var, int i) {
        if (!this.j.contains(v37Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + v37Var);
        } else {
            if (!v37Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + v37Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                n37 c = v37Var.c();
                y17 y17Var = this.r;
                if (c == y17Var && this.d != v37Var) {
                    y17Var.s(v37Var.b);
                    return;
                }
            }
            j(v37Var, i);
        }
    }

    public final void j(v37 v37Var, int i) {
        zs4 zs4Var;
        if (this.d == v37Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            l37 l37Var = this.y;
            if (l37Var != null) {
                l37Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (zs4Var = v37Var.a.e) != null && zs4Var.c) {
            l37 c = v37Var.c().c(v37Var.b);
            if (c != null) {
                Executor k = pe.k(this.h);
                zd3 zd3Var = this.E;
                synchronized (c.a) {
                    if (k == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (zd3Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = k;
                    c.c = zd3Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        q27 q27Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new j37(c, zd3Var, q27Var, arrayList2, (byte) 0));
                    }
                }
                this.x = v37Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + v37Var);
        }
        m37 d = v37Var.c().d(v37Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, v37Var, d, i, null, null);
            return;
        }
        this.d = v37Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(ex7.k4, new f88(null, v37Var));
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
        s27 s27Var;
        int i;
        boolean z;
        int i2;
        o37 o37Var = new o37();
        sg2 sg2Var = this.t;
        long j = 0;
        sg2Var.a = 0L;
        int i3 = 0;
        sg2Var.c = false;
        sg2Var.b = SystemClock.elapsedRealtime();
        ((Handler) sg2Var.d).removeCallbacks((s45) sg2Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (sg2Var.c) {
                    long j3 = sg2Var.a;
                    if (j3 > j2) {
                        ((Handler) sg2Var.d).postDelayed((s45) sg2Var.e, j3);
                    }
                }
                boolean z4 = sg2Var.c;
                this.B = i4;
                p37 b = z2 ? o37Var.b() : p37.c;
                p37 b2 = o37Var.b();
                if (f()) {
                    s27 s27Var2 = this.A;
                    if (s27Var2 != null) {
                        s27Var2.a();
                        if (s27Var2.b.equals(b2)) {
                        }
                    }
                    if (!b2.d() || z4) {
                        s27Var = new s27(b2, z4);
                        this.A = s27Var;
                    } else if (this.A != null) {
                        this.A = null;
                        s27Var = null;
                    }
                    this.r.h(s27Var);
                }
                s27 s27Var3 = this.z;
                if (s27Var3 != null) {
                    s27Var3.a();
                    if (s27Var3.b.equals(b) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!b.d() || z4) {
                    this.z = new s27(b, z4);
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
                    n37 n37Var = ((u37) obj).a;
                    if (n37Var != this.r) {
                        n37Var.h(this.z);
                    }
                }
                return;
            }
            x37 x37Var = (x37) ((WeakReference) arrayList.get(size)).get();
            if (x37Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = x37Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    r37 r37Var = (r37) arrayList3.get(i6);
                    p37 p37Var = r37Var.c;
                    if (p37Var == null) {
                        ej6.j("selector must not be null");
                        return;
                    }
                    o37Var.a(p37Var.c());
                    long j4 = j;
                    int i7 = (r37Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = r37Var.e;
                    if (i7 == 0) {
                        sg2Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = sg2Var.b;
                        if (j6 - j5 < 30000) {
                            sg2Var.a = Math.max(sg2Var.a, (j5 + 30000) - j6);
                            z = true;
                            sg2Var.c = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = r37Var.d;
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
                    i2 = r37Var.d;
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
        v37 v37Var = this.d;
        if (v37Var == null) {
            cl2 cl2Var = this.C;
            if (cl2Var != null) {
                cl2Var.i();
                return;
            }
            return;
        }
        int i = v37Var.p;
        ny4 ny4Var = this.n;
        ny4Var.a = i;
        ny4Var.b = v37Var.q;
        ny4Var.c = (!v37Var.e() || x37.g()) ? v37Var.o : 0;
        ny4Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            ny4Var.e = y17.p(this.e);
        } else {
            ny4Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((m75) arrayList.get(0)).getClass();
            throw null;
        }
        cl2 cl2Var2 = this.C;
        if (cl2Var2 != null) {
            v37 v37Var2 = this.d;
            v37 v37Var3 = this.v;
            if (v37Var3 == null) {
                rfe.b("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (v37Var2 == v37Var3 || v37Var2 == this.w) {
                cl2Var2.i();
                return;
            }
            int i2 = ny4Var.c == 1 ? 2 : 0;
            int i3 = ny4Var.b;
            int i4 = ny4Var.a;
            String str = (String) ny4Var.e;
            d57 d57Var = (d57) cl2Var2.b;
            if (d57Var != null) {
                i24 i24Var = (i24) cl2Var2.c;
                if (i24Var != null && i2 == 0 && i3 == 0) {
                    i24Var.c = i4;
                    hpf.a(i24Var.b(), i4);
                } else {
                    i24 i24Var2 = new i24(i2, i3, i4, cl2Var2, str);
                    cl2Var2.c = i24Var2;
                    ((q47) d57Var.b).a.setPlaybackToRemote(i24Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r21 == ((zs4) r19.s.n)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(u37 u37Var, zs4 zs4Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        zs4 zs4Var2 = u37Var.e;
        ArrayList arrayList = u37Var.b;
        if (zs4Var2 != zs4Var) {
            u37Var.e = zs4Var;
            ArrayList arrayList2 = this.j;
            k75 k75Var = this.a;
            if (zs4Var != null) {
                List list = zs4Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    q27 q27Var = (q27) list.get(i2);
                    if (q27Var != null && q27Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    q27 q27Var2 = (q27) it2.next();
                    if (q27Var2 == null || !q27Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + q27Var2);
                    } else {
                        String d = q27Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((v37) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            v37 v37Var = new v37(u37Var, d, b(u37Var, d), q27Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, v37Var);
                            arrayList2.add(v37Var);
                            if (q27Var2.c().isEmpty()) {
                                v37Var.i(q27Var2);
                                k75Var.b(ex7.f4, v37Var);
                            } else {
                                arrayList3.add(new f88(v37Var, q27Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + q27Var2);
                            } else {
                                v37 v37Var2 = (v37) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!q27Var2.c().isEmpty()) {
                                    arrayList4.add(new f88(v37Var2, q27Var2));
                                } else if (n(v37Var2, q27Var2) != 0 && v37Var2 == this.d) {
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
                    f88 f88Var = (f88) obj;
                    v37 v37Var3 = (v37) f88Var.a;
                    v37Var3.i((q27) f88Var.b);
                    k75Var.b(ex7.f4, v37Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    f88 f88Var2 = (f88) obj2;
                    v37 v37Var4 = (v37) f88Var2.a;
                    if (n(v37Var4, (q27) f88Var2.b) != 0 && v37Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    v37 v37Var5 = (v37) arrayList.get(size);
                    v37Var5.i(null);
                    arrayList2.remove(v37Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    k75Var.b(ex7.g4, (v37) arrayList.remove(size2));
                }
                k75Var.b(515, u37Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + zs4Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            k75Var.b(515, u37Var);
        }
    }

    public final int n(v37 v37Var, q27 q27Var) {
        int i = v37Var.i(q27Var);
        if (i != 0) {
            int i2 = i & 1;
            k75 k75Var = this.a;
            if (i2 != 0) {
                k75Var.b(ex7.h4, v37Var);
            }
            if ((i & 2) != 0) {
                k75Var.b(ex7.i4, v37Var);
            }
            if ((i & 4) != 0) {
                k75Var.b(ex7.j4, v37Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        v37 v37Var = this.v;
        if (v37Var != null && !v37Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        v37 v37Var2 = this.v;
        np8 np8Var = this.s;
        ArrayList arrayList = this.j;
        if (v37Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                v37 v37Var3 = (v37) obj;
                if (v37Var3.c() == np8Var && v37Var3.b.equals("DEFAULT_ROUTE") && v37Var3.f()) {
                    this.v = v37Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        v37 v37Var4 = this.w;
        if (v37Var4 != null && !v37Var4.f()) {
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
                v37 v37Var5 = (v37) obj2;
                if (v37Var5.c() == np8Var && v37Var5.m("android.media.intent.category.LIVE_AUDIO") && !v37Var5.m("android.media.intent.category.LIVE_VIDEO") && v37Var5.f()) {
                    this.w = v37Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        v37 v37Var6 = this.d;
        if (v37Var6 == null || !v37Var6.g) {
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
