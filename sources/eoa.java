// default package

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class eoa {
    public static final et3 o = new et3((byte) 1);
    public static final et3 p = new et3((byte) 2);
    public static final et3 q = new et3((byte) 3);
    public static final et3 r = new et3((byte) 4);
    public static final et3 s = new et3((byte) 5);
    public static final et3 t = new et3((byte) 6);
    public static final et3 u = new et3((byte) 7);
    public static final et3 v = new et3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final hl4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public foa m;
    public float n;

    public eoa(Object obj, hl4 hl4Var, int i) {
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
        this.e = hl4Var;
        if (hl4Var == s || hl4Var == t || hl4Var == u) {
            this.j = 0.1f;
            return;
        }
        if (hl4Var == v) {
            this.j = 0.00390625f;
        } else if (hl4Var == q || hl4Var == r) {
            this.j = 0.00390625f;
        } else {
            this.j = 1.0f;
        }
    }

    public final void a(ft3 ft3Var) {
        ArrayList arrayList = this.k;
        if (arrayList.contains(ft3Var)) {
            return;
        }
        arrayList.add(ft3Var);
    }

    public final void b(gt3 gt3Var) {
        if (this.f) {
            o4g.c("Error: Update listeners must be added beforethe animation.");
            return;
        }
        ArrayList arrayList = this.l;
        if (arrayList.contains(gt3Var)) {
            return;
        }
        arrayList.add(gt3Var);
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        foa foaVar = this.m;
        if (foaVar == null) {
            foaVar = new foa(f);
            this.m = foaVar;
        }
        foaVar.i = f;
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
        ThreadLocal threadLocal = dp.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new dp());
        }
        dp dpVar = (dp) threadLocal.get();
        dpVar.a.remove(this);
        ArrayList arrayList2 = dpVar.b;
        int indexOf = arrayList2.indexOf(this);
        if (indexOf >= 0) {
            arrayList2.set(indexOf, null);
            dpVar.e = true;
        }
        this.i = 0L;
        this.c = false;
        while (true) {
            arrayList = this.k;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((ft3) arrayList.get(i)).a(this, z, this.b, this.a);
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
            ld6.l("Minimum visible change must be positive.");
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
                ((gt3) arrayList.get(i)).a(this, this.b, this.a);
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
        foa foaVar = this.m;
        if (foaVar == null) {
            o4g.c("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
            return;
        }
        double d = (float) foaVar.i;
        if (d > this.g) {
            o4g.c("Final position of the spring cannot be greater than the max value.");
            return;
        }
        if (d < this.h) {
            o4g.c("Final position of the spring cannot be less than the min value.");
            return;
        }
        double abs = Math.abs(this.j * 0.75f);
        foaVar.d = abs;
        foaVar.e = abs * 62.5d;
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
            ld6.l("Starting value need to be in between min value and max value");
            return;
        }
        ThreadLocal threadLocal = dp.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new dp());
        }
        dp dpVar = (dp) threadLocal.get();
        ArrayList arrayList = dpVar.b;
        if (arrayList.size() == 0) {
            yy6 yy6Var = dpVar.d;
            if (yy6Var == null) {
                yy6Var = new yy6(dpVar.c);
                dpVar.d = yy6Var;
            }
            ((Choreographer) yy6Var.c).postFrameCallback((cp) yy6Var.d);
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public eoa(Object obj, hl4 hl4Var, float f) {
        this(obj, hl4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new foa(f);
    }

    public eoa(jl4 jl4Var) {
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
        this.e = new ho(jl4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public eoa(Object obj, hl4 hl4Var) {
        this(obj, hl4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
