// default package

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Iterator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pl2 implements Choreographer.FrameCallback {
    public static final long[] r;
    public static pl2 s;
    public final Choreographer a;
    public final SparseArray b;
    public final cp9 c;
    public final cp9 d;
    public final cp9 e;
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

    public pl2() {
        Choreographer choreographer = Choreographer.getInstance();
        this.a = choreographer;
        this.b = new SparseArray();
        this.c = new cp9(0, false);
        this.d = new cp9(0, false);
        this.e = new cp9(0, false);
        choreographer.postFrameCallback(this);
    }

    public static void d() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        ujd.b("Choreographer60FpsContent must be used on the main thread");
    }

    public static pl2 e() {
        d();
        pl2 pl2Var = s;
        if (pl2Var != null) {
            return pl2Var;
        }
        pl2 pl2Var2 = new pl2();
        s = pl2Var2;
        return pl2Var2;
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

    public final void b(eo eoVar, int i) {
        d();
        int max = Math.max(1, Math.min(i, 60));
        g(eoVar);
        f(max).b.add(eoVar);
    }

    public final void c(int i, Runnable runnable) {
        d();
        if (runnable == null) {
            return;
        }
        int max = Math.max(1, Math.min(i, 60));
        i(runnable);
        ol2 f = f(max);
        cp9 cp9Var = f.d;
        if (cp9Var == null) {
            cp9Var = new cp9(0, false);
            f.d = cp9Var;
        }
        cp9Var.add(runnable);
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
                cp9 cp9Var = this.d;
                cp9 cp9Var2 = this.c;
                cp9 cp9Var3 = this.e;
                SparseArray sparseArray = this.b;
                long j5 = 1 << this.n;
                int i = 0;
                while (i < sparseArray.size()) {
                    ol2 ol2Var = (ol2) sparseArray.valueAt(i);
                    if ((ol2Var.a & j5) != j3) {
                        cp9 cp9Var4 = ol2Var.d;
                        if (cp9Var4 != null) {
                            ol2Var.d = null;
                            Iterator it = cp9Var4.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                        }
                        Iterator it2 = ol2Var.b.iterator();
                        while (it2.hasNext()) {
                            eo eoVar = (eo) it2.next();
                            switch (eoVar.a) {
                                case 0:
                                    fo foVar = (fo) eoVar.b;
                                    int i2 = foVar.T0 + 1;
                                    foVar.T0 = i2;
                                    if (i2 > 10) {
                                        foVar.U0 = true;
                                    }
                                    foVar.i();
                                    if (!foVar.X0) {
                                        break;
                                    } else {
                                        foVar.W0 = true;
                                        foVar.t();
                                        break;
                                    }
                                case 1:
                                    EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) eoVar.b;
                                    Field field = EditTextBoldCursor.I1;
                                    editTextBoldCursor.invalidate();
                                    break;
                                default:
                                    qi9 qi9Var = (qi9) eoVar.b;
                                    int i3 = qi9Var.M0 + 1;
                                    qi9Var.M0 = i3;
                                    if (i3 > 10) {
                                        qi9Var.N0 = true;
                                    }
                                    qi9Var.h();
                                    if (!qi9Var.Q0) {
                                        break;
                                    } else {
                                        qi9Var.P0 = true;
                                        qi9Var.t();
                                        break;
                                    }
                            }
                        }
                        Iterator it3 = ol2Var.c.iterator();
                        while (it3.hasNext()) {
                            ((Runnable) it3.next()).run();
                        }
                    }
                    i++;
                    j3 = 0;
                }
                Iterator it4 = cp9Var3.iterator();
                while (it4.hasNext()) {
                    ((View) it4.next()).invalidate();
                }
                Iterator it5 = cp9Var2.iterator();
                while (it5.hasNext()) {
                    ((Drawable) it5.next()).invalidateSelf();
                }
                cp9Var3.clear();
                cp9Var2.clear();
                if (this.n % 2 == 0) {
                    Iterator it6 = cp9Var.iterator();
                    while (it6.hasNext()) {
                        ((Drawable) it6.next()).invalidateSelf();
                    }
                    cp9Var.clear();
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

    public final ol2 f(int i) {
        int max = Math.max(1, Math.min(i, 60));
        SparseArray sparseArray = this.b;
        ol2 ol2Var = (ol2) sparseArray.get(max);
        if (ol2Var != null) {
            return ol2Var;
        }
        ol2 ol2Var2 = new ol2(r[max - 1]);
        sparseArray.put(max, ol2Var2);
        return ol2Var2;
    }

    public final void g(eo eoVar) {
        d();
        if (eoVar == null) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size() || ((ol2) sparseArray.valueAt(i)).b.remove(eoVar)) {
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
            if (i >= sparseArray.size() || ((ol2) sparseArray.valueAt(i)).c.remove(runnable)) {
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
            cp9 cp9Var = ((ol2) sparseArray.valueAt(i)).d;
            if (cp9Var != null && cp9Var.remove(runnable)) {
                return;
            } else {
                i++;
            }
        }
    }
}
