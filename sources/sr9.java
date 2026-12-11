// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sr9 extends qr9 {
    public final rr9[] Z;
    public final int a0;
    public int b0;
    public rr9 c0;
    public rr9 d0;
    public final bl2 e0;

    public sr9(us9 us9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(us9Var, rect, i);
        this.b0 = -1;
        this.e0 = new bl2(new fu8(this, (byte) 9));
        this.Z = new rr9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            rr9[] rr9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            rr9VarArr[i2] = new rr9(us9Var, i, us9Var.l(pageButton.text, us9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, npb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new b59(this, (byte) 23));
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

    @Override // qr9
    public final int J() {
        rr9[] rr9VarArr = this.Z;
        int M = rr9VarArr.length == 0 ? am.M(this.a.M + 18) : rr9VarArr[0].c();
        Rect rect = this.b;
        return am.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // qr9
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override // qr9
    public final boolean R() {
        return this.d0 != null;
    }

    @Override // qr9
    public final void U() {
        for (rr9 rr9Var : this.Z) {
            rr9Var.a.k(this.Y);
        }
    }

    @Override // qr9
    public final void W() {
        for (rr9 rr9Var : this.Z) {
            rr9Var.a.h(this.Y);
        }
    }

    @Override // qr9
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.Y;
        if (view == null) {
            return false;
        }
        return this.e0.a(view, motionEvent);
    }

    public final rr9 j0(float f, float f2) {
        n0();
        rr9[] rr9VarArr = this.Z;
        int M = rr9VarArr.length == 0 ? am.M(this.a.M + 18) : rr9VarArr[0].c();
        float J = (J() - M) / 2.0f;
        if (f2 < J || f2 > J + M) {
            return null;
        }
        for (rr9 rr9Var : rr9VarArr) {
            if (f >= rr9Var.d && f <= r1 + rr9Var.e) {
                return rr9Var;
            }
        }
        return null;
    }

    public final int k0() {
        rr9[] rr9VarArr = this.Z;
        int length = rr9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * am.M(7.0f);
        for (rr9 rr9Var : rr9VarArr) {
            M += rr9Var.h();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.b0 = i;
        rr9[] rr9VarArr = this.Z;
        int length = rr9VarArr.length;
        if (length != 0) {
            int M = am.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (rr9 rr9Var : rr9VarArr) {
                int h = rr9Var.h();
                rr9Var.e = h;
                i6 += h;
            }
            int i7 = this.a0;
            if (i6 > max) {
                int i8 = 0;
                for (rr9 rr9Var2 : rr9VarArr) {
                    i8 += rr9Var2.e - rr9Var2.e();
                }
                if (i8 <= 0) {
                    for (rr9 rr9Var3 : rr9VarArr) {
                        rr9Var3.e = rr9Var3.e();
                    }
                } else {
                    int min = Math.min(i6 - max, i8);
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < rr9VarArr.length) {
                        rr9 rr9Var4 = rr9VarArr[i9];
                        int e = rr9Var4.e - rr9Var4.e();
                        if (i9 == rr9VarArr.length - 1) {
                            i4 = min - i10;
                            i3 = i9;
                        } else {
                            i3 = i9;
                            i4 = (int) ((min * e) / i8);
                        }
                        int min2 = Math.min(i4, e);
                        rr9Var4.e -= min2;
                        i10 += min2;
                        i9 = i3 + 1;
                    }
                }
            } else if (i7 == 4) {
                boolean[] zArr = new boolean[rr9VarArr.length];
                int length2 = rr9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i11 = max / length2;
                    z = false;
                    for (int i12 = 0; i12 < rr9VarArr.length; i12++) {
                        if (!zArr[i12] && (i2 = rr9VarArr[i12].e) > i11) {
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
                    for (int i15 = 0; i15 < rr9VarArr.length; i15++) {
                        if (!zArr[i15]) {
                            int i16 = i14 - 1;
                            rr9VarArr[i15].e = (i14 > 0 ? 1 : 0) + i13;
                            i14 = i16;
                        }
                    }
                }
            }
            for (rr9 rr9Var5 : rr9VarArr) {
                i5 += rr9Var5.e;
            }
            int F = zr8.F(i7);
            int i17 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (rr9 rr9Var6 : rr9VarArr) {
                rr9Var6.d = i17;
                i17 += rr9Var6.e + M;
            }
        }
    }

    public final void m0(rr9 rr9Var) {
        rr9 rr9Var2 = this.c0;
        if (rr9Var2 != rr9Var) {
            if (rr9Var2 != null) {
                rr9Var2.m(false);
            }
            this.c0 = rr9Var;
            if (rr9Var != null) {
                rr9Var.m(true);
            }
        }
    }

    public final void n0() {
        us9 us9Var = this.a;
        int i = us9Var.C;
        int i2 = us9Var.S;
        int i3 = ((i + i2) + us9Var.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override // qr9
    public final void r(Canvas canvas) {
        n0();
        for (rr9 rr9Var : this.Z) {
            canvas.save();
            canvas.translate(rr9Var.d, Math.round((J() - rr9Var.c()) / 2.0f));
            rr9Var.a(canvas);
            canvas.restore();
        }
    }
}
