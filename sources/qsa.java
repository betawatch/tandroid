// default package

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qsa {
    public static final xt3 o = new xt3((byte) 1);
    public static final xt3 p = new xt3((byte) 2);
    public static final xt3 q = new xt3((byte) 3);
    public static final xt3 r = new xt3((byte) 4);
    public static final xt3 s = new xt3((byte) 5);
    public static final xt3 t = new xt3((byte) 6);
    public static final xt3 u = new xt3((byte) 7);
    public static final xt3 v = new xt3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final zl4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public rsa m;
    public float n;

    public qsa(Object obj, zl4 zl4Var, int i) {
        this.a = 0.0f;
        this.b = Float.MAX_VALUE;
        this.c = false;
        this.f = false;
        this.g = Float.MAX_VALUE;
        this.h = -3.4028235E38f;
        this.i = 0L;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.d = obj;
        this.e = zl4Var;
        if (zl4Var == s || zl4Var == t || zl4Var == u) {
            this.j = 0.1f;
            return;
        }
        if (zl4Var == v) {
            this.j = 0.00390625f;
        } else if (zl4Var == q || zl4Var == r) {
            this.j = 0.00390625f;
        } else {
            this.j = 1.0f;
        }
    }

    public final void a(yt3 yt3Var) {
        ArrayList arrayList = this.k;
        if (arrayList.contains(yt3Var)) {
            return;
        }
        arrayList.add(yt3Var);
    }

    public final void b(zt3 zt3Var) {
        if (this.f) {
            xjc.f("Error: Update listeners must be added beforethe animation.");
            return;
        }
        ArrayList arrayList = this.l;
        if (arrayList.contains(zt3Var)) {
            return;
        }
        arrayList.add(zt3Var);
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        rsa rsaVar = this.m;
        if (rsaVar == null) {
            rsaVar = new rsa(f);
            this.m = rsaVar;
        }
        rsaVar.i = f;
        h();
    }

    public final void d() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        }
        if (this.f) {
            e(true);
        }
    }

    public final void e(boolean z) {
        ArrayList arrayList;
        int i = 0;
        this.f = false;
        ThreadLocal threadLocal = po.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new po());
        }
        po poVar = (po) threadLocal.get();
        poVar.a.remove(this);
        ArrayList arrayList2 = poVar.b;
        int indexOf = arrayList2.indexOf(this);
        if (indexOf >= 0) {
            arrayList2.set(indexOf, null);
            poVar.e = true;
        }
        this.i = 0L;
        this.c = false;
        while (true) {
            arrayList = this.k;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((yt3) arrayList.get(i)).a(this, z, this.b, this.a);
            }
            i++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void f(float f) {
        if (f > 0.0f) {
            this.j = f;
        } else {
            no5.i("Minimum visible change must be positive.");
        }
    }

    public final void g(float f) {
        ArrayList arrayList;
        this.e.b(this.d, f);
        int i = 0;
        while (true) {
            arrayList = this.l;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((zt3) arrayList.get(i)).a(this, this.b, this.a);
            }
            i++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void h() {
        rsa rsaVar = this.m;
        if (rsaVar == null) {
            xjc.f("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
            return;
        }
        double d = (float) rsaVar.i;
        if (d > this.g) {
            xjc.f("Final position of the spring cannot be greater than the max value.");
            return;
        }
        if (d < this.h) {
            xjc.f("Final position of the spring cannot be less than the min value.");
            return;
        }
        double abs = Math.abs(this.j * 0.75f);
        rsaVar.d = abs;
        rsaVar.e = abs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z = this.f;
        if (z || z) {
            return;
        }
        this.f = true;
        if (!this.c) {
            this.b = this.e.a(this.d);
        }
        float f = this.b;
        if (f > this.g || f < this.h) {
            no5.i("Starting value need to be in between min value and max value");
            return;
        }
        ThreadLocal threadLocal = po.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new po());
        }
        po poVar = (po) threadLocal.get();
        ArrayList arrayList = poVar.b;
        if (arrayList.size() == 0) {
            oz6 oz6Var = poVar.d;
            if (oz6Var == null) {
                oz6Var = new oz6(poVar.c);
                poVar.d = oz6Var;
            }
            ((Choreographer) oz6Var.c).postFrameCallback((oo) oz6Var.d);
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public qsa(Object obj, zl4 zl4Var, float f) {
        this(obj, zl4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new rsa(f);
    }

    public qsa(bm4 bm4Var) {
        this.a = 0.0f;
        this.b = Float.MAX_VALUE;
        this.c = false;
        this.f = false;
        this.g = Float.MAX_VALUE;
        this.h = -3.4028235E38f;
        this.i = 0L;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.d = null;
        this.e = new tn(bm4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public qsa(Object obj, zl4 zl4Var) {
        this(obj, zl4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
