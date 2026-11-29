// default package

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Iterator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qi2 implements Choreographer.FrameCallback {
    public static final long[] r;
    public static qi2 s;
    public final Choreographer a;
    public final SparseArray b;
    public final jb9 c;
    public final jb9 d;
    public final jb9 e;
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

    public qi2() {
        Choreographer choreographer = Choreographer.getInstance();
        this.a = choreographer;
        this.b = new SparseArray();
        this.c = new jb9(0, false);
        this.d = new jb9(0, false);
        this.e = new jb9(0, false);
        choreographer.postFrameCallback(this);
    }

    public static void c() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        okb.g("Choreographer60FpsContent must be used on the main thread");
    }

    public static qi2 d() {
        c();
        qi2 qi2Var = s;
        if (qi2Var != null) {
            return qi2Var;
        }
        qi2 qi2Var2 = new qi2();
        s = qi2Var2;
        return qi2Var2;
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

    public final void b(kn knVar, int i) {
        c();
        int max = Math.max(1, Math.min(i, 60));
        f(knVar);
        e(max).b.add(knVar);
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
                jb9 jb9Var = this.d;
                jb9 jb9Var2 = this.c;
                jb9 jb9Var3 = this.e;
                SparseArray sparseArray = this.b;
                long j5 = 1 << this.n;
                int i = 0;
                while (i < sparseArray.size()) {
                    pi2 pi2Var = (pi2) sparseArray.valueAt(i);
                    if ((pi2Var.a & j5) != j3) {
                        jb9 jb9Var4 = pi2Var.d;
                        if (jb9Var4 != null) {
                            pi2Var.d = null;
                            Iterator it = jb9Var4.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                        }
                        Iterator it2 = pi2Var.b.iterator();
                        while (it2.hasNext()) {
                            kn knVar = (kn) it2.next();
                            switch (knVar.a) {
                                case 0:
                                    ln lnVar = (ln) knVar.b;
                                    int i2 = lnVar.R0 + 1;
                                    lnVar.R0 = i2;
                                    if (i2 > 10) {
                                        lnVar.S0 = true;
                                    }
                                    lnVar.i();
                                    if (!lnVar.V0) {
                                        break;
                                    } else {
                                        lnVar.U0 = true;
                                        lnVar.t();
                                        break;
                                    }
                                case 1:
                                    EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) knVar.b;
                                    Field field = EditTextBoldCursor.F1;
                                    editTextBoldCursor.invalidate();
                                    break;
                                default:
                                    q49 q49Var = (q49) knVar.b;
                                    int i3 = q49Var.L0 + 1;
                                    q49Var.L0 = i3;
                                    if (i3 > 10) {
                                        q49Var.M0 = true;
                                    }
                                    q49Var.h();
                                    if (!q49Var.P0) {
                                        break;
                                    } else {
                                        q49Var.O0 = true;
                                        q49Var.s();
                                        break;
                                    }
                            }
                        }
                        Iterator it3 = pi2Var.c.iterator();
                        while (it3.hasNext()) {
                            ((Runnable) it3.next()).run();
                        }
                    }
                    i++;
                    j3 = 0;
                }
                Iterator it4 = jb9Var3.iterator();
                while (it4.hasNext()) {
                    ((View) it4.next()).invalidate();
                }
                Iterator it5 = jb9Var2.iterator();
                while (it5.hasNext()) {
                    ((Drawable) it5.next()).invalidateSelf();
                }
                jb9Var3.clear();
                jb9Var2.clear();
                if (this.n % 2 == 0) {
                    Iterator it6 = jb9Var.iterator();
                    while (it6.hasNext()) {
                        ((Drawable) it6.next()).invalidateSelf();
                    }
                    jb9Var.clear();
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

    public final pi2 e(int i) {
        int max = Math.max(1, Math.min(i, 60));
        SparseArray sparseArray = this.b;
        pi2 pi2Var = (pi2) sparseArray.get(max);
        if (pi2Var != null) {
            return pi2Var;
        }
        pi2 pi2Var2 = new pi2(r[max - 1]);
        sparseArray.put(max, pi2Var2);
        return pi2Var2;
    }

    public final void f(kn knVar) {
        c();
        if (knVar == null) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size() || ((pi2) sparseArray.valueAt(i)).b.remove(knVar)) {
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
            if (i >= sparseArray.size() || ((pi2) sparseArray.valueAt(i)).c.remove(runnable)) {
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
            jb9 jb9Var = ((pi2) sparseArray.valueAt(i)).d;
            if (jb9Var != null && jb9Var.remove(runnable)) {
                return;
            } else {
                i++;
            }
        }
    }
}
