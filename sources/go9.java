// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class go9 extends bo9 {
    public static Paint h0;
    public final boolean c0;
    public final ArrayList d0;
    public final int[] e0;
    public final int f0;
    public vn9 g0;

    public go9(fp9 fp9Var, Rect rect, int i, jkc jkcVar, boolean z) {
        super(fp9Var, rect, i);
        float f;
        int round;
        float f2;
        int i2;
        this.d0 = new ArrayList();
        this.c0 = z;
        int i3 = 0;
        for (int i4 = 0; i4 < jkcVar.items.size(); i4++) {
            wjc wjcVar = jkcVar.items.get(i4);
            vn9 vn9Var = wjcVar instanceof jlc ? new vn9(fp9Var, (jlc) wjcVar) : wjcVar instanceof wlc ? new vn9(fp9Var, (wlc) wjcVar) : null;
            if (vn9Var != null) {
                this.d0.add(vn9Var);
            }
        }
        int i5 = this.c;
        ArrayList arrayList = this.d0;
        this.e0 = new int[arrayList.size()];
        if (arrayList.isEmpty()) {
            this.f0 = 0;
            return;
        }
        int i6 = 1;
        if (arrayList.size() == 1) {
            vn9 vn9Var2 = (vn9) arrayList.get(0);
            float f3 = vn9Var2.I;
            f3 = f3 <= 0.0f ? 1.0f : f3;
            int i7 = (int) (i5 / f3);
            Point point = pm.q;
            int max = (int) (Math.max(point.x, point.y) * 0.55f);
            if (i7 > max) {
                i5 = (int) (max * f3);
                i7 = max;
            }
            vn9Var2.l(0, 0, i5, i7);
            this.e0[0] = 15;
            this.f0 = i7;
            return;
        }
        float[] fArr = new float[arrayList.size()];
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            fArr[i8] = ((vn9) arrayList.get(i8)).I;
        }
        r77[] e = fp9.e(fArr);
        int i9 = 0;
        for (r77 r77Var : e) {
            i9 = Math.max(i9, (int) r77Var.d);
        }
        int i10 = i9 + 1;
        float[] fArr2 = new float[i10];
        for (r77 r77Var2 : e) {
            byte b = r77Var2.c;
            if (b == r77Var2.d) {
                fArr2[b] = Math.max(fArr2[b], r77Var2.f);
            }
        }
        int length = e.length;
        int i11 = 0;
        while (i11 < length) {
            r77 r77Var3 = e[i11];
            int i12 = r77Var3.c;
            byte b2 = r77Var3.d;
            if (i12 != b2) {
                int i13 = (b2 - i12) + i6;
                float[] fArr3 = r77Var3.m;
                if (fArr3 == null || fArr3.length != i13) {
                    i2 = i6;
                    float f4 = r77Var3.f / i13;
                    while (i12 <= r77Var3.d) {
                        fArr2[i12] = Math.max(fArr2[i12], f4);
                        i12++;
                    }
                    i11++;
                    i6 = i2;
                } else {
                    int i14 = 0;
                    while (i14 < i13) {
                        int i15 = r77Var3.c + i14;
                        fArr2[i15] = Math.max(fArr2[i15], r77Var3.m[i14]);
                        i14++;
                        i6 = i6;
                    }
                }
            }
            i2 = i6;
            i11++;
            i6 = i2;
        }
        Point point2 = pm.q;
        float max2 = Math.max(point2.x, point2.y) * 0.5f;
        int[] iArr = new int[i9 + 2];
        float f5 = 0.0f;
        for (int i16 = 0; i16 <= i9; i16++) {
            iArr[i16] = Math.round(f5 * max2);
            f5 += fArr2[i16];
        }
        iArr[i10] = Math.round(f5 * max2);
        int M = pm.M(this.a.C() ? 3.0f : 2.0f);
        int i17 = 0;
        while (i17 < e.length) {
            r77 r77Var4 = e[i17];
            int i18 = iArr[r77Var4.c];
            int i19 = iArr[r77Var4.d + 1] - i18;
            float f6 = 1000.0f;
            if (r77Var4.j > 0) {
                round = Math.round((r12 * i5) / 1000.0f);
                f = 1000.0f;
            } else {
                int i20 = i3;
                int i21 = i20;
                while (i20 < e.length) {
                    if (i20 == i17) {
                        f2 = f6;
                    } else {
                        r77 r77Var5 = e[i20];
                        f2 = f6;
                        byte b3 = r77Var5.c;
                        byte b4 = r77Var4.c;
                        if (b3 <= b4 && r77Var5.d >= b4 && r77Var5.a < r77Var4.a) {
                            i21 += r77Var5.e;
                        }
                    }
                    i20++;
                    f6 = f2;
                }
                f = f6;
                round = Math.round((i21 * i5) / f);
            }
            int round2 = (r77Var4.l & 2) != 0 ? i5 - round : Math.round((r77Var4.e * i5) / f) - M;
            if ((r77Var4.l & 8) == 0) {
                i19 -= M;
            }
            ((vn9) arrayList.get(i17)).l(round, i18, Math.max(0, round2), Math.max(0, i19));
            this.e0[i17] = r77Var4.l;
            i17++;
            i3 = 0;
        }
        this.f0 = iArr[i10];
    }

    @Override // bo9
    public final void B(int i, Rect rect) {
        if (i >= 0) {
            ArrayList arrayList = this.d0;
            if (i < arrayList.size()) {
                vn9 vn9Var = (vn9) arrayList.get(i);
                Rect rect2 = this.b;
                int i2 = rect2.left + vn9Var.J;
                int i3 = ((int) this.S) + rect2.top + vn9Var.K;
                rect.set(i2, i3, vn9Var.L + i2, vn9Var.M + i3);
            }
        }
    }

    @Override // bo9
    public final int C() {
        return this.d0.size();
    }

    @Override // bo9
    public final CharSequence E(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.d0;
        if (i < arrayList.size()) {
            return ((vn9) arrayList.get(i)).f();
        }
        return null;
    }

    @Override // bo9
    public final int J() {
        return this.f0;
    }

    @Override // bo9
    public final int K() {
        return L();
    }

    @Override // bo9
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.c + rect.right;
    }

    @Override // bo9
    public final void U() {
        ArrayList arrayList = this.d0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vn9 vn9Var = (vn9) obj;
            View view = this.b0;
            vn9Var.W = view;
            ImageReceiver imageReceiver = vn9Var.c;
            imageReceiver.n0(view);
            imageReceiver.H();
            ImageReceiver imageReceiver2 = vn9Var.d;
            imageReceiver2.n0(view);
            imageReceiver2.H();
            vn9Var.d(view);
            vn9Var.n(view, false);
        }
    }

    @Override // bo9
    public final boolean V(int i, View view) {
        if (i < 0) {
            return false;
        }
        ArrayList arrayList = this.d0;
        if (i < arrayList.size()) {
            return ((vn9) arrayList.get(i)).j(view);
        }
        return false;
    }

    @Override // bo9
    public final void W() {
        ArrayList arrayList = this.d0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vn9 vn9Var = (vn9) obj;
            vn9Var.c.J();
            vn9Var.d.J();
            vn9Var.e = null;
            ls3.q(vn9Var.a.a).v(vn9Var);
        }
    }

    @Override // bo9
    public final void X(Canvas canvas) {
        float f;
        go9 go9Var = this;
        boolean z = true;
        if (h0 == null) {
            Paint paint = new Paint(1);
            h0 = paint;
            paint.setColor(251658240);
        }
        boolean R = go9Var.R();
        int M = pm.M(2.0f);
        fp9 fp9Var = go9Var.a;
        int i = (R || fp9Var.C()) ? 0 : fp9Var.S - M;
        int i2 = (R || fp9Var.C()) ? 0 : fp9Var.T - M;
        int i3 = go9Var.c;
        float f2 = (i3 <= 0 || (i <= 0 && i2 <= 0)) ? 1.0f : ((i3 + i) + i2) / i3;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = go9Var.d0;
            if (i4 >= arrayList.size()) {
                return;
            }
            vn9 vn9Var = (vn9) arrayList.get(i4);
            int i5 = vn9Var.J;
            ImageReceiver imageReceiver = vn9Var.c;
            int round = Math.round(i5 * f2) - i;
            int round2 = Math.round(vn9Var.L * f2);
            int[] iArr = go9Var.e0;
            int i6 = (iArr == null || i4 >= iArr.length) ? 0 : iArr[i4];
            boolean z2 = (i6 & 4) != 0 ? z : false;
            boolean z3 = (i6 & 8) != 0 ? z : false;
            boolean z4 = (i6 & 1) != 0 ? z : false;
            boolean z5 = (i6 & 2) != 0 ? z : false;
            if (R) {
                int M2 = pm.M(8.0f);
                imageReceiver.p0((z2 && z4) ? M2 : 0, (z2 && z5) ? M2 : 0, (z3 && z5) ? M2 : 0, (z3 && z4) ? M2 : 0);
                f = 1.0f;
            } else {
                int i7 = oia.U0;
                f = 1.0f;
                int M3 = i7 > 2 ? pm.M(i7 - 2) : pm.M(i7);
                int min = Math.min(pm.M(3.0f), M3);
                if (fp9Var.C()) {
                    imageReceiver.o0(pm.M(12.0f));
                } else {
                    boolean z6 = go9Var.c0;
                    int i8 = (z2 && z4) ? (!z6 || fp9Var.A() || (!fp9Var.D() && fp9Var.F())) ? min : M3 : 0;
                    if (!z2 || !z5) {
                        M3 = 0;
                    } else if (!z6 || fp9Var.A() || (fp9Var.D() && fp9Var.F())) {
                        M3 = min;
                    }
                    int i9 = (z3 && z5) ? min : 0;
                    if (!z3 || !z4) {
                        min = 0;
                    }
                    imageReceiver.p0(i8, M3, i9, min);
                }
            }
            float f3 = round;
            imageReceiver.g0(f3, vn9Var.K, round2, vn9Var.M);
            if (!imageReceiver.A() || imageReceiver.l1 != f) {
                canvas.drawRect(f3, vn9Var.K, round + round2, r2 + vn9Var.M, h0);
            }
            vn9Var.c(canvas);
            i4++;
            z = true;
            go9Var = this;
        }
    }

    @Override // bo9
    public final boolean Z(MotionEvent motionEvent) {
        ArrayList arrayList = this.d0;
        int actionMasked = motionEvent.getActionMasked();
        Rect rect = this.b;
        motionEvent.offsetLocation(-rect.left, -rect.top);
        try {
            if (actionMasked == 0) {
                this.g0 = null;
                for (int i = 0; i < arrayList.size(); i++) {
                    vn9 vn9Var = (vn9) arrayList.get(i);
                    if (vn9Var.g(motionEvent.getX(), motionEvent.getY()) && vn9Var.k(this.b0, motionEvent)) {
                        this.g0 = vn9Var;
                        return true;
                    }
                }
            } else {
                vn9 vn9Var2 = this.g0;
                if (vn9Var2 != null) {
                    boolean k = vn9Var2.k(this.b0, motionEvent);
                    if (actionMasked == 1 || actionMasked == 3) {
                        this.g0 = null;
                    }
                    return k;
                }
            }
            return false;
        } finally {
            motionEvent.offsetLocation(rect.left, rect.top);
        }
    }
}
