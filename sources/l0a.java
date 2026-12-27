// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class l0a extends j0a {
    public final k0a[] c0;
    public final int d0;
    public int e0;
    public k0a f0;
    public k0a g0;
    public final kn2 h0;

    public l0a(n1a n1aVar, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(n1aVar, rect, i);
        this.e0 = -1;
        this.h0 = new kn2(new zk8(this, (byte) 15));
        this.c0 = new k0a[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        int i2 = 0;
        while (true) {
            byte b = 3;
            if (i2 >= size) {
                break;
            }
            k0a[] k0aVarArr = this.c0;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            k0aVarArr[i2] = new k0a(n1aVar, i, n1aVar.l(pageButton.text, n1a.Q(16, 13)), pageButton, pageButton.type, pageButton.style, wpc.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new bx9(this, b));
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

    @Override // j0a
    public final int J() {
        k0a[] k0aVarArr = this.c0;
        int M = k0aVarArr.length == 0 ? an.M(this.a.M + 18) : k0aVarArr[0].c();
        Rect rect = this.b;
        return an.M(4.333f) + rect.top + M + rect.bottom;
    }

    @Override // j0a
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override // j0a
    public final boolean Q() {
        return this.g0 != null;
    }

    @Override // j0a
    public final void U() {
        for (k0a k0aVar : this.c0) {
            k0aVar.a.k(this.b0);
        }
    }

    @Override // j0a
    public final void W() {
        for (k0a k0aVar : this.c0) {
            k0aVar.a.h(this.b0);
        }
    }

    @Override // j0a
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.b0;
        if (view == null) {
            return false;
        }
        return this.h0.a(view, motionEvent);
    }

    public final k0a j0(float f, float f2) {
        n0();
        k0a[] k0aVarArr = this.c0;
        int M = k0aVarArr.length == 0 ? an.M(this.a.M + 18) : k0aVarArr[0].c();
        float J = (J() - M) / 2.0f;
        if (f2 < J || f2 > J + M) {
            return null;
        }
        for (k0a k0aVar : k0aVarArr) {
            if (f >= k0aVar.d && f <= r1 + k0aVar.e) {
                return k0aVar;
            }
        }
        return null;
    }

    public final int k0() {
        k0a[] k0aVarArr = this.c0;
        int length = k0aVarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * an.M(7.0f);
        for (k0a k0aVar : k0aVarArr) {
            M += k0aVar.h();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        this.e0 = i;
        k0a[] k0aVarArr = this.c0;
        int length = k0aVarArr.length;
        if (length != 0) {
            int M = an.M(7.0f);
            int i5 = (length - 1) * M;
            int max = Math.max(0, i - i5);
            int i6 = 0;
            for (k0a k0aVar : k0aVarArr) {
                int h = k0aVar.h();
                k0aVar.e = h;
                i6 += h;
            }
            int i7 = this.d0;
            if (i6 > max) {
                int i8 = 0;
                for (k0a k0aVar2 : k0aVarArr) {
                    i8 += k0aVar2.e - k0aVar2.e();
                }
                if (i8 <= 0) {
                    for (k0a k0aVar3 : k0aVarArr) {
                        k0aVar3.e = k0aVar3.e();
                    }
                } else {
                    int min = Math.min(i6 - max, i8);
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < k0aVarArr.length) {
                        k0a k0aVar4 = k0aVarArr[i9];
                        int e = k0aVar4.e - k0aVar4.e();
                        if (i9 == k0aVarArr.length - 1) {
                            i4 = min - i10;
                            i3 = i9;
                        } else {
                            i3 = i9;
                            i4 = (int) ((min * e) / i8);
                        }
                        int min2 = Math.min(i4, e);
                        k0aVar4.e -= min2;
                        i10 += min2;
                        i9 = i3 + 1;
                    }
                }
            } else if (i7 == 4) {
                boolean[] zArr = new boolean[k0aVarArr.length];
                int length2 = k0aVarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i11 = max / length2;
                    z = false;
                    for (int i12 = 0; i12 < k0aVarArr.length; i12++) {
                        if (!zArr[i12] && (i2 = k0aVarArr[i12].e) > i11) {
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
                    for (int i15 = 0; i15 < k0aVarArr.length; i15++) {
                        if (!zArr[i15]) {
                            int i16 = i14 - 1;
                            k0aVarArr[i15].e = (i14 > 0 ? 1 : 0) + i13;
                            i14 = i16;
                        }
                    }
                }
            }
            for (k0a k0aVar5 : k0aVarArr) {
                i5 += k0aVar5.e;
            }
            int F = g09.F(i7);
            int i17 = F != 1 ? F != 2 ? 0 : (i - i5) / 2 : i - i5;
            for (k0a k0aVar6 : k0aVarArr) {
                k0aVar6.d = i17;
                i17 += k0aVar6.e + M;
            }
        }
    }

    public final void m0(k0a k0aVar) {
        k0a k0aVar2 = this.f0;
        if (k0aVar2 != k0aVar) {
            if (k0aVar2 != null) {
                k0aVar2.m(false);
            }
            this.f0 = k0aVar;
            if (k0aVar != null) {
                k0aVar.m(true);
            }
        }
    }

    public final void n0() {
        n1a n1aVar = this.a;
        int i = n1aVar.C;
        int i2 = n1aVar.S;
        int i3 = ((i + i2) + n1aVar.T) - (i2 << 1);
        Rect rect = this.b;
        int max = Math.max(0, (i3 - rect.left) - rect.right);
        if (this.e0 != max) {
            l0(max);
        }
    }

    @Override // j0a
    public final void r(Canvas canvas) {
        n0();
        for (k0a k0aVar : this.c0) {
            canvas.save();
            canvas.translate(k0aVar.d, Math.round((J() - k0aVar.c()) / 2.0f));
            k0aVar.a(canvas);
            canvas.restore();
        }
    }
}
