// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class r1a extends p1a {
    public final q1a[] c0;
    public final int d0;
    public int e0;
    public q1a f0;
    public q1a g0;
    public final tn2 h0;

    public r1a(t2a t2aVar, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(t2aVar, rect, i);
        this.e0 = -1;
        this.h0 = new tn2(new r39((Object) this, (byte) 9));
        this.c0 = new q1a[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        int i2 = 0;
        while (true) {
            byte b = 3;
            if (i2 >= size) {
                break;
            }
            q1a[] q1aVarArr = this.c0;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            q1aVarArr[i2] = new q1a(t2aVar, i, t2aVar.l(pageButton.text, t2a.Q(16, 13)), pageButton, pageButton.type, pageButton.style, p1c.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new hy9(this, b));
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

    @Override // p1a
    public final int J() {
        q1a[] q1aVarArr = this.c0;
        int M = q1aVarArr.length == 0 ? cn.M(this.a.M + 18) : q1aVarArr[0].c();
        Rect rect = this.b;
        return cn.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // p1a
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override // p1a
    public final boolean Q() {
        return this.g0 != null;
    }

    @Override // p1a
    public final void U() {
        for (q1a q1aVar : this.c0) {
            q1aVar.a.k(this.b0);
        }
    }

    @Override // p1a
    public final void W() {
        for (q1a q1aVar : this.c0) {
            q1aVar.a.h(this.b0);
        }
    }

    @Override // p1a
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.b0;
        if (view == null) {
            return false;
        }
        return this.h0.a(view, motionEvent);
    }

    public final q1a j0(float f, float f2) {
        n0();
        q1a[] q1aVarArr = this.c0;
        int M = q1aVarArr.length == 0 ? cn.M(this.a.M + 18) : q1aVarArr[0].c();
        float J = (J() - M) / 2.0f;
        if (f2 < J || f2 > J + M) {
            return null;
        }
        for (q1a q1aVar : q1aVarArr) {
            if (f >= q1aVar.d && f <= r1 + q1aVar.e) {
                return q1aVar;
            }
        }
        return null;
    }

    public final int k0() {
        q1a[] q1aVarArr = this.c0;
        int length = q1aVarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * cn.M(7.0f);
        for (q1a q1aVar : q1aVarArr) {
            M += q1aVar.h();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.e0 = i;
        q1a[] q1aVarArr = this.c0;
        int length = q1aVarArr.length;
        if (length != 0) {
            int M = cn.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (q1a q1aVar : q1aVarArr) {
                int h = q1aVar.h();
                q1aVar.e = h;
                i6 += h;
            }
            int i7 = this.d0;
            if (i6 > max) {
                int i8 = 0;
                for (q1a q1aVar2 : q1aVarArr) {
                    i8 += q1aVar2.e - q1aVar2.e();
                }
                if (i8 <= 0) {
                    for (q1a q1aVar3 : q1aVarArr) {
                        q1aVar3.e = q1aVar3.e();
                    }
                } else {
                    int min = Math.min(i6 - max, i8);
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < q1aVarArr.length) {
                        q1a q1aVar4 = q1aVarArr[i9];
                        int e = q1aVar4.e - q1aVar4.e();
                        if (i9 == q1aVarArr.length - 1) {
                            i4 = min - i10;
                            i3 = i9;
                        } else {
                            i3 = i9;
                            i4 = (int) ((min * e) / i8);
                        }
                        int min2 = Math.min(i4, e);
                        q1aVar4.e -= min2;
                        i10 += min2;
                        i9 = i3 + 1;
                    }
                }
            } else if (i7 == 4) {
                boolean[] zArr = new boolean[q1aVarArr.length];
                int length2 = q1aVarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i11 = max / length2;
                    z = false;
                    for (int i12 = 0; i12 < q1aVarArr.length; i12++) {
                        if (!zArr[i12] && (i2 = q1aVarArr[i12].e) > i11) {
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
                    for (int i15 = 0; i15 < q1aVarArr.length; i15++) {
                        if (!zArr[i15]) {
                            int i16 = i14 - 1;
                            q1aVarArr[i15].e = (i14 > 0 ? 1 : 0) + i13;
                            i14 = i16;
                        }
                    }
                }
            }
            for (q1a q1aVar5 : q1aVarArr) {
                i5 += q1aVar5.e;
            }
            int F = j19.F(i7);
            int i17 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (q1a q1aVar6 : q1aVarArr) {
                q1aVar6.d = i17;
                i17 += q1aVar6.e + M;
            }
        }
    }

    public final void m0(q1a q1aVar) {
        q1a q1aVar2 = this.f0;
        if (q1aVar2 != q1aVar) {
            if (q1aVar2 != null) {
                q1aVar2.m(false);
            }
            this.f0 = q1aVar;
            if (q1aVar != null) {
                q1aVar.m(true);
            }
        }
    }

    public final void n0() {
        t2a t2aVar = this.a;
        int i = t2aVar.C;
        int i2 = t2aVar.S;
        int i3 = ((i + i2) + t2aVar.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.e0 != max) {
            l0(max);
        }
    }

    @Override // p1a
    public final void r(Canvas canvas) {
        n0();
        for (q1a q1aVar : this.c0) {
            canvas.save();
            canvas.translate(q1aVar.d, Math.round((J() - q1aVar.c()) / 2.0f));
            q1aVar.a(canvas);
            canvas.restore();
        }
    }
}
