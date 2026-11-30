// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class nm9 extends lm9 {
    public final mm9[] X;
    public final int Y;
    public int Z;
    public mm9 a0;
    public mm9 b0;
    public final lj2 c0;

    public nm9(pn9 pn9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(pn9Var, rect, i);
        this.Z = -1;
        this.c0 = new lj2(new t29(this, (byte) 5));
        this.X = new mm9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            mm9[] mm9VarArr = this.X;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            mm9VarArr[i2] = new mm9(pn9Var, i, pn9Var.l(pageButton.text, pn9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, ujb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new d89(this, (byte) 11));
        }
        if (pageblockbuttonrow.align_left) {
            this.Y = 1;
        } else if (pageblockbuttonrow.align_center) {
            this.Y = 3;
        } else if (pageblockbuttonrow.align_right) {
            this.Y = 2;
        } else {
            this.Y = 4;
        }
        j0(i0());
    }

    @Override // lm9
    public final int H() {
        mm9[] mm9VarArr = this.X;
        int M = mm9VarArr.length == 0 ? gl.M(this.a.M + 18) : mm9VarArr[0].c();
        Rect rect = this.b;
        return gl.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // lm9
    public final int J() {
        Rect rect = this.b;
        return i0() + rect.left + rect.right;
    }

    @Override // lm9
    public final boolean P() {
        return this.b0 != null;
    }

    @Override // lm9
    public final void S() {
        for (mm9 mm9Var : this.X) {
            mm9Var.a.i(this.W);
        }
    }

    @Override // lm9
    public final void U() {
        for (mm9 mm9Var : this.X) {
            mm9Var.a.f(this.W);
        }
    }

    @Override // lm9
    public final boolean X(MotionEvent motionEvent) {
        View view = this.W;
        if (view == null) {
            return false;
        }
        return this.c0.a(view, motionEvent);
    }

    public final mm9 h0(float f, float f2) {
        l0();
        mm9[] mm9VarArr = this.X;
        int M = mm9VarArr.length == 0 ? gl.M(this.a.M + 18) : mm9VarArr[0].c();
        float H = (H() - M) / 2.0f;
        if (f2 < H || f2 > H + M) {
            return null;
        }
        for (mm9 mm9Var : mm9VarArr) {
            if (f >= mm9Var.d && f <= r1 + mm9Var.e) {
                return mm9Var;
            }
        }
        return null;
    }

    public final int i0() {
        mm9[] mm9VarArr = this.X;
        int length = mm9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * gl.M(7.0f);
        for (mm9 mm9Var : mm9VarArr) {
            M += mm9Var.h();
        }
        return Math.min(this.c, M);
    }

    public final void j0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.Z = i;
        mm9[] mm9VarArr = this.X;
        int length = mm9VarArr.length;
        if (length != 0) {
            int M = gl.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (mm9 mm9Var : mm9VarArr) {
                int h = mm9Var.h();
                mm9Var.e = h;
                i6 += h;
            }
            int i7 = this.Y;
            if (i6 > max) {
                int i8 = 0;
                for (mm9 mm9Var2 : mm9VarArr) {
                    i8 += mm9Var2.e - mm9Var2.e();
                }
                if (i8 <= 0) {
                    for (mm9 mm9Var3 : mm9VarArr) {
                        mm9Var3.e = mm9Var3.e();
                    }
                } else {
                    int min = Math.min(i6 - max, i8);
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < mm9VarArr.length) {
                        mm9 mm9Var4 = mm9VarArr[i9];
                        int e = mm9Var4.e - mm9Var4.e();
                        if (i9 == mm9VarArr.length - 1) {
                            i4 = min - i10;
                            i3 = i9;
                        } else {
                            i3 = i9;
                            i4 = (int) ((min * e) / i8);
                        }
                        int min2 = Math.min(i4, e);
                        mm9Var4.e -= min2;
                        i10 += min2;
                        i9 = i3 + 1;
                    }
                }
            } else if (i7 == 4) {
                boolean[] zArr = new boolean[mm9VarArr.length];
                int length2 = mm9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i11 = max / length2;
                    z = false;
                    for (int i12 = 0; i12 < mm9VarArr.length; i12++) {
                        if (!zArr[i12] && (i2 = mm9VarArr[i12].e) > i11) {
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
                    for (int i15 = 0; i15 < mm9VarArr.length; i15++) {
                        if (!zArr[i15]) {
                            int i16 = i14 - 1;
                            mm9VarArr[i15].e = (i14 > 0 ? 1 : 0) + i13;
                            i14 = i16;
                        }
                    }
                }
            }
            for (mm9 mm9Var5 : mm9VarArr) {
                i5 += mm9Var5.e;
            }
            int F = km8.F(i7);
            int i17 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (mm9 mm9Var6 : mm9VarArr) {
                mm9Var6.d = i17;
                i17 += mm9Var6.e + M;
            }
        }
    }

    public final void k0(mm9 mm9Var) {
        mm9 mm9Var2 = this.a0;
        if (mm9Var2 != mm9Var) {
            if (mm9Var2 != null) {
                mm9Var2.m(false);
            }
            this.a0 = mm9Var;
            if (mm9Var != null) {
                mm9Var.m(true);
            }
        }
    }

    public final void l0() {
        pn9 pn9Var = this.a;
        int i = pn9Var.C;
        int i2 = pn9Var.S;
        int i3 = ((i + i2) + pn9Var.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.Z != max) {
            j0(max);
        }
    }

    @Override // lm9
    public final void p(Canvas canvas) {
        l0();
        for (mm9 mm9Var : this.X) {
            canvas.save();
            canvas.translate(mm9Var.d, Math.round((H() - mm9Var.c()) / 2.0f));
            mm9Var.a(canvas);
            canvas.restore();
        }
    }
}
