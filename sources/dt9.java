// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class dt9 extends bt9 {
    public final ct9[] Z;
    public final int a0;
    public int b0;
    public ct9 c0;
    public ct9 d0;
    public final nl2 e0;

    public dt9(gu9 gu9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(gu9Var, rect, i);
        this.b0 = -1;
        this.e0 = new nl2(new c09(this, (byte) 8));
        this.Z = new ct9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            ct9[] ct9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            ct9VarArr[i2] = new ct9(gu9Var, i, gu9Var.l(pageButton.text, gu9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, lrb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new j49(this, (byte) 27));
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

    @Override // bt9
    public final int J() {
        ct9[] ct9VarArr = this.Z;
        int M = ct9VarArr.length == 0 ? bm.M(this.a.M + 18) : ct9VarArr[0].d();
        Rect rect = this.b;
        return bm.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // bt9
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override // bt9
    public final boolean R() {
        return this.d0 != null;
    }

    @Override // bt9
    public final void U() {
        for (ct9 ct9Var : this.Z) {
            ct9Var.a(this.Y);
        }
    }

    @Override // bt9
    public final void W() {
        for (ct9 ct9Var : this.Z) {
            ct9Var.a.h(this.Y);
        }
    }

    @Override // bt9
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.Y;
        if (view == null) {
            return false;
        }
        return this.e0.a(view, motionEvent);
    }

    public final ct9 j0(float f, float f2) {
        n0();
        ct9[] ct9VarArr = this.Z;
        int M = ct9VarArr.length == 0 ? bm.M(this.a.M + 18) : ct9VarArr[0].d();
        float J = (J() - M) / 2.0f;
        if (f2 < J || f2 > J + M) {
            return null;
        }
        for (ct9 ct9Var : ct9VarArr) {
            if (f >= ct9Var.d && f <= r1 + ct9Var.e) {
                return ct9Var;
            }
        }
        return null;
    }

    public final int k0() {
        ct9[] ct9VarArr = this.Z;
        int length = ct9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * bm.M(7.0f);
        for (ct9 ct9Var : ct9VarArr) {
            M += ct9Var.i();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.b0 = i;
        ct9[] ct9VarArr = this.Z;
        int length = ct9VarArr.length;
        if (length != 0) {
            int M = bm.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (ct9 ct9Var : ct9VarArr) {
                int i7 = ct9Var.i();
                ct9Var.e = i7;
                i6 += i7;
            }
            int i8 = this.a0;
            if (i6 > max) {
                int i9 = 0;
                for (ct9 ct9Var2 : ct9VarArr) {
                    i9 += ct9Var2.e - ct9Var2.f();
                }
                if (i9 <= 0) {
                    for (ct9 ct9Var3 : ct9VarArr) {
                        ct9Var3.e = ct9Var3.f();
                    }
                } else {
                    int min = Math.min(i6 - max, i9);
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < ct9VarArr.length) {
                        ct9 ct9Var4 = ct9VarArr[i10];
                        int f = ct9Var4.e - ct9Var4.f();
                        if (i10 == ct9VarArr.length - 1) {
                            i4 = min - i11;
                            i3 = i10;
                        } else {
                            i3 = i10;
                            i4 = (int) ((min * f) / i9);
                        }
                        int min2 = Math.min(i4, f);
                        ct9Var4.e -= min2;
                        i11 += min2;
                        i10 = i3 + 1;
                    }
                }
            } else if (i8 == 4) {
                boolean[] zArr = new boolean[ct9VarArr.length];
                int length2 = ct9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i12 = max / length2;
                    z = false;
                    for (int i13 = 0; i13 < ct9VarArr.length; i13++) {
                        if (!zArr[i13] && (i2 = ct9VarArr[i13].e) > i12) {
                            zArr[i13] = true;
                            max -= i2;
                            length2--;
                            z = true;
                        }
                    }
                }
                if (length2 > 0) {
                    int i14 = max / length2;
                    int i15 = max - (length2 * i14);
                    for (int i16 = 0; i16 < ct9VarArr.length; i16++) {
                        if (!zArr[i16]) {
                            int i17 = i15 - 1;
                            ct9VarArr[i16].e = (i15 > 0 ? 1 : 0) + i14;
                            i15 = i17;
                        }
                    }
                }
            }
            for (ct9 ct9Var5 : ct9VarArr) {
                i5 += ct9Var5.e;
            }
            int F = ft8.F(i8);
            int i18 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (ct9 ct9Var6 : ct9VarArr) {
                ct9Var6.d = i18;
                i18 += ct9Var6.e + M;
            }
        }
    }

    public final void m0(ct9 ct9Var) {
        ct9 ct9Var2 = this.c0;
        if (ct9Var2 != ct9Var) {
            if (ct9Var2 != null) {
                ct9Var2.n(false);
            }
            this.c0 = ct9Var;
            if (ct9Var != null) {
                ct9Var.n(true);
            }
        }
    }

    public final void n0() {
        gu9 gu9Var = this.a;
        int i = gu9Var.C;
        int i2 = gu9Var.S;
        int i3 = ((i + i2) + gu9Var.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override // bt9
    public final void r(Canvas canvas) {
        n0();
        for (ct9 ct9Var : this.Z) {
            canvas.save();
            canvas.translate(ct9Var.d, Math.round((J() - ct9Var.d()) / 2.0f));
            ct9Var.b(canvas);
            canvas.restore();
        }
    }
}
