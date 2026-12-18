// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class a0a extends yz9 {
    public final zz9[] c0;
    public final int d0;
    public int e0;
    public zz9 f0;
    public zz9 g0;
    public final qm2 h0;

    public a0a(d1a d1aVar, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(d1aVar, rect, i);
        this.e0 = -1;
        this.h0 = new qm2(new d99((Object) this, (byte) 7));
        this.c0 = new zz9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            zz9[] zz9VarArr = this.c0;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            zz9VarArr[i2] = new zz9(d1aVar, i, d1aVar.l(pageButton.text, d1a.Q(16, 13)), pageButton, pageButton.type, pageButton.style, nzb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new bb9(this, (byte) 28));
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

    @Override // yz9
    public final int J() {
        zz9[] zz9VarArr = this.c0;
        int M = zz9VarArr.length == 0 ? cm.M(this.a.M + 18) : zz9VarArr[0].c();
        Rect rect = this.b;
        return cm.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // yz9
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override // yz9
    public final boolean Q() {
        return this.g0 != null;
    }

    @Override // yz9
    public final void U() {
        for (zz9 zz9Var : this.c0) {
            zz9Var.a.k(this.b0);
        }
    }

    @Override // yz9
    public final void W() {
        for (zz9 zz9Var : this.c0) {
            zz9Var.a.h(this.b0);
        }
    }

    @Override // yz9
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.b0;
        if (view == null) {
            return false;
        }
        return this.h0.a(view, motionEvent);
    }

    public final zz9 j0(float f, float f2) {
        n0();
        zz9[] zz9VarArr = this.c0;
        int M = zz9VarArr.length == 0 ? cm.M(this.a.M + 18) : zz9VarArr[0].c();
        float J = (J() - M) / 2.0f;
        if (f2 < J || f2 > J + M) {
            return null;
        }
        for (zz9 zz9Var : zz9VarArr) {
            if (f >= zz9Var.d && f <= r1 + zz9Var.e) {
                return zz9Var;
            }
        }
        return null;
    }

    public final int k0() {
        zz9[] zz9VarArr = this.c0;
        int length = zz9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * cm.M(7.0f);
        for (zz9 zz9Var : zz9VarArr) {
            M += zz9Var.h();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.e0 = i;
        zz9[] zz9VarArr = this.c0;
        int length = zz9VarArr.length;
        if (length != 0) {
            int M = cm.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (zz9 zz9Var : zz9VarArr) {
                int h = zz9Var.h();
                zz9Var.e = h;
                i6 += h;
            }
            int i7 = this.d0;
            if (i6 > max) {
                int i8 = 0;
                for (zz9 zz9Var2 : zz9VarArr) {
                    i8 += zz9Var2.e - zz9Var2.e();
                }
                if (i8 <= 0) {
                    for (zz9 zz9Var3 : zz9VarArr) {
                        zz9Var3.e = zz9Var3.e();
                    }
                } else {
                    int min = Math.min(i6 - max, i8);
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < zz9VarArr.length) {
                        zz9 zz9Var4 = zz9VarArr[i9];
                        int e = zz9Var4.e - zz9Var4.e();
                        if (i9 == zz9VarArr.length - 1) {
                            i4 = min - i10;
                            i3 = i9;
                        } else {
                            i3 = i9;
                            i4 = (int) ((min * e) / i8);
                        }
                        int min2 = Math.min(i4, e);
                        zz9Var4.e -= min2;
                        i10 += min2;
                        i9 = i3 + 1;
                    }
                }
            } else if (i7 == 4) {
                boolean[] zArr = new boolean[zz9VarArr.length];
                int length2 = zz9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i11 = max / length2;
                    z = false;
                    for (int i12 = 0; i12 < zz9VarArr.length; i12++) {
                        if (!zArr[i12] && (i2 = zz9VarArr[i12].e) > i11) {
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
                    for (int i15 = 0; i15 < zz9VarArr.length; i15++) {
                        if (!zArr[i15]) {
                            int i16 = i14 - 1;
                            zz9VarArr[i15].e = (i14 > 0 ? 1 : 0) + i13;
                            i14 = i16;
                        }
                    }
                }
            }
            for (zz9 zz9Var5 : zz9VarArr) {
                i5 += zz9Var5.e;
            }
            int F = wz8.F(i7);
            int i17 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (zz9 zz9Var6 : zz9VarArr) {
                zz9Var6.d = i17;
                i17 += zz9Var6.e + M;
            }
        }
    }

    public final void m0(zz9 zz9Var) {
        zz9 zz9Var2 = this.f0;
        if (zz9Var2 != zz9Var) {
            if (zz9Var2 != null) {
                zz9Var2.m(false);
            }
            this.f0 = zz9Var;
            if (zz9Var != null) {
                zz9Var.m(true);
            }
        }
    }

    public final void n0() {
        d1a d1aVar = this.a;
        int i = d1aVar.C;
        int i2 = d1aVar.S;
        int i3 = ((i + i2) + d1aVar.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.e0 != max) {
            l0(max);
        }
    }

    @Override // yz9
    public final void r(Canvas canvas) {
        n0();
        for (zz9 zz9Var : this.c0) {
            canvas.save();
            canvas.translate(zz9Var.d, Math.round((J() - zz9Var.c()) / 2.0f));
            zz9Var.a(canvas);
            canvas.restore();
        }
    }
}
