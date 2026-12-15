// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class bt9 extends zs9 {
    public final at9[] Z;
    public final int a0;
    public int b0;
    public at9 c0;
    public at9 d0;
    public final nl2 e0;

    public bt9(du9 du9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(du9Var, rect, i);
        this.b0 = -1;
        this.e0 = new nl2(new a09(this, (byte) 8));
        this.Z = new at9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            at9[] at9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            at9VarArr[i2] = new at9(du9Var, i, du9Var.l(pageButton.text, du9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, jrb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new j49(this, (byte) 26));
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

    @Override // zs9
    public final int J() {
        at9[] at9VarArr = this.Z;
        int M = at9VarArr.length == 0 ? bm.M(this.a.M + 18) : at9VarArr[0].d();
        Rect rect = this.b;
        return bm.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // zs9
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override // zs9
    public final boolean R() {
        return this.d0 != null;
    }

    @Override // zs9
    public final void U() {
        for (at9 at9Var : this.Z) {
            at9Var.a(this.Y);
        }
    }

    @Override // zs9
    public final void W() {
        for (at9 at9Var : this.Z) {
            at9Var.a.h(this.Y);
        }
    }

    @Override // zs9
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.Y;
        if (view == null) {
            return false;
        }
        return this.e0.a(view, motionEvent);
    }

    public final at9 j0(float f, float f2) {
        n0();
        at9[] at9VarArr = this.Z;
        int M = at9VarArr.length == 0 ? bm.M(this.a.M + 18) : at9VarArr[0].d();
        float J = (J() - M) / 2.0f;
        if (f2 < J || f2 > J + M) {
            return null;
        }
        for (at9 at9Var : at9VarArr) {
            if (f >= at9Var.d && f <= r1 + at9Var.e) {
                return at9Var;
            }
        }
        return null;
    }

    public final int k0() {
        at9[] at9VarArr = this.Z;
        int length = at9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * bm.M(7.0f);
        for (at9 at9Var : at9VarArr) {
            M += at9Var.i();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.b0 = i;
        at9[] at9VarArr = this.Z;
        int length = at9VarArr.length;
        if (length != 0) {
            int M = bm.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (at9 at9Var : at9VarArr) {
                int i7 = at9Var.i();
                at9Var.e = i7;
                i6 += i7;
            }
            int i8 = this.a0;
            if (i6 > max) {
                int i9 = 0;
                for (at9 at9Var2 : at9VarArr) {
                    i9 += at9Var2.e - at9Var2.f();
                }
                if (i9 <= 0) {
                    for (at9 at9Var3 : at9VarArr) {
                        at9Var3.e = at9Var3.f();
                    }
                } else {
                    int min = Math.min(i6 - max, i9);
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < at9VarArr.length) {
                        at9 at9Var4 = at9VarArr[i10];
                        int f = at9Var4.e - at9Var4.f();
                        if (i10 == at9VarArr.length - 1) {
                            i4 = min - i11;
                            i3 = i10;
                        } else {
                            i3 = i10;
                            i4 = (int) ((min * f) / i9);
                        }
                        int min2 = Math.min(i4, f);
                        at9Var4.e -= min2;
                        i11 += min2;
                        i10 = i3 + 1;
                    }
                }
            } else if (i8 == 4) {
                boolean[] zArr = new boolean[at9VarArr.length];
                int length2 = at9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i12 = max / length2;
                    z = false;
                    for (int i13 = 0; i13 < at9VarArr.length; i13++) {
                        if (!zArr[i13] && (i2 = at9VarArr[i13].e) > i12) {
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
                    for (int i16 = 0; i16 < at9VarArr.length; i16++) {
                        if (!zArr[i16]) {
                            int i17 = i15 - 1;
                            at9VarArr[i16].e = (i15 > 0 ? 1 : 0) + i14;
                            i15 = i17;
                        }
                    }
                }
            }
            for (at9 at9Var5 : at9VarArr) {
                i5 += at9Var5.e;
            }
            int F = dt8.F(i8);
            int i18 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (at9 at9Var6 : at9VarArr) {
                at9Var6.d = i18;
                i18 += at9Var6.e + M;
            }
        }
    }

    public final void m0(at9 at9Var) {
        at9 at9Var2 = this.c0;
        if (at9Var2 != at9Var) {
            if (at9Var2 != null) {
                at9Var2.n(false);
            }
            this.c0 = at9Var;
            if (at9Var != null) {
                at9Var.n(true);
            }
        }
    }

    public final void n0() {
        du9 du9Var = this.a;
        int i = du9Var.C;
        int i2 = du9Var.S;
        int i3 = ((i + i2) + du9Var.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override // zs9
    public final void r(Canvas canvas) {
        n0();
        for (at9 at9Var : this.Z) {
            canvas.save();
            canvas.translate(at9Var.d, Math.round((J() - at9Var.d()) / 2.0f));
            at9Var.b(canvas);
            canvas.restore();
        }
    }
}
