// default package

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Iterator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class tj2 implements Choreographer.FrameCallback {
    public static final long[] r;
    public static tj2 s;
    public final Choreographer a;
    public final SparseArray b;
    public final oj9 c;
    public final oj9 d;
    public final oj9 e;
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

    public tj2() {
        Choreographer choreographer = Choreographer.getInstance();
        this.a = choreographer;
        this.b = new SparseArray();
        this.c = new oj9(0, false);
        this.d = new oj9(0, false);
        this.e = new oj9(0, false);
        choreographer.postFrameCallback(this);
    }

    public static void d() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        cub.b("Choreographer60FpsContent must be used on the main thread");
    }

    public static tj2 e() {
        d();
        tj2 tj2Var = s;
        if (tj2Var != null) {
            return tj2Var;
        }
        tj2 tj2Var2 = new tj2();
        s = tj2Var2;
        return tj2Var2;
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

    public final void b(en enVar, int i) {
        d();
        int max = Math.max(1, Math.min(i, 60));
        g(enVar);
        f(max).b.add(enVar);
    }

    public final void c(int i, Runnable runnable) {
        d();
        if (runnable == null) {
            return;
        }
        int max = Math.max(1, Math.min(i, 60));
        i(runnable);
        sj2 f = f(max);
        oj9 oj9Var = f.d;
        if (oj9Var == null) {
            oj9Var = new oj9(0, false);
            f.d = oj9Var;
        }
        oj9Var.add(runnable);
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
                oj9 oj9Var = this.d;
                oj9 oj9Var2 = this.c;
                oj9 oj9Var3 = this.e;
                SparseArray sparseArray = this.b;
                long j5 = 1 << this.n;
                int i = 0;
                while (i < sparseArray.size()) {
                    sj2 sj2Var = (sj2) sparseArray.valueAt(i);
                    if ((sj2Var.a & j5) != j3) {
                        oj9 oj9Var4 = sj2Var.d;
                        if (oj9Var4 != null) {
                            sj2Var.d = null;
                            Iterator it = oj9Var4.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                        }
                        Iterator it2 = sj2Var.b.iterator();
                        while (it2.hasNext()) {
                            en enVar = (en) it2.next();
                            switch (enVar.a) {
                                case 0:
                                    fn fnVar = (fn) enVar.b;
                                    int i2 = fnVar.P0 + 1;
                                    fnVar.P0 = i2;
                                    if (i2 > 10) {
                                        fnVar.Q0 = true;
                                    }
                                    fnVar.i();
                                    if (!fnVar.T0) {
                                        break;
                                    } else {
                                        fnVar.S0 = true;
                                        fnVar.t();
                                        break;
                                    }
                                case 1:
                                    EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) enVar.b;
                                    Field field = EditTextBoldCursor.F1;
                                    editTextBoldCursor.invalidate();
                                    break;
                                default:
                                    cd9 cd9Var = (cd9) enVar.b;
                                    int i3 = cd9Var.J0 + 1;
                                    cd9Var.J0 = i3;
                                    if (i3 > 10) {
                                        cd9Var.K0 = true;
                                    }
                                    cd9Var.h();
                                    if (!cd9Var.N0) {
                                        break;
                                    } else {
                                        cd9Var.M0 = true;
                                        cd9Var.t();
                                        break;
                                    }
                            }
                        }
                        Iterator it3 = sj2Var.c.iterator();
                        while (it3.hasNext()) {
                            ((Runnable) it3.next()).run();
                        }
                    }
                    i++;
                    j3 = 0;
                }
                Iterator it4 = oj9Var3.iterator();
                while (it4.hasNext()) {
                    ((View) it4.next()).invalidate();
                }
                Iterator it5 = oj9Var2.iterator();
                while (it5.hasNext()) {
                    ((Drawable) it5.next()).invalidateSelf();
                }
                oj9Var3.clear();
                oj9Var2.clear();
                if (this.n % 2 == 0) {
                    Iterator it6 = oj9Var.iterator();
                    while (it6.hasNext()) {
                        ((Drawable) it6.next()).invalidateSelf();
                    }
                    oj9Var.clear();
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

    public final sj2 f(int i) {
        int max = Math.max(1, Math.min(i, 60));
        SparseArray sparseArray = this.b;
        sj2 sj2Var = (sj2) sparseArray.get(max);
        if (sj2Var != null) {
            return sj2Var;
        }
        sj2 sj2Var2 = new sj2(r[max - 1]);
        sparseArray.put(max, sj2Var2);
        return sj2Var2;
    }

    public final void g(en enVar) {
        d();
        if (enVar == null) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size() || ((sj2) sparseArray.valueAt(i)).b.remove(enVar)) {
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
            if (i >= sparseArray.size() || ((sj2) sparseArray.valueAt(i)).c.remove(runnable)) {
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
            oj9 oj9Var = ((sj2) sparseArray.valueAt(i)).d;
            if (oj9Var != null && oj9Var.remove(runnable)) {
                return;
            } else {
                i++;
            }
        }
    }
}
