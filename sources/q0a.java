// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class q0a extends o0a {
    public final p0a[] c0;
    public final int d0;
    public int e0;
    public p0a f0;
    public p0a g0;
    public final rn2 h0;

    public q0a(s1a s1aVar, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(s1aVar, rect, i);
        this.e0 = -1;
        this.h0 = new rn2(new r29((Object) this, (byte) 9));
        this.c0 = new p0a[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            p0a[] p0aVarArr = this.c0;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            p0aVarArr[i2] = new p0a(s1aVar, i, s1aVar.l(pageButton.text, s1a.Q(16, 13)), pageButton, pageButton.type, pageButton.style, i0c.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new ov9(this, (byte) 5));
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

    @Override // o0a
    public final int J() {
        p0a[] p0aVarArr = this.c0;
        int M = p0aVarArr.length == 0 ? cn.M(this.a.M + 18) : p0aVarArr[0].c();
        Rect rect = this.b;
        return cn.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // o0a
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override // o0a
    public final boolean Q() {
        return this.g0 != null;
    }

    @Override // o0a
    public final void U() {
        for (p0a p0aVar : this.c0) {
            p0aVar.a.k(this.b0);
        }
    }

    @Override // o0a
    public final void W() {
        for (p0a p0aVar : this.c0) {
            p0aVar.a.h(this.b0);
        }
    }

    @Override // o0a
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.b0;
        if (view == null) {
            return false;
        }
        return this.h0.a(view, motionEvent);
    }

    public final p0a j0(float f, float f2) {
        n0();
        p0a[] p0aVarArr = this.c0;
        int M = p0aVarArr.length == 0 ? cn.M(this.a.M + 18) : p0aVarArr[0].c();
        float J = (J() - M) / 2.0f;
        if (f2 < J || f2 > J + M) {
            return null;
        }
        for (p0a p0aVar : p0aVarArr) {
            if (f >= p0aVar.d && f <= r1 + p0aVar.e) {
                return p0aVar;
            }
        }
        return null;
    }

    public final int k0() {
        p0a[] p0aVarArr = this.c0;
        int length = p0aVarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * cn.M(7.0f);
        for (p0a p0aVar : p0aVarArr) {
            M += p0aVar.h();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.e0 = i;
        p0a[] p0aVarArr = this.c0;
        int length = p0aVarArr.length;
        if (length != 0) {
            int M = cn.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (p0a p0aVar : p0aVarArr) {
                int h = p0aVar.h();
                p0aVar.e = h;
                i6 += h;
            }
            int i7 = this.d0;
            if (i6 > max) {
                int i8 = 0;
                for (p0a p0aVar2 : p0aVarArr) {
                    i8 += p0aVar2.e - p0aVar2.e();
                }
                if (i8 <= 0) {
                    for (p0a p0aVar3 : p0aVarArr) {
                        p0aVar3.e = p0aVar3.e();
                    }
                } else {
                    int min = Math.min(i6 - max, i8);
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < p0aVarArr.length) {
                        p0a p0aVar4 = p0aVarArr[i9];
                        int e = p0aVar4.e - p0aVar4.e();
                        if (i9 == p0aVarArr.length - 1) {
                            i4 = min - i10;
                            i3 = i9;
                        } else {
                            i3 = i9;
                            i4 = (int) ((min * e) / i8);
                        }
                        int min2 = Math.min(i4, e);
                        p0aVar4.e -= min2;
                        i10 += min2;
                        i9 = i3 + 1;
                    }
                }
            } else if (i7 == 4) {
                boolean[] zArr = new boolean[p0aVarArr.length];
                int length2 = p0aVarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i11 = max / length2;
                    z = false;
                    for (int i12 = 0; i12 < p0aVarArr.length; i12++) {
                        if (!zArr[i12] && (i2 = p0aVarArr[i12].e) > i11) {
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
                    for (int i15 = 0; i15 < p0aVarArr.length; i15++) {
                        if (!zArr[i15]) {
                            int i16 = i14 - 1;
                            p0aVarArr[i15].e = (i14 > 0 ? 1 : 0) + i13;
                            i14 = i16;
                        }
                    }
                }
            }
            for (p0a p0aVar5 : p0aVarArr) {
                i5 += p0aVar5.e;
            }
            int F = k09.F(i7);
            int i17 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (p0a p0aVar6 : p0aVarArr) {
                p0aVar6.d = i17;
                i17 += p0aVar6.e + M;
            }
        }
    }

    public final void m0(p0a p0aVar) {
        p0a p0aVar2 = this.f0;
        if (p0aVar2 != p0aVar) {
            if (p0aVar2 != null) {
                p0aVar2.m(false);
            }
            this.f0 = p0aVar;
            if (p0aVar != null) {
                p0aVar.m(true);
            }
        }
    }

    public final void n0() {
        s1a s1aVar = this.a;
        int i = s1aVar.C;
        int i2 = s1aVar.S;
        int i3 = ((i + i2) + s1aVar.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.e0 != max) {
            l0(max);
        }
    }

    @Override // o0a
    public final void r(Canvas canvas) {
        n0();
        for (p0a p0aVar : this.c0) {
            canvas.save();
            canvas.translate(p0aVar.d, Math.round((J() - p0aVar.c()) / 2.0f));
            p0aVar.a(canvas);
            canvas.restore();
        }
    }
}
