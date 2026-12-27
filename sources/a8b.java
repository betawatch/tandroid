// default package

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class a8b {
    public static final dz3 o = new dz3((byte) 1);
    public static final dz3 p = new dz3((byte) 2);
    public static final dz3 q = new dz3((byte) 3);
    public static final dz3 r = new dz3((byte) 4);
    public static final dz3 s = new dz3((byte) 5);
    public static final dz3 t = new dz3((byte) 6);
    public static final dz3 u = new dz3((byte) 7);
    public static final dz3 v = new dz3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final jt4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public b8b m;
    public float n;

    public a8b(Object obj, jt4 jt4Var, int i) {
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
        this.e = jt4Var;
        if (jt4Var == s || jt4Var == t || jt4Var == u) {
            this.j = 0.1f;
            return;
        }
        if (jt4Var == v) {
            this.j = 0.00390625f;
        } else if (jt4Var == q || jt4Var == r) {
            this.j = 0.00390625f;
        } else {
            this.j = 1.0f;
        }
    }

    public final void a(ez3 ez3Var) {
        ArrayList arrayList = this.k;
        if (arrayList.contains(ez3Var)) {
            return;
        }
        arrayList.add(ez3Var);
    }

    public final void b(fz3 fz3Var) {
        if (this.f) {
            j4f.c("Error: Update listeners must be added beforethe animation.");
            return;
        }
        ArrayList arrayList = this.l;
        if (arrayList.contains(fz3Var)) {
            return;
        }
        arrayList.add(fz3Var);
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        b8b b8bVar = this.m;
        if (b8bVar == null) {
            b8bVar = new b8b(f);
            this.m = b8bVar;
        }
        b8bVar.i = f;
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
        ThreadLocal threadLocal = op.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new op());
        }
        op opVar = (op) threadLocal.get();
        opVar.a.remove(this);
        ArrayList arrayList2 = opVar.b;
        int indexOf = arrayList2.indexOf(this);
        if (indexOf >= 0) {
            arrayList2.set(indexOf, null);
            opVar.e = true;
        }
        this.i = 0L;
        this.c = false;
        while (true) {
            arrayList = this.k;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((ez3) arrayList.get(i)).a(this, z, this.b, this.a);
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
            no6.j("Minimum visible change must be positive.");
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
                ((fz3) arrayList.get(i)).a(this, this.b, this.a);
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
        b8b b8bVar = this.m;
        if (b8bVar == null) {
            j4f.c("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
            return;
        }
        double d = (float) b8bVar.i;
        if (d > this.g) {
            j4f.c("Final position of the spring cannot be greater than the max value.");
            return;
        }
        if (d < this.h) {
            j4f.c("Final position of the spring cannot be less than the min value.");
            return;
        }
        double abs = Math.abs(this.j * 0.75f);
        b8bVar.d = abs;
        b8bVar.e = abs * 62.5d;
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
            no6.j("Starting value need to be in between min value and max value");
            return;
        }
        ThreadLocal threadLocal = op.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new op());
        }
        op opVar = (op) threadLocal.get();
        ArrayList arrayList = opVar.b;
        if (arrayList.size() == 0) {
            fa7 fa7Var = opVar.d;
            if (fa7Var == null) {
                fa7Var = new fa7(opVar.c);
                opVar.d = fa7Var;
            }
            ((Choreographer) fa7Var.c).postFrameCallback((np) fa7Var.d);
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public a8b(Object obj, jt4 jt4Var, float f) {
        this(obj, jt4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new b8b(f);
    }

    public a8b(lt4 lt4Var) {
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
        this.e = new so(lt4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public a8b(Object obj, jt4 jt4Var) {
        this(obj, jt4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
