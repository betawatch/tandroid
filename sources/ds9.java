// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ds9 extends bs9 {
    public final cs9[] c0;
    public final int d0;
    public int e0;
    public cs9 f0;
    public cs9 g0;
    public final vk2 h0;

    public ds9(ft9 ft9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(ft9Var, rect, i);
        this.e0 = -1;
        this.h0 = new vk2(new ph8(this, (byte) 11));
        this.c0 = new cs9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            cs9[] cs9VarArr = this.c0;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            cs9VarArr[i2] = new cs9(ft9Var, i, ft9Var.l(pageButton.text, ft9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, njd.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new vm9(this, (byte) 6));
        }
        if (pageblockbuttonrow.align_left) {
            this.d0 = 1;
        } else if (pageblockbuttonrow.align_center) {
            this.d0 = 3;
        } else if (pageblockbuttonrow.align_right) {
            this.d0 = 2;
        } else {
            this.d0 = 4;
        }
        l0(k0());
    }

    @Override // bs9
    public final int J() {
        cs9[] cs9VarArr = this.c0;
        int M = cs9VarArr.length == 0 ? nm.M(this.a.M + 18) : cs9VarArr[0].c();
        Rect rect = this.b;
        return nm.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // bs9
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override // bs9
    public final boolean Q() {
        return this.g0 != null;
    }

    @Override // bs9
    public final void U() {
        for (cs9 cs9Var : this.c0) {
            cs9Var.a.k(this.b0);
        }
    }

    @Override // bs9
    public final void W() {
        for (cs9 cs9Var : this.c0) {
            cs9Var.a.h(this.b0);
        }
    }

    @Override // bs9
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.b0;
        if (view == null) {
            return false;
        }
        return this.h0.a(view, motionEvent);
    }

    public final cs9 j0(float f, float f2) {
        n0();
        cs9[] cs9VarArr = this.c0;
        int M = cs9VarArr.length == 0 ? nm.M(this.a.M + 18) : cs9VarArr[0].c();
        float J = (J() - M) / 2.0f;
        if (f2 < J || f2 > J + M) {
            return null;
        }
        for (cs9 cs9Var : cs9VarArr) {
            if (f >= cs9Var.d && f <= r1 + cs9Var.e) {
                return cs9Var;
            }
        }
        return null;
    }

    public final int k0() {
        cs9[] cs9VarArr = this.c0;
        int length = cs9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * nm.M(7.0f);
        for (cs9 cs9Var : cs9VarArr) {
            M += cs9Var.h();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.e0 = i;
        cs9[] cs9VarArr = this.c0;
        int length = cs9VarArr.length;
        if (length != 0) {
            int M = nm.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (cs9 cs9Var : cs9VarArr) {
                int h = cs9Var.h();
                cs9Var.e = h;
                i6 += h;
            }
            int i7 = this.d0;
            if (i6 > max) {
                int i8 = 0;
                for (cs9 cs9Var2 : cs9VarArr) {
                    i8 += cs9Var2.e - cs9Var2.e();
                }
                if (i8 <= 0) {
                    for (cs9 cs9Var3 : cs9VarArr) {
                        cs9Var3.e = cs9Var3.e();
                    }
                } else {
                    int min = Math.min(i6 - max, i8);
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < cs9VarArr.length) {
                        cs9 cs9Var4 = cs9VarArr[i9];
                        int e = cs9Var4.e - cs9Var4.e();
                        if (i9 == cs9VarArr.length - 1) {
                            i4 = min - i10;
                            i3 = i9;
                        } else {
                            i3 = i9;
                            i4 = (int) ((min * e) / i8);
                        }
                        int min2 = Math.min(i4, e);
                        cs9Var4.e -= min2;
                        i10 += min2;
                        i9 = i3 + 1;
                    }
                }
            } else if (i7 == 4) {
                boolean[] zArr = new boolean[cs9VarArr.length];
                int length2 = cs9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i11 = max / length2;
                    z = false;
                    for (int i12 = 0; i12 < cs9VarArr.length; i12++) {
                        if (!zArr[i12] && (i2 = cs9VarArr[i12].e) > i11) {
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
                    for (int i15 = 0; i15 < cs9VarArr.length; i15++) {
                        if (!zArr[i15]) {
                            int i16 = i14 - 1;
                            cs9VarArr[i15].e = (i14 > 0 ? 1 : 0) + i13;
                            i14 = i16;
                        }
                    }
                }
            }
            for (cs9 cs9Var5 : cs9VarArr) {
                i5 += cs9Var5.e;
            }
            int F = vs8.F(i7);
            int i17 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (cs9 cs9Var6 : cs9VarArr) {
                cs9Var6.d = i17;
                i17 += cs9Var6.e + M;
            }
        }
    }

    public final void m0(cs9 cs9Var) {
        cs9 cs9Var2 = this.f0;
        if (cs9Var2 != cs9Var) {
            if (cs9Var2 != null) {
                cs9Var2.m(false);
            }
            this.f0 = cs9Var;
            if (cs9Var != null) {
                cs9Var.m(true);
            }
        }
    }

    public final void n0() {
        ft9 ft9Var = this.a;
        int i = ft9Var.C;
        int i2 = ft9Var.S;
        int i3 = ((i + i2) + ft9Var.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.e0 != max) {
            l0(max);
        }
    }

    @Override // bs9
    public final void r(Canvas canvas) {
        n0();
        for (cs9 cs9Var : this.c0) {
            canvas.save();
            canvas.translate(cs9Var.d, Math.round((J() - cs9Var.c()) / 2.0f));
            cs9Var.a(canvas);
            canvas.restore();
        }
    }
}
