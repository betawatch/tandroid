// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ap9 extends vo9 {
    public static Paint e0;
    public final boolean Z;
    public final ArrayList a0;
    public final int[] b0;
    public final int c0;
    public po9 d0;

    public ap9(zp9 zp9Var, Rect rect, int i, TL_iv.pageBlockCollage pageblockcollage, boolean z) {
        super(zp9Var, rect, i);
        float f;
        int round;
        float f2;
        int i2;
        this.a0 = new ArrayList();
        this.Z = z;
        int i3 = 0;
        for (int i4 = 0; i4 < pageblockcollage.items.size(); i4++) {
            TL_iv.PageBlock pageBlock = pageblockcollage.items.get(i4);
            po9 po9Var = pageBlock instanceof TL_iv.pageBlockPhoto ? new po9(zp9Var, (TL_iv.pageBlockPhoto) pageBlock) : pageBlock instanceof TL_iv.pageBlockVideo ? new po9(zp9Var, (TL_iv.pageBlockVideo) pageBlock) : null;
            if (po9Var != null) {
                this.a0.add(po9Var);
            }
        }
        int i5 = this.c;
        ArrayList arrayList = this.a0;
        this.b0 = new int[arrayList.size()];
        if (arrayList.isEmpty()) {
            this.c0 = 0;
            return;
        }
        int i6 = 1;
        if (arrayList.size() == 1) {
            po9 po9Var2 = (po9) arrayList.get(0);
            float f3 = po9Var2.F;
            f3 = f3 <= 0.0f ? 1.0f : f3;
            int i7 = (int) (i5 / f3);
            Point point = gl.q;
            int max = (int) (Math.max(point.x, point.y) * 0.55f);
            if (i7 > max) {
                i5 = (int) (max * f3);
                i7 = max;
            }
            po9Var2.m(0, 0, i5, i7);
            this.b0[0] = 15;
            this.c0 = i7;
            return;
        }
        float[] fArr = new float[arrayList.size()];
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            fArr[i8] = ((po9) arrayList.get(i8)).F;
        }
        s77[] e = zp9.e(fArr);
        int i9 = 0;
        for (s77 s77Var : e) {
            i9 = Math.max(i9, (int) s77Var.d);
        }
        int i10 = i9 + 1;
        float[] fArr2 = new float[i10];
        for (s77 s77Var2 : e) {
            byte b = s77Var2.c;
            if (b == s77Var2.d) {
                fArr2[b] = Math.max(fArr2[b], s77Var2.f);
            }
        }
        int length = e.length;
        int i11 = 0;
        while (i11 < length) {
            s77 s77Var3 = e[i11];
            int i12 = s77Var3.c;
            byte b2 = s77Var3.d;
            if (i12 != b2) {
                int i13 = (b2 - i12) + i6;
                float[] fArr3 = s77Var3.m;
                if (fArr3 == null || fArr3.length != i13) {
                    i2 = i6;
                    float f4 = s77Var3.f / i13;
                    while (i12 <= s77Var3.d) {
                        fArr2[i12] = Math.max(fArr2[i12], f4);
                        i12++;
                    }
                    i11++;
                    i6 = i2;
                } else {
                    int i14 = 0;
                    while (i14 < i13) {
                        int i15 = s77Var3.c + i14;
                        fArr2[i15] = Math.max(fArr2[i15], s77Var3.m[i14]);
                        i14++;
                        i6 = i6;
                    }
                }
            }
            i2 = i6;
            i11++;
            i6 = i2;
        }
        Point point2 = gl.q;
        float max2 = Math.max(point2.x, point2.y) * 0.5f;
        int[] iArr = new int[i9 + 2];
        float f5 = 0.0f;
        for (int i16 = 0; i16 <= i9; i16++) {
            iArr[i16] = Math.round(f5 * max2);
            f5 += fArr2[i16];
        }
        iArr[i10] = Math.round(f5 * max2);
        int M = gl.M(this.a.C() ? 3.0f : 2.0f);
        int i17 = 0;
        while (i17 < e.length) {
            s77 s77Var4 = e[i17];
            int i18 = iArr[s77Var4.c];
            int i19 = iArr[s77Var4.d + 1] - i18;
            float f6 = 1000.0f;
            if (s77Var4.j > 0) {
                round = Math.round((r12 * i5) / 1000.0f);
                f = 1000.0f;
            } else {
                int i20 = i3;
                int i21 = i20;
                while (i20 < e.length) {
                    if (i20 == i17) {
                        f2 = f6;
                    } else {
                        s77 s77Var5 = e[i20];
                        f2 = f6;
                        byte b3 = s77Var5.c;
                        byte b4 = s77Var4.c;
                        if (b3 <= b4 && s77Var5.d >= b4 && s77Var5.a < s77Var4.a) {
                            i21 += s77Var5.e;
                        }
                    }
                    i20++;
                    f6 = f2;
                }
                f = f6;
                round = Math.round((i21 * i5) / f);
            }
            int round2 = (s77Var4.l & 2) != 0 ? i5 - round : Math.round((s77Var4.e * i5) / f) - M;
            if ((s77Var4.l & 8) == 0) {
                i19 -= M;
            }
            ((po9) arrayList.get(i17)).m(round, i18, Math.max(0, round2), Math.max(0, i19));
            this.b0[i17] = s77Var4.l;
            i17++;
            i3 = 0;
        }
        this.c0 = iArr[i10];
    }

    @Override // vo9
    public final void C(int i, Rect rect) {
        if (i >= 0) {
            ArrayList arrayList = this.a0;
            if (i < arrayList.size()) {
                po9 po9Var = (po9) arrayList.get(i);
                Rect rect2 = this.b;
                int i2 = rect2.left + po9Var.G;
                int i3 = ((int) this.P) + rect2.top + po9Var.H;
                rect.set(i2, i3, po9Var.I + i2, po9Var.J + i3);
            }
        }
    }

    @Override // vo9
    public final int D() {
        return this.a0.size();
    }

    @Override // vo9
    public final CharSequence F(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.a0;
        if (i < arrayList.size()) {
            return ((po9) arrayList.get(i)).f();
        }
        return null;
    }

    @Override // vo9
    public final int J() {
        return this.c0;
    }

    @Override // vo9
    public final int K() {
        return L();
    }

    @Override // vo9
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.c + rect.right;
    }

    @Override // vo9
    public final void U() {
        ArrayList arrayList = this.a0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            po9 po9Var = (po9) obj;
            View view = this.Y;
            po9Var.T = view;
            ImageReceiver imageReceiver = po9Var.c;
            imageReceiver.p0(view);
            imageReceiver.I();
            ImageReceiver imageReceiver2 = po9Var.d;
            imageReceiver2.p0(view);
            imageReceiver2.I();
            po9Var.d(view);
            po9Var.n(view, false);
        }
    }

    @Override // vo9
    public final boolean V(int i, View view) {
        if (i < 0) {
            return false;
        }
        ArrayList arrayList = this.a0;
        if (i < arrayList.size()) {
            return ((po9) arrayList.get(i)).j(view);
        }
        return false;
    }

    @Override // vo9
    public final void W() {
        ArrayList arrayList = this.a0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            po9 po9Var = (po9) obj;
            po9Var.c.K();
            po9Var.d.K();
            po9Var.e = null;
            tr3.q(po9Var.a.a).v(po9Var);
        }
    }

    @Override // vo9
    public final void X(Canvas canvas) {
        float f;
        ap9 ap9Var = this;
        boolean z = true;
        if (e0 == null) {
            Paint paint = new Paint(1);
            e0 = paint;
            paint.setColor(251658240);
        }
        boolean S = ap9Var.S();
        int M = gl.M(2.0f);
        zp9 zp9Var = ap9Var.a;
        int i = (S || zp9Var.C()) ? 0 : zp9Var.S - M;
        int i2 = (S || zp9Var.C()) ? 0 : zp9Var.T - M;
        int i3 = ap9Var.c;
        float f2 = (i3 <= 0 || (i <= 0 && i2 <= 0)) ? 1.0f : ((i3 + i) + i2) / i3;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = ap9Var.a0;
            if (i4 >= arrayList.size()) {
                return;
            }
            po9 po9Var = (po9) arrayList.get(i4);
            int i5 = po9Var.G;
            ImageReceiver imageReceiver = po9Var.c;
            int round = Math.round(i5 * f2) - i;
            int round2 = Math.round(po9Var.I * f2);
            int[] iArr = ap9Var.b0;
            int i6 = (iArr == null || i4 >= iArr.length) ? 0 : iArr[i4];
            boolean z2 = (i6 & 4) != 0 ? z : false;
            boolean z3 = (i6 & 8) != 0 ? z : false;
            boolean z4 = (i6 & 1) != 0 ? z : false;
            boolean z5 = (i6 & 2) != 0 ? z : false;
            if (S) {
                int M2 = gl.M(8.0f);
                imageReceiver.r0((z2 && z4) ? M2 : 0, (z2 && z5) ? M2 : 0, (z3 && z5) ? M2 : 0, (z3 && z4) ? M2 : 0);
                f = 1.0f;
            } else {
                int i7 = vja.U0;
                f = 1.0f;
                int M3 = i7 > 2 ? gl.M(i7 - 2) : gl.M(i7);
                int min = Math.min(gl.M(3.0f), M3);
                if (zp9Var.C()) {
                    imageReceiver.q0(gl.M(12.0f));
                } else {
                    boolean z6 = ap9Var.Z;
                    int i8 = (z2 && z4) ? (!z6 || zp9Var.A() || (!zp9Var.D() && zp9Var.F())) ? min : M3 : 0;
                    if (!z2 || !z5) {
                        M3 = 0;
                    } else if (!z6 || zp9Var.A() || (zp9Var.D() && zp9Var.F())) {
                        M3 = min;
                    }
                    int i9 = (z3 && z5) ? min : 0;
                    if (!z3 || !z4) {
                        min = 0;
                    }
                    imageReceiver.r0(i8, M3, i9, min);
                }
            }
            float f3 = round;
            imageReceiver.i0(f3, po9Var.H, round2, po9Var.J);
            if (!imageReceiver.B() || imageReceiver.i1 != f) {
                canvas.drawRect(f3, po9Var.H, round + round2, r2 + po9Var.J, e0);
            }
            po9Var.c(canvas);
            i4++;
            z = true;
            ap9Var = this;
        }
    }

    @Override // vo9
    public final boolean Z(MotionEvent motionEvent) {
        ArrayList arrayList = this.a0;
        int actionMasked = motionEvent.getActionMasked();
        Rect rect = this.b;
        motionEvent.offsetLocation(-rect.left, -rect.top);
        try {
            if (actionMasked == 0) {
                this.d0 = null;
                for (int i = 0; i < arrayList.size(); i++) {
                    po9 po9Var = (po9) arrayList.get(i);
                    if (po9Var.g(motionEvent.getX(), motionEvent.getY()) && po9Var.k(this.Y, motionEvent)) {
                        this.d0 = po9Var;
                        return true;
                    }
                }
            } else {
                po9 po9Var2 = this.d0;
                if (po9Var2 != null) {
                    boolean k = po9Var2.k(this.Y, motionEvent);
                    if (actionMasked == 1 || actionMasked == 3) {
                        this.d0 = null;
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
