// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class k1a extends i1a {
    public final j1a[] c0;
    public final int d0;
    public int e0;
    public j1a f0;
    public j1a g0;
    public final ln2 h0;

    public k1a(m2a m2aVar, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(m2aVar, rect, i);
        this.e0 = -1;
        this.h0 = new ln2(new zl8(this, (byte) 15));
        this.c0 = new j1a[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        int i2 = 0;
        while (true) {
            byte b = 3;
            if (i2 >= size) {
                break;
            }
            j1a[] j1aVarArr = this.c0;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            j1aVarArr[i2] = new j1a(m2aVar, i, m2aVar.l(pageButton.text, m2a.Q(16, 13)), pageButton, pageButton.type, pageButton.style, erc.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new ay9(this, b));
            i2++;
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

    @Override // i1a
    public final int J() {
        j1a[] j1aVarArr = this.c0;
        int M = j1aVarArr.length == 0 ? an.M(this.a.M + 18) : j1aVarArr[0].c();
        Rect rect = this.b;
        return an.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // i1a
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override // i1a
    public final boolean Q() {
        return this.g0 != null;
    }

    @Override // i1a
    public final void U() {
        for (j1a j1aVar : this.c0) {
            j1aVar.a.k(this.b0);
        }
    }

    @Override // i1a
    public final void W() {
        for (j1a j1aVar : this.c0) {
            j1aVar.a.h(this.b0);
        }
    }

    @Override // i1a
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.b0;
        if (view == null) {
            return false;
        }
        return this.h0.a(view, motionEvent);
    }

    public final j1a j0(float f, float f2) {
        n0();
        j1a[] j1aVarArr = this.c0;
        int M = j1aVarArr.length == 0 ? an.M(this.a.M + 18) : j1aVarArr[0].c();
        float J = (J() - M) / 2.0f;
        if (f2 < J || f2 > J + M) {
            return null;
        }
        for (j1a j1aVar : j1aVarArr) {
            if (f >= j1aVar.d && f <= r1 + j1aVar.e) {
                return j1aVar;
            }
        }
        return null;
    }

    public final int k0() {
        j1a[] j1aVarArr = this.c0;
        int length = j1aVarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * an.M(7.0f);
        for (j1a j1aVar : j1aVarArr) {
            M += j1aVar.h();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.e0 = i;
        j1a[] j1aVarArr = this.c0;
        int length = j1aVarArr.length;
        if (length != 0) {
            int M = an.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (j1a j1aVar : j1aVarArr) {
                int h = j1aVar.h();
                j1aVar.e = h;
                i6 += h;
            }
            int i7 = this.d0;
            if (i6 > max) {
                int i8 = 0;
                for (j1a j1aVar2 : j1aVarArr) {
                    i8 += j1aVar2.e - j1aVar2.e();
                }
                if (i8 <= 0) {
                    for (j1a j1aVar3 : j1aVarArr) {
                        j1aVar3.e = j1aVar3.e();
                    }
                } else {
                    int min = Math.min(i6 - max, i8);
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < j1aVarArr.length) {
                        j1a j1aVar4 = j1aVarArr[i9];
                        int e = j1aVar4.e - j1aVar4.e();
                        if (i9 == j1aVarArr.length - 1) {
                            i4 = min - i10;
                            i3 = i9;
                        } else {
                            i3 = i9;
                            i4 = (int) ((min * e) / i8);
                        }
                        int min2 = Math.min(i4, e);
                        j1aVar4.e -= min2;
                        i10 += min2;
                        i9 = i3 + 1;
                    }
                }
            } else if (i7 == 4) {
                boolean[] zArr = new boolean[j1aVarArr.length];
                int length2 = j1aVarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i11 = max / length2;
                    z = false;
                    for (int i12 = 0; i12 < j1aVarArr.length; i12++) {
                        if (!zArr[i12] && (i2 = j1aVarArr[i12].e) > i11) {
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
                    for (int i15 = 0; i15 < j1aVarArr.length; i15++) {
                        if (!zArr[i15]) {
                            int i16 = i14 - 1;
                            j1aVarArr[i15].e = (i14 > 0 ? 1 : 0) + i13;
                            i14 = i16;
                        }
                    }
                }
            }
            for (j1a j1aVar5 : j1aVarArr) {
                i5 += j1aVar5.e;
            }
            int F = g19.F(i7);
            int i17 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (j1a j1aVar6 : j1aVarArr) {
                j1aVar6.d = i17;
                i17 += j1aVar6.e + M;
            }
        }
    }

    public final void m0(j1a j1aVar) {
        j1a j1aVar2 = this.f0;
        if (j1aVar2 != j1aVar) {
            if (j1aVar2 != null) {
                j1aVar2.m(false);
            }
            this.f0 = j1aVar;
            if (j1aVar != null) {
                j1aVar.m(true);
            }
        }
    }

    public final void n0() {
        m2a m2aVar = this.a;
        int i = m2aVar.C;
        int i2 = m2aVar.S;
        int i3 = ((i + i2) + m2aVar.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.e0 != max) {
            l0(max);
        }
    }

    @Override // i1a
    public final void r(Canvas canvas) {
        n0();
        for (j1a j1aVar : this.c0) {
            canvas.save();
            canvas.translate(j1aVar.d, Math.round((J() - j1aVar.c()) / 2.0f));
            j1aVar.a(canvas);
            canvas.restore();
        }
    }
}
