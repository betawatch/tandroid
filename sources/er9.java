// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class er9 extends cr9 {
    public final dr9[] Z;
    public final int a0;
    public int b0;
    public dr9 c0;
    public dr9 d0;
    public final xk2 e0;

    public er9(gs9 gs9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(gs9Var, rect, i);
        this.b0 = -1;
        this.e0 = new xk2(new he9(this, (byte) 4));
        this.Z = new dr9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            dr9[] dr9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            dr9VarArr[i2] = new dr9(gs9Var, i, gs9Var.l(pageButton.text, gs9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, vob.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new u79(this, (byte) 19));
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

    @Override // cr9
    public final int J() {
        dr9[] dr9VarArr = this.Z;
        int M = dr9VarArr.length == 0 ? ul.M(this.a.M + 18) : dr9VarArr[0].c();
        Rect rect = this.b;
        return ul.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // cr9
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override // cr9
    public final boolean R() {
        return this.d0 != null;
    }

    @Override // cr9
    public final void U() {
        for (dr9 dr9Var : this.Z) {
            dr9Var.a.k(this.Y);
        }
    }

    @Override // cr9
    public final void W() {
        for (dr9 dr9Var : this.Z) {
            dr9Var.a.h(this.Y);
        }
    }

    @Override // cr9
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.Y;
        if (view == null) {
            return false;
        }
        return this.e0.a(view, motionEvent);
    }

    public final dr9 j0(float f, float f2) {
        n0();
        dr9[] dr9VarArr = this.Z;
        int M = dr9VarArr.length == 0 ? ul.M(this.a.M + 18) : dr9VarArr[0].c();
        float J = (J() - M) / 2.0f;
        if (f2 < J || f2 > J + M) {
            return null;
        }
        for (dr9 dr9Var : dr9VarArr) {
            if (f >= dr9Var.d && f <= r1 + dr9Var.e) {
                return dr9Var;
            }
        }
        return null;
    }

    public final int k0() {
        dr9[] dr9VarArr = this.Z;
        int length = dr9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * ul.M(7.0f);
        for (dr9 dr9Var : dr9VarArr) {
            M += dr9Var.h();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.b0 = i;
        dr9[] dr9VarArr = this.Z;
        int length = dr9VarArr.length;
        if (length != 0) {
            int M = ul.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (dr9 dr9Var : dr9VarArr) {
                int h = dr9Var.h();
                dr9Var.e = h;
                i6 += h;
            }
            int i7 = this.a0;
            if (i6 > max) {
                int i8 = 0;
                for (dr9 dr9Var2 : dr9VarArr) {
                    i8 += dr9Var2.e - dr9Var2.e();
                }
                if (i8 <= 0) {
                    for (dr9 dr9Var3 : dr9VarArr) {
                        dr9Var3.e = dr9Var3.e();
                    }
                } else {
                    int min = Math.min(i6 - max, i8);
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < dr9VarArr.length) {
                        dr9 dr9Var4 = dr9VarArr[i9];
                        int e = dr9Var4.e - dr9Var4.e();
                        if (i9 == dr9VarArr.length - 1) {
                            i4 = min - i10;
                            i3 = i9;
                        } else {
                            i3 = i9;
                            i4 = (int) ((min * e) / i8);
                        }
                        int min2 = Math.min(i4, e);
                        dr9Var4.e -= min2;
                        i10 += min2;
                        i9 = i3 + 1;
                    }
                }
            } else if (i7 == 4) {
                boolean[] zArr = new boolean[dr9VarArr.length];
                int length2 = dr9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i11 = max / length2;
                    z = false;
                    for (int i12 = 0; i12 < dr9VarArr.length; i12++) {
                        if (!zArr[i12] && (i2 = dr9VarArr[i12].e) > i11) {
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
                    for (int i15 = 0; i15 < dr9VarArr.length; i15++) {
                        if (!zArr[i15]) {
                            int i16 = i14 - 1;
                            dr9VarArr[i15].e = (i14 > 0 ? 1 : 0) + i13;
                            i14 = i16;
                        }
                    }
                }
            }
            for (dr9 dr9Var5 : dr9VarArr) {
                i5 += dr9Var5.e;
            }
            int F = er8.F(i7);
            int i17 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (dr9 dr9Var6 : dr9VarArr) {
                dr9Var6.d = i17;
                i17 += dr9Var6.e + M;
            }
        }
    }

    public final void m0(dr9 dr9Var) {
        dr9 dr9Var2 = this.c0;
        if (dr9Var2 != dr9Var) {
            if (dr9Var2 != null) {
                dr9Var2.m(false);
            }
            this.c0 = dr9Var;
            if (dr9Var != null) {
                dr9Var.m(true);
            }
        }
    }

    public final void n0() {
        gs9 gs9Var = this.a;
        int i = gs9Var.C;
        int i2 = gs9Var.S;
        int i3 = ((i + i2) + gs9Var.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override // cr9
    public final void r(Canvas canvas) {
        n0();
        for (dr9 dr9Var : this.Z) {
            canvas.save();
            canvas.translate(dr9Var.d, Math.round((J() - dr9Var.c()) / 2.0f));
            dr9Var.a(canvas);
            canvas.restore();
        }
    }
}
