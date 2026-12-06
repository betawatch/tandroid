// default package

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Iterator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dj2 implements Choreographer.FrameCallback {
    public static final long[] r;
    public static dj2 s;
    public final Choreographer a;
    public final SparseArray b;
    public final qf9 c;
    public final qf9 d;
    public final qf9 e;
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

    public dj2() {
        Choreographer choreographer = Choreographer.getInstance();
        this.a = choreographer;
        this.b = new SparseArray();
        this.c = new qf9(0, false);
        this.d = new qf9(0, false);
        this.e = new qf9(0, false);
        choreographer.postFrameCallback(this);
    }

    public static void c() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        fpb.c("Choreographer60FpsContent must be used on the main thread");
    }

    public static dj2 d() {
        c();
        dj2 dj2Var = s;
        if (dj2Var != null) {
            return dj2Var;
        }
        dj2 dj2Var2 = new dj2();
        s = dj2Var2;
        return dj2Var2;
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

    public final void b(xm xmVar, int i) {
        c();
        int max = Math.max(1, Math.min(i, 60));
        f(xmVar);
        e(max).b.add(xmVar);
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
                qf9 qf9Var = this.d;
                qf9 qf9Var2 = this.c;
                qf9 qf9Var3 = this.e;
                SparseArray sparseArray = this.b;
                long j5 = 1 << this.n;
                int i = 0;
                while (i < sparseArray.size()) {
                    cj2 cj2Var = (cj2) sparseArray.valueAt(i);
                    if ((cj2Var.a & j5) != j3) {
                        qf9 qf9Var4 = cj2Var.d;
                        if (qf9Var4 != null) {
                            cj2Var.d = null;
                            Iterator it = qf9Var4.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                        }
                        Iterator it2 = cj2Var.b.iterator();
                        while (it2.hasNext()) {
                            xm xmVar = (xm) it2.next();
                            switch (xmVar.a) {
                                case 0:
                                    ym ymVar = (ym) xmVar.b;
                                    int i2 = ymVar.R0 + 1;
                                    ymVar.R0 = i2;
                                    if (i2 > 10) {
                                        ymVar.S0 = true;
                                    }
                                    ymVar.i();
                                    if (!ymVar.V0) {
                                        break;
                                    } else {
                                        ymVar.U0 = true;
                                        ymVar.t();
                                        break;
                                    }
                                case 1:
                                    EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) xmVar.b;
                                    Field field = EditTextBoldCursor.F1;
                                    editTextBoldCursor.invalidate();
                                    break;
                                default:
                                    d99 d99Var = (d99) xmVar.b;
                                    int i3 = d99Var.L0 + 1;
                                    d99Var.L0 = i3;
                                    if (i3 > 10) {
                                        d99Var.M0 = true;
                                    }
                                    d99Var.h();
                                    if (!d99Var.P0) {
                                        break;
                                    } else {
                                        d99Var.O0 = true;
                                        d99Var.t();
                                        break;
                                    }
                            }
                        }
                        Iterator it3 = cj2Var.c.iterator();
                        while (it3.hasNext()) {
                            ((Runnable) it3.next()).run();
                        }
                    }
                    i++;
                    j3 = 0;
                }
                Iterator it4 = qf9Var3.iterator();
                while (it4.hasNext()) {
                    ((View) it4.next()).invalidate();
                }
                Iterator it5 = qf9Var2.iterator();
                while (it5.hasNext()) {
                    ((Drawable) it5.next()).invalidateSelf();
                }
                qf9Var3.clear();
                qf9Var2.clear();
                if (this.n % 2 == 0) {
                    Iterator it6 = qf9Var.iterator();
                    while (it6.hasNext()) {
                        ((Drawable) it6.next()).invalidateSelf();
                    }
                    qf9Var.clear();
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

    public final cj2 e(int i) {
        int max = Math.max(1, Math.min(i, 60));
        SparseArray sparseArray = this.b;
        cj2 cj2Var = (cj2) sparseArray.get(max);
        if (cj2Var != null) {
            return cj2Var;
        }
        cj2 cj2Var2 = new cj2(r[max - 1]);
        sparseArray.put(max, cj2Var2);
        return cj2Var2;
    }

    public final void f(xm xmVar) {
        c();
        if (xmVar == null) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size() || ((cj2) sparseArray.valueAt(i)).b.remove(xmVar)) {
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
            if (i >= sparseArray.size() || ((cj2) sparseArray.valueAt(i)).c.remove(runnable)) {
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
            qf9 qf9Var = ((cj2) sparseArray.valueAt(i)).d;
            if (qf9Var != null && qf9Var.remove(runnable)) {
                return;
            } else {
                i++;
            }
        }
    }
}
