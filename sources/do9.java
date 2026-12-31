// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class do9 extends bo9 {
    public final co9[] c0;
    public final int d0;
    public int e0;
    public co9 f0;
    public co9 g0;
    public final kj2 h0;

    public do9(fp9 fp9Var, Rect rect, int i, hkc hkcVar) {
        super(fp9Var, rect, i);
        this.e0 = -1;
        this.h0 = new kj2(new fx6((Object) this, (byte) 22));
        this.c0 = new co9[hkcVar.buttons.size()];
        int size = hkcVar.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            co9[] co9VarArr = this.c0;
            TL_keyboard.PageButton pageButton = hkcVar.buttons.get(i2);
            co9VarArr[i2] = new co9(fp9Var, i, fp9Var.l(pageButton.text, fp9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, jvd.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new jj9(this, (byte) 5));
        }
        if (hkcVar.align_left) {
            this.d0 = 1;
        } else if (hkcVar.align_center) {
            this.d0 = 3;
        } else if (hkcVar.align_right) {
            this.d0 = 2;
        } else {
            this.d0 = 4;
        }
        l0(k0());
    }

    @Override // bo9
    public final int J() {
        co9[] co9VarArr = this.c0;
        int M = co9VarArr.length == 0 ? pm.M(this.a.M + 18) : co9VarArr[0].c();
        Rect rect = this.b;
        return pm.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // bo9
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override // bo9
    public final boolean Q() {
        return this.g0 != null;
    }

    @Override // bo9
    public final void U() {
        for (co9 co9Var : this.c0) {
            co9Var.a.k(this.b0);
        }
    }

    @Override // bo9
    public final void W() {
        for (co9 co9Var : this.c0) {
            co9Var.a.h(this.b0);
        }
    }

    @Override // bo9
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.b0;
        if (view == null) {
            return false;
        }
        return this.h0.a(view, motionEvent);
    }

    public final co9 j0(float f, float f2) {
        n0();
        co9[] co9VarArr = this.c0;
        int M = co9VarArr.length == 0 ? pm.M(this.a.M + 18) : co9VarArr[0].c();
        float J = (J() - M) / 2.0f;
        if (f2 < J || f2 > J + M) {
            return null;
        }
        for (co9 co9Var : co9VarArr) {
            if (f >= co9Var.d && f <= r1 + co9Var.e) {
                return co9Var;
            }
        }
        return null;
    }

    public final int k0() {
        co9[] co9VarArr = this.c0;
        int length = co9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * pm.M(7.0f);
        for (co9 co9Var : co9VarArr) {
            M += co9Var.h();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.e0 = i;
        co9[] co9VarArr = this.c0;
        int length = co9VarArr.length;
        if (length != 0) {
            int M = pm.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (co9 co9Var : co9VarArr) {
                int h = co9Var.h();
                co9Var.e = h;
                i6 += h;
            }
            int i7 = this.d0;
            if (i6 > max) {
                int i8 = 0;
                for (co9 co9Var2 : co9VarArr) {
                    i8 += co9Var2.e - co9Var2.e();
                }
                if (i8 <= 0) {
                    for (co9 co9Var3 : co9VarArr) {
                        co9Var3.e = co9Var3.e();
                    }
                } else {
                    int min = Math.min(i6 - max, i8);
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < co9VarArr.length) {
                        co9 co9Var4 = co9VarArr[i9];
                        int e = co9Var4.e - co9Var4.e();
                        if (i9 == co9VarArr.length - 1) {
                            i4 = min - i10;
                            i3 = i9;
                        } else {
                            i3 = i9;
                            i4 = (int) ((min * e) / i8);
                        }
                        int min2 = Math.min(i4, e);
                        co9Var4.e -= min2;
                        i10 += min2;
                        i9 = i3 + 1;
                    }
                }
            } else if (i7 == 4) {
                boolean[] zArr = new boolean[co9VarArr.length];
                int length2 = co9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i11 = max / length2;
                    z = false;
                    for (int i12 = 0; i12 < co9VarArr.length; i12++) {
                        if (!zArr[i12] && (i2 = co9VarArr[i12].e) > i11) {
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
                    for (int i15 = 0; i15 < co9VarArr.length; i15++) {
                        if (!zArr[i15]) {
                            int i16 = i14 - 1;
                            co9VarArr[i15].e = (i14 > 0 ? 1 : 0) + i13;
                            i14 = i16;
                        }
                    }
                }
            }
            for (co9 co9Var5 : co9VarArr) {
                i5 += co9Var5.e;
            }
            int F = qp8.F(i7);
            int i17 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (co9 co9Var6 : co9VarArr) {
                co9Var6.d = i17;
                i17 += co9Var6.e + M;
            }
        }
    }

    public final void m0(co9 co9Var) {
        co9 co9Var2 = this.f0;
        if (co9Var2 != co9Var) {
            if (co9Var2 != null) {
                co9Var2.m(false);
            }
            this.f0 = co9Var;
            if (co9Var != null) {
                co9Var.m(true);
            }
        }
    }

    public final void n0() {
        fp9 fp9Var = this.a;
        int i = fp9Var.C;
        int i2 = fp9Var.S;
        int i3 = ((i + i2) + fp9Var.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.e0 != max) {
            l0(max);
        }
    }

    @Override // bo9
    public final void r(Canvas canvas) {
        n0();
        for (co9 co9Var : this.c0) {
            canvas.save();
            canvas.translate(co9Var.d, Math.round((J() - co9Var.c()) / 2.0f));
            co9Var.a(canvas);
            canvas.restore();
        }
    }
}
