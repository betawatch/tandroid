// default package

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Iterator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ej2 implements Choreographer.FrameCallback {
    public static final long[] r;
    public static ej2 s;
    public final Choreographer a;
    public final SparseArray b;
    public final oi9 c;
    public final oi9 d;
    public final oi9 e;
    public long f;
    public long h;
    public int n;

    static {
        int i;
        boolean z;
        int i2 = 60;
        long[] jArr = new long[60];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = i3 + 1;
            int i5 = 2;
            int i6 = 1;
            for (int i7 = 2; i7 <= i2; i7++) {
                if (i2 % i7 == 0 && Math.abs(i7 - i4) < Math.abs(i6 - i4)) {
                    i6 = i7;
                }
            }
            int i8 = i2 / i6;
            long j = 0;
            for (int i9 = 0; i9 < i2; i9 += i8) {
                j |= 1 << i9;
            }
            int i10 = i4 - i6;
            int abs = Math.abs(i10);
            int i11 = 0;
            while (i11 < abs) {
                int i12 = (((i11 << 1) + 1) * 60) / (abs << 1);
                int i13 = 0;
                while (true) {
                    i = i2;
                    if (i13 < i2) {
                        int i14 = 0;
                        while (i14 < i5) {
                            int i15 = ((i12 + (i14 == 0 ? i13 : -i13)) + 60) % 60;
                            long j2 = 1 << i15;
                            long j3 = j & j2;
                            if (i10 > 0) {
                                if (j3 == 0 && (i8 % 2 != 0 || i15 % 2 != 0)) {
                                    j |= j2;
                                    z = true;
                                    break;
                                }
                                i14++;
                                i5 = 2;
                            } else if (j3 != 0) {
                                j &= ~j2;
                                z = true;
                                break;
                            } else {
                                i14++;
                                i5 = 2;
                            }
                        }
                        z = false;
                        if (!z) {
                            i13++;
                            i2 = i;
                            i5 = 2;
                        }
                    }
                }
                i11++;
                i2 = i;
                i5 = 2;
            }
            jArr[i3] = j;
            i3 = i4;
        }
        r = jArr;
    }

    public ej2() {
        Choreographer choreographer = Choreographer.getInstance();
        this.a = choreographer;
        this.b = new SparseArray();
        this.c = new oi9(0, false);
        this.d = new oi9(0, false);
        this.e = new oi9(0, false);
        choreographer.postFrameCallback(this);
    }

    public static void d() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        rfe.b("Choreographer60FpsContent must be used on the main thread");
    }

    public static ej2 e() {
        d();
        ej2 ej2Var = s;
        if (ej2Var != null) {
            return ej2Var;
        }
        ej2 ej2Var2 = new ej2();
        s = ej2Var2;
        return ej2Var2;
    }

    public final void a(int i, Runnable runnable) {
        d();
        if (runnable == null) {
            return;
        }
        int max = Math.max(1, Math.min(i, 60));
        h(runnable);
        f(max).c.add(runnable);
    }

    public final void b(qn qnVar, int i) {
        d();
        int max = Math.max(1, Math.min(i, 60));
        g(qnVar);
        f(max).b.add(qnVar);
    }

    public final void c(int i, Runnable runnable) {
        d();
        if (runnable == null) {
            return;
        }
        int max = Math.max(1, Math.min(i, 60));
        i(runnable);
        dj2 f = f(max);
        oi9 oi9Var = f.d;
        if (oi9Var == null) {
            oi9Var = new oi9(0, false);
            f.d = oi9Var;
        }
        oi9Var.add(runnable);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        long j2 = this.h;
        long j3 = 0;
        if (j2 == 0) {
            this.h = j;
        } else {
            long j4 = (j - j2) + this.f;
            this.f = j4;
            this.h = j;
            if (j4 >= 16666666) {
                this.f = j4 % 16666666;
                oi9 oi9Var = this.d;
                oi9 oi9Var2 = this.c;
                oi9 oi9Var3 = this.e;
                SparseArray sparseArray = this.b;
                long j5 = 1 << this.n;
                int i = 0;
                while (i < sparseArray.size()) {
                    dj2 dj2Var = (dj2) sparseArray.valueAt(i);
                    if ((dj2Var.a & j5) != j3) {
                        oi9 oi9Var4 = dj2Var.d;
                        if (oi9Var4 != null) {
                            dj2Var.d = null;
                            Iterator it = oi9Var4.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                        }
                        Iterator it2 = dj2Var.b.iterator();
                        while (it2.hasNext()) {
                            qn qnVar = (qn) it2.next();
                            switch (qnVar.a) {
                                case 0:
                                    rn rnVar = (rn) qnVar.b;
                                    int i2 = rnVar.T0 + 1;
                                    rnVar.T0 = i2;
                                    if (i2 > 10) {
                                        rnVar.U0 = true;
                                    }
                                    rnVar.i();
                                    if (!rnVar.X0) {
                                        break;
                                    } else {
                                        rnVar.W0 = true;
                                        rnVar.t();
                                        break;
                                    }
                                case 1:
                                    EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) qnVar.b;
                                    Field field = EditTextBoldCursor.I1;
                                    editTextBoldCursor.invalidate();
                                    break;
                                default:
                                    ic9 ic9Var = (ic9) qnVar.b;
                                    int i3 = ic9Var.M0 + 1;
                                    ic9Var.M0 = i3;
                                    if (i3 > 10) {
                                        ic9Var.N0 = true;
                                    }
                                    ic9Var.h();
                                    if (!ic9Var.Q0) {
                                        break;
                                    } else {
                                        ic9Var.P0 = true;
                                        ic9Var.t();
                                        break;
                                    }
                            }
                        }
                        Iterator it3 = dj2Var.c.iterator();
                        while (it3.hasNext()) {
                            ((Runnable) it3.next()).run();
                        }
                    }
                    i++;
                    j3 = 0;
                }
                Iterator it4 = oi9Var3.iterator();
                while (it4.hasNext()) {
                    ((View) it4.next()).invalidate();
                }
                Iterator it5 = oi9Var2.iterator();
                while (it5.hasNext()) {
                    ((Drawable) it5.next()).invalidateSelf();
                }
                oi9Var3.clear();
                oi9Var2.clear();
                if (this.n % 2 == 0) {
                    Iterator it6 = oi9Var.iterator();
                    while (it6.hasNext()) {
                        ((Drawable) it6.next()).invalidateSelf();
                    }
                    oi9Var.clear();
                }
                int i4 = this.n + 1;
                this.n = i4;
                if (i4 == 60) {
                    this.n = 0;
                }
            }
        }
        this.a.postFrameCallback(this);
    }

    public final dj2 f(int i) {
        int max = Math.max(1, Math.min(i, 60));
        SparseArray sparseArray = this.b;
        dj2 dj2Var = (dj2) sparseArray.get(max);
        if (dj2Var != null) {
            return dj2Var;
        }
        dj2 dj2Var2 = new dj2(r[max - 1]);
        sparseArray.put(max, dj2Var2);
        return dj2Var2;
    }

    public final void g(qn qnVar) {
        d();
        if (qnVar == null) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size() || ((dj2) sparseArray.valueAt(i)).b.remove(qnVar)) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void h(Runnable runnable) {
        d();
        if (runnable == null) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size() || ((dj2) sparseArray.valueAt(i)).c.remove(runnable)) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void i(Runnable runnable) {
        d();
        if (runnable == null) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            oi9 oi9Var = ((dj2) sparseArray.valueAt(i)).d;
            if (oi9Var != null && oi9Var.remove(runnable)) {
                return;
            } else {
                i++;
            }
        }
    }
}
