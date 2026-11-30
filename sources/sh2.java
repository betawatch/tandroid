// default package

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Iterator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sh2 implements Choreographer.FrameCallback {
    public static final long[] r;
    public static sh2 s;
    public final Choreographer a;
    public final SparseArray b;
    public final gc9 c;
    public final gc9 d;
    public final gc9 e;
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

    public sh2() {
        Choreographer choreographer = Choreographer.getInstance();
        this.a = choreographer;
        this.b = new SparseArray();
        this.c = new gc9(0, false);
        this.d = new gc9(0, false);
        this.e = new gc9(0, false);
        choreographer.postFrameCallback(this);
    }

    public static void c() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        llb.g("Choreographer60FpsContent must be used on the main thread");
    }

    public static sh2 d() {
        c();
        sh2 sh2Var = s;
        if (sh2Var != null) {
            return sh2Var;
        }
        sh2 sh2Var2 = new sh2();
        s = sh2Var2;
        return sh2Var2;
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

    public final void b(km kmVar, int i) {
        c();
        int max = Math.max(1, Math.min(i, 60));
        f(kmVar);
        e(max).b.add(kmVar);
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
                gc9 gc9Var = this.d;
                gc9 gc9Var2 = this.c;
                gc9 gc9Var3 = this.e;
                SparseArray sparseArray = this.b;
                long j5 = 1 << this.n;
                int i = 0;
                while (i < sparseArray.size()) {
                    rh2 rh2Var = (rh2) sparseArray.valueAt(i);
                    if ((rh2Var.a & j5) != j3) {
                        gc9 gc9Var4 = rh2Var.d;
                        if (gc9Var4 != null) {
                            rh2Var.d = null;
                            Iterator it = gc9Var4.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                        }
                        Iterator it2 = rh2Var.b.iterator();
                        while (it2.hasNext()) {
                            km kmVar = (km) it2.next();
                            switch (kmVar.a) {
                                case 0:
                                    lm lmVar = (lm) kmVar.b;
                                    int i2 = lmVar.R0 + 1;
                                    lmVar.R0 = i2;
                                    if (i2 > 10) {
                                        lmVar.S0 = true;
                                    }
                                    lmVar.i();
                                    if (!lmVar.V0) {
                                        break;
                                    } else {
                                        lmVar.U0 = true;
                                        lmVar.t();
                                        break;
                                    }
                                case 1:
                                    EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) kmVar.b;
                                    Field field = EditTextBoldCursor.F1;
                                    editTextBoldCursor.invalidate();
                                    break;
                                default:
                                    p59 p59Var = (p59) kmVar.b;
                                    int i3 = p59Var.L0 + 1;
                                    p59Var.L0 = i3;
                                    if (i3 > 10) {
                                        p59Var.M0 = true;
                                    }
                                    p59Var.h();
                                    if (!p59Var.P0) {
                                        break;
                                    } else {
                                        p59Var.O0 = true;
                                        p59Var.s();
                                        break;
                                    }
                            }
                        }
                        Iterator it3 = rh2Var.c.iterator();
                        while (it3.hasNext()) {
                            ((Runnable) it3.next()).run();
                        }
                    }
                    i++;
                    j3 = 0;
                }
                Iterator it4 = gc9Var3.iterator();
                while (it4.hasNext()) {
                    ((View) it4.next()).invalidate();
                }
                Iterator it5 = gc9Var2.iterator();
                while (it5.hasNext()) {
                    ((Drawable) it5.next()).invalidateSelf();
                }
                gc9Var3.clear();
                gc9Var2.clear();
                if (this.n % 2 == 0) {
                    Iterator it6 = gc9Var.iterator();
                    while (it6.hasNext()) {
                        ((Drawable) it6.next()).invalidateSelf();
                    }
                    gc9Var.clear();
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

    public final rh2 e(int i) {
        int max = Math.max(1, Math.min(i, 60));
        SparseArray sparseArray = this.b;
        rh2 rh2Var = (rh2) sparseArray.get(max);
        if (rh2Var != null) {
            return rh2Var;
        }
        rh2 rh2Var2 = new rh2(r[max - 1]);
        sparseArray.put(max, rh2Var2);
        return rh2Var2;
    }

    public final void f(km kmVar) {
        c();
        if (kmVar == null) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size() || ((rh2) sparseArray.valueAt(i)).b.remove(kmVar)) {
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
            if (i >= sparseArray.size() || ((rh2) sparseArray.valueAt(i)).c.remove(runnable)) {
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
            gc9 gc9Var = ((rh2) sparseArray.valueAt(i)).d;
            if (gc9Var != null && gc9Var.remove(runnable)) {
                return;
            } else {
                i++;
            }
        }
    }
}
