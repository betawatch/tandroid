// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class un9 extends sn9 {
    public final tn9[] Z;
    public final int a0;
    public int b0;
    public tn9 c0;
    public tn9 d0;
    public final mj2 e0;

    public un9(wo9 wo9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(wo9Var, rect, i);
        this.b0 = -1;
        this.e0 = new mj2(new d39(this, (byte) 6));
        this.Z = new tn9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            tn9[] tn9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            tn9VarArr[i2] = new tn9(wo9Var, i, wo9Var.l(pageButton.text, wo9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, blb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new j99(this, (byte) 11));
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

    @Override // sn9
    public final int J() {
        tn9[] tn9VarArr = this.Z;
        int M = tn9VarArr.length == 0 ? hl.M(this.a.M + 18) : tn9VarArr[0].c();
        Rect rect = this.b;
        return hl.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // sn9
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override // sn9
    public final boolean R() {
        return this.d0 != null;
    }

    @Override // sn9
    public final void U() {
        for (tn9 tn9Var : this.Z) {
            tn9Var.a.k(this.Y);
        }
    }

    @Override // sn9
    public final void W() {
        for (tn9 tn9Var : this.Z) {
            tn9Var.a.h(this.Y);
        }
    }

    @Override // sn9
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.Y;
        if (view == null) {
            return false;
        }
        return this.e0.a(view, motionEvent);
    }

    public final tn9 j0(float f, float f2) {
        n0();
        tn9[] tn9VarArr = this.Z;
        int M = tn9VarArr.length == 0 ? hl.M(this.a.M + 18) : tn9VarArr[0].c();
        float J = (J() - M) / 2.0f;
        if (f2 < J || f2 > J + M) {
            return null;
        }
        for (tn9 tn9Var : tn9VarArr) {
            if (f >= tn9Var.d && f <= r1 + tn9Var.e) {
                return tn9Var;
            }
        }
        return null;
    }

    public final int k0() {
        tn9[] tn9VarArr = this.Z;
        int length = tn9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * hl.M(7.0f);
        for (tn9 tn9Var : tn9VarArr) {
            M += tn9Var.h();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.b0 = i;
        tn9[] tn9VarArr = this.Z;
        int length = tn9VarArr.length;
        if (length != 0) {
            int M = hl.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (tn9 tn9Var : tn9VarArr) {
                int h = tn9Var.h();
                tn9Var.e = h;
                i6 += h;
            }
            int i7 = this.a0;
            if (i6 > max) {
                int i8 = 0;
                for (tn9 tn9Var2 : tn9VarArr) {
                    i8 += tn9Var2.e - tn9Var2.e();
                }
                if (i8 <= 0) {
                    for (tn9 tn9Var3 : tn9VarArr) {
                        tn9Var3.e = tn9Var3.e();
                    }
                } else {
                    int min = Math.min(i6 - max, i8);
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < tn9VarArr.length) {
                        tn9 tn9Var4 = tn9VarArr[i9];
                        int e = tn9Var4.e - tn9Var4.e();
                        if (i9 == tn9VarArr.length - 1) {
                            i4 = min - i10;
                            i3 = i9;
                        } else {
                            i3 = i9;
                            i4 = (int) ((min * e) / i8);
                        }
                        int min2 = Math.min(i4, e);
                        tn9Var4.e -= min2;
                        i10 += min2;
                        i9 = i3 + 1;
                    }
                }
            } else if (i7 == 4) {
                boolean[] zArr = new boolean[tn9VarArr.length];
                int length2 = tn9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i11 = max / length2;
                    z = false;
                    for (int i12 = 0; i12 < tn9VarArr.length; i12++) {
                        if (!zArr[i12] && (i2 = tn9VarArr[i12].e) > i11) {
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
                    for (int i15 = 0; i15 < tn9VarArr.length; i15++) {
                        if (!zArr[i15]) {
                            int i16 = i14 - 1;
                            tn9VarArr[i15].e = (i14 > 0 ? 1 : 0) + i13;
                            i14 = i16;
                        }
                    }
                }
            }
            for (tn9 tn9Var5 : tn9VarArr) {
                i5 += tn9Var5.e;
            }
            int F = tn8.F(i7);
            int i17 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (tn9 tn9Var6 : tn9VarArr) {
                tn9Var6.d = i17;
                i17 += tn9Var6.e + M;
            }
        }
    }

    public final void m0(tn9 tn9Var) {
        tn9 tn9Var2 = this.c0;
        if (tn9Var2 != tn9Var) {
            if (tn9Var2 != null) {
                tn9Var2.m(false);
            }
            this.c0 = tn9Var;
            if (tn9Var != null) {
                tn9Var.m(true);
            }
        }
    }

    public final void n0() {
        wo9 wo9Var = this.a;
        int i = wo9Var.C;
        int i2 = wo9Var.S;
        int i3 = ((i + i2) + wo9Var.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override // sn9
    public final void r(Canvas canvas) {
        n0();
        for (tn9 tn9Var : this.Z) {
            canvas.save();
            canvas.translate(tn9Var.d, Math.round((J() - tn9Var.c()) / 2.0f));
            tn9Var.a(canvas);
            canvas.restore();
        }
    }
}
