// default package

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Iterator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hj2 implements Choreographer.FrameCallback {
    public static final long[] r;
    public static hj2 s;
    public final Choreographer a;
    public final SparseArray b;
    public final ug9 c;
    public final ug9 d;
    public final ug9 e;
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

    public hj2() {
        Choreographer choreographer = Choreographer.getInstance();
        this.a = choreographer;
        this.b = new SparseArray();
        this.c = new ug9(0, false);
        this.d = new ug9(0, false);
        this.e = new ug9(0, false);
        choreographer.postFrameCallback(this);
    }

    public static void c() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        bqb.d("Choreographer60FpsContent must be used on the main thread");
    }

    public static hj2 d() {
        c();
        hj2 hj2Var = s;
        if (hj2Var != null) {
            return hj2Var;
        }
        hj2 hj2Var2 = new hj2();
        s = hj2Var2;
        return hj2Var2;
    }

    public final void a(int i, Runnable runnable) {
        c();
        if (runnable == null) {
            return;
        }
        int max = Math.max(1, Math.min(i, 60));
        g(runnable);
        e(max).c.add(runnable);
    }

    public final void b(en enVar, int i) {
        c();
        int max = Math.max(1, Math.min(i, 60));
        f(enVar);
        e(max).b.add(enVar);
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
                ug9 ug9Var = this.d;
                ug9 ug9Var2 = this.c;
                ug9 ug9Var3 = this.e;
                SparseArray sparseArray = this.b;
                long j5 = 1 << this.n;
                int i = 0;
                while (i < sparseArray.size()) {
                    gj2 gj2Var = (gj2) sparseArray.valueAt(i);
                    if ((gj2Var.a & j5) != j3) {
                        ug9 ug9Var4 = gj2Var.d;
                        if (ug9Var4 != null) {
                            gj2Var.d = null;
                            Iterator it = ug9Var4.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                        }
                        Iterator it2 = gj2Var.b.iterator();
                        while (it2.hasNext()) {
                            en enVar = (en) it2.next();
                            switch (enVar.a) {
                                case 0:
                                    fn fnVar = (fn) enVar.b;
                                    int i2 = fnVar.R0 + 1;
                                    fnVar.R0 = i2;
                                    if (i2 > 10) {
                                        fnVar.S0 = true;
                                    }
                                    fnVar.i();
                                    if (!fnVar.V0) {
                                        break;
                                    } else {
                                        fnVar.U0 = true;
                                        fnVar.t();
                                        break;
                                    }
                                case 1:
                                    EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) enVar.b;
                                    Field field = EditTextBoldCursor.F1;
                                    editTextBoldCursor.invalidate();
                                    break;
                                default:
                                    ia9 ia9Var = (ia9) enVar.b;
                                    int i3 = ia9Var.L0 + 1;
                                    ia9Var.L0 = i3;
                                    if (i3 > 10) {
                                        ia9Var.M0 = true;
                                    }
                                    ia9Var.h();
                                    if (!ia9Var.P0) {
                                        break;
                                    } else {
                                        ia9Var.O0 = true;
                                        ia9Var.t();
                                        break;
                                    }
                            }
                        }
                        Iterator it3 = gj2Var.c.iterator();
                        while (it3.hasNext()) {
                            ((Runnable) it3.next()).run();
                        }
                    }
                    i++;
                    j3 = 0;
                }
                Iterator it4 = ug9Var3.iterator();
                while (it4.hasNext()) {
                    ((View) it4.next()).invalidate();
                }
                Iterator it5 = ug9Var2.iterator();
                while (it5.hasNext()) {
                    ((Drawable) it5.next()).invalidateSelf();
                }
                ug9Var3.clear();
                ug9Var2.clear();
                if (this.n % 2 == 0) {
                    Iterator it6 = ug9Var.iterator();
                    while (it6.hasNext()) {
                        ((Drawable) it6.next()).invalidateSelf();
                    }
                    ug9Var.clear();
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

    public final gj2 e(int i) {
        int max = Math.max(1, Math.min(i, 60));
        SparseArray sparseArray = this.b;
        gj2 gj2Var = (gj2) sparseArray.get(max);
        if (gj2Var != null) {
            return gj2Var;
        }
        gj2 gj2Var2 = new gj2(r[max - 1]);
        sparseArray.put(max, gj2Var2);
        return gj2Var2;
    }

    public final void f(en enVar) {
        c();
        if (enVar == null) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size() || ((gj2) sparseArray.valueAt(i)).b.remove(enVar)) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void g(Runnable runnable) {
        c();
        if (runnable == null) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size() || ((gj2) sparseArray.valueAt(i)).c.remove(runnable)) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void h(Runnable runnable) {
        c();
        if (runnable == null) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ug9 ug9Var = ((gj2) sparseArray.valueAt(i)).d;
            if (ug9Var != null && ug9Var.remove(runnable)) {
                return;
            } else {
                i++;
            }
        }
    }
}
