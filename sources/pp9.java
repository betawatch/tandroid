// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class pp9 extends np9 {
    public final op9[] Z;
    public final int a0;
    public int b0;
    public op9 c0;
    public op9 d0;
    public final tk2 e0;

    public pp9(rq9 rq9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(rq9Var, rect, i);
        this.b0 = -1;
        this.e0 = new tk2(new v59(this, (byte) 5));
        this.Z = new op9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            op9[] op9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            op9VarArr[i2] = new op9(rq9Var, i, rq9Var.l(pageButton.text, rq9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, anb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new n99(this, (byte) 15));
        }
        if (pageblockbuttonrow.align_left) {
            this.a0 = 1;
        } else if (pageblockbuttonrow.align_center) {
            this.a0 = 3;
        } else if (pageblockbuttonrow.align_right) {
            this.a0 = 2;
        } else {
            this.a0 = 4;
        }
        l0(k0());
    }

    @Override // np9
    public final int J() {
        op9[] op9VarArr = this.Z;
        int M = op9VarArr.length == 0 ? pl.M(this.a.M + 18) : op9VarArr[0].c();
        Rect rect = this.b;
        return pl.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // np9
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override // np9
    public final boolean R() {
        return this.d0 != null;
    }

    @Override // np9
    public final void U() {
        for (op9 op9Var : this.Z) {
            op9Var.a.k(this.Y);
        }
    }

    @Override // np9
    public final void W() {
        for (op9 op9Var : this.Z) {
            op9Var.a.h(this.Y);
        }
    }

    @Override // np9
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.Y;
        if (view == null) {
            return false;
        }
        return this.e0.a(view, motionEvent);
    }

    public final op9 j0(float f, float f2) {
        n0();
        op9[] op9VarArr = this.Z;
        int M = op9VarArr.length == 0 ? pl.M(this.a.M + 18) : op9VarArr[0].c();
        float J = (J() - M) / 2.0f;
        if (f2 < J || f2 > J + M) {
            return null;
        }
        for (op9 op9Var : op9VarArr) {
            if (f >= op9Var.d && f <= r1 + op9Var.e) {
                return op9Var;
            }
        }
        return null;
    }

    public final int k0() {
        op9[] op9VarArr = this.Z;
        int length = op9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * pl.M(7.0f);
        for (op9 op9Var : op9VarArr) {
            M += op9Var.h();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.b0 = i;
        op9[] op9VarArr = this.Z;
        int length = op9VarArr.length;
        if (length != 0) {
            int M = pl.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (op9 op9Var : op9VarArr) {
                int h = op9Var.h();
                op9Var.e = h;
                i6 += h;
            }
            int i7 = this.a0;
            if (i6 > max) {
                int i8 = 0;
                for (op9 op9Var2 : op9VarArr) {
                    i8 += op9Var2.e - op9Var2.e();
                }
                if (i8 <= 0) {
                    for (op9 op9Var3 : op9VarArr) {
                        op9Var3.e = op9Var3.e();
                    }
                } else {
                    int min = Math.min(i6 - max, i8);
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < op9VarArr.length) {
                        op9 op9Var4 = op9VarArr[i9];
                        int e = op9Var4.e - op9Var4.e();
                        if (i9 == op9VarArr.length - 1) {
                            i4 = min - i10;
                            i3 = i9;
                        } else {
                            i3 = i9;
                            i4 = (int) ((min * e) / i8);
                        }
                        int min2 = Math.min(i4, e);
                        op9Var4.e -= min2;
                        i10 += min2;
                        i9 = i3 + 1;
                    }
                }
            } else if (i7 == 4) {
                boolean[] zArr = new boolean[op9VarArr.length];
                int length2 = op9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i11 = max / length2;
                    z = false;
                    for (int i12 = 0; i12 < op9VarArr.length; i12++) {
                        if (!zArr[i12] && (i2 = op9VarArr[i12].e) > i11) {
                            zArr[i12] = true;
                            max -= i2;
                            length2--;
                            z = true;
                        }
                    }
                }
                if (length2 > 0) {
                    int i13 = max / length2;
                    int i14 = max - (length2 * i13);
                    for (int i15 = 0; i15 < op9VarArr.length; i15++) {
                        if (!zArr[i15]) {
                            int i16 = i14 - 1;
                            op9VarArr[i15].e = (i14 > 0 ? 1 : 0) + i13;
                            i14 = i16;
                        }
                    }
                }
            }
            for (op9 op9Var5 : op9VarArr) {
                i5 += op9Var5.e;
            }
            int F = op8.F(i7);
            int i17 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (op9 op9Var6 : op9VarArr) {
                op9Var6.d = i17;
                i17 += op9Var6.e + M;
            }
        }
    }

    public final void m0(op9 op9Var) {
        op9 op9Var2 = this.c0;
        if (op9Var2 != op9Var) {
            if (op9Var2 != null) {
                op9Var2.m(false);
            }
            this.c0 = op9Var;
            if (op9Var != null) {
                op9Var.m(true);
            }
        }
    }

    public final void n0() {
        rq9 rq9Var = this.a;
        int i = rq9Var.C;
        int i2 = rq9Var.S;
        int i3 = ((i + i2) + rq9Var.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override // np9
    public final void r(Canvas canvas) {
        n0();
        for (op9 op9Var : this.Z) {
            canvas.save();
            canvas.translate(op9Var.d, Math.round((J() - op9Var.c()) / 2.0f));
            op9Var.a(canvas);
            canvas.restore();
        }
    }
}
