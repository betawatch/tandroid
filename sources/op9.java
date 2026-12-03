// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class op9 extends mp9 {
    public final np9[] Z;
    public final int a0;
    public int b0;
    public np9 c0;
    public np9 d0;
    public final sk2 e0;

    public op9(qq9 qq9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(qq9Var, rect, i);
        this.b0 = -1;
        this.e0 = new sk2(new u59(this, (byte) 5));
        this.Z = new np9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            np9[] np9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            np9VarArr[i2] = new np9(qq9Var, i, qq9Var.l(pageButton.text, qq9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, zmb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new ta9(this, (byte) 14));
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

    @Override // mp9
    public final int J() {
        np9[] np9VarArr = this.Z;
        int M = np9VarArr.length == 0 ? ol.M(this.a.M + 18) : np9VarArr[0].c();
        Rect rect = this.b;
        return ol.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // mp9
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override // mp9
    public final boolean R() {
        return this.d0 != null;
    }

    @Override // mp9
    public final void U() {
        for (np9 np9Var : this.Z) {
            np9Var.a.k(this.Y);
        }
    }

    @Override // mp9
    public final void W() {
        for (np9 np9Var : this.Z) {
            np9Var.a.h(this.Y);
        }
    }

    @Override // mp9
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.Y;
        if (view == null) {
            return false;
        }
        return this.e0.a(view, motionEvent);
    }

    public final np9 j0(float f, float f2) {
        n0();
        np9[] np9VarArr = this.Z;
        int M = np9VarArr.length == 0 ? ol.M(this.a.M + 18) : np9VarArr[0].c();
        float J = (J() - M) / 2.0f;
        if (f2 < J || f2 > J + M) {
            return null;
        }
        for (np9 np9Var : np9VarArr) {
            if (f >= np9Var.d && f <= r1 + np9Var.e) {
                return np9Var;
            }
        }
        return null;
    }

    public final int k0() {
        np9[] np9VarArr = this.Z;
        int length = np9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * ol.M(7.0f);
        for (np9 np9Var : np9VarArr) {
            M += np9Var.h();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.b0 = i;
        np9[] np9VarArr = this.Z;
        int length = np9VarArr.length;
        if (length != 0) {
            int M = ol.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (np9 np9Var : np9VarArr) {
                int h = np9Var.h();
                np9Var.e = h;
                i6 += h;
            }
            int i7 = this.a0;
            if (i6 > max) {
                int i8 = 0;
                for (np9 np9Var2 : np9VarArr) {
                    i8 += np9Var2.e - np9Var2.e();
                }
                if (i8 <= 0) {
                    for (np9 np9Var3 : np9VarArr) {
                        np9Var3.e = np9Var3.e();
                    }
                } else {
                    int min = Math.min(i6 - max, i8);
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < np9VarArr.length) {
                        np9 np9Var4 = np9VarArr[i9];
                        int e = np9Var4.e - np9Var4.e();
                        if (i9 == np9VarArr.length - 1) {
                            i4 = min - i10;
                            i3 = i9;
                        } else {
                            i3 = i9;
                            i4 = (int) ((min * e) / i8);
                        }
                        int min2 = Math.min(i4, e);
                        np9Var4.e -= min2;
                        i10 += min2;
                        i9 = i3 + 1;
                    }
                }
            } else if (i7 == 4) {
                boolean[] zArr = new boolean[np9VarArr.length];
                int length2 = np9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i11 = max / length2;
                    z = false;
                    for (int i12 = 0; i12 < np9VarArr.length; i12++) {
                        if (!zArr[i12] && (i2 = np9VarArr[i12].e) > i11) {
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
                    for (int i15 = 0; i15 < np9VarArr.length; i15++) {
                        if (!zArr[i15]) {
                            int i16 = i14 - 1;
                            np9VarArr[i15].e = (i14 > 0 ? 1 : 0) + i13;
                            i14 = i16;
                        }
                    }
                }
            }
            for (np9 np9Var5 : np9VarArr) {
                i5 += np9Var5.e;
            }
            int F = np8.F(i7);
            int i17 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (np9 np9Var6 : np9VarArr) {
                np9Var6.d = i17;
                i17 += np9Var6.e + M;
            }
        }
    }

    public final void m0(np9 np9Var) {
        np9 np9Var2 = this.c0;
        if (np9Var2 != np9Var) {
            if (np9Var2 != null) {
                np9Var2.m(false);
            }
            this.c0 = np9Var;
            if (np9Var != null) {
                np9Var.m(true);
            }
        }
    }

    public final void n0() {
        qq9 qq9Var = this.a;
        int i = qq9Var.C;
        int i2 = qq9Var.S;
        int i3 = ((i + i2) + qq9Var.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override // mp9
    public final void r(Canvas canvas) {
        n0();
        for (np9 np9Var : this.Z) {
            canvas.save();
            canvas.translate(np9Var.d, Math.round((J() - np9Var.c()) / 2.0f));
            np9Var.a(canvas);
            canvas.restore();
        }
    }
}
