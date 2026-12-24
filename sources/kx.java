// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kx implements h5d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kx(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // h5d
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ox oxVar = (ox) obj;
                oxVar.x = i;
                oxVar.d.invalidate();
                break;
            case 1:
                ((w46) obj).L = i;
                break;
            case 2:
                pb8 pb8Var = (pb8) obj;
                LinearLayout linearLayout = pb8Var.d;
                h5d h5dVar = pb8Var.c;
                if (h5dVar != null) {
                    h5dVar.a(i);
                }
                int i2 = 0;
                while (i2 < linearLayout.getChildCount()) {
                    linearLayout.getChildAt(i2).setSelected(i2 == i);
                    i2++;
                }
                break;
            case 3:
            case 4:
                break;
            default:
                ((hbc) obj).f0.invalidate();
                break;
        }
    }

    @Override // h5d
    public final void b(float f, int i, int i2) {
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ox oxVar = (ox) obj;
                float measuredWidth = oxVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    oxVar.w = y50.c(oxVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    oxVar.d.invalidate();
                    break;
                }
                break;
            case 1:
                w46 w46Var = (w46) obj;
                uz0 uz0Var = w46Var.e;
                uz0Var.b = f;
                uz0Var.c = i;
                uz0Var.invalidate();
                float measuredWidth2 = w46Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (w46Var.L * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 2:
                pb8 pb8Var = (pb8) obj;
                pb8Var.h = i;
                pb8Var.n = f;
                if (pb8Var.d.getChildAt(i) != null) {
                    pb8Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    pb8Var.invalidate();
                    h5d h5dVar = pb8Var.c;
                    if (h5dVar != null) {
                        h5dVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 3:
                ha9 ha9Var = (ha9) obj;
                if (!ha9Var.a && Math.abs(i - ha9Var.x) == 1) {
                    int i3 = ha9Var.x;
                    if (i > i3) {
                        ha9Var.i(0, 1, 1);
                    } else if (i < i3) {
                        ha9Var.i(1, 0, 0);
                        ha9Var.i(2, 0, -1);
                    }
                }
                int i4 = ha9Var.x;
                int i5 = ha9Var.y;
                ha9Var.x = i;
                ha9Var.y = i2;
                if (i4 != i || i5 != i2) {
                    ha9Var.L = true;
                    ha9Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 4:
                tma tmaVar = (tma) obj;
                if (tmaVar.x) {
                    nma nmaVar = tmaVar.h;
                    nmaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = nmaVar.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            nmaVar.Q = null;
                        }
                        float f3 = (nmaVar.s / 2.0f) + ((-nmaVar.getMeasuredWidth()) / 2.0f) + ((r4 + nmaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (nmaVar.s / 2.0f) + ((-nmaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + nmaVar.n));
                        } else {
                            f2 = (nmaVar.s / 2.0f) + ((-nmaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + nmaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            nmaVar.e = f3;
                        } else {
                            nmaVar.e = cn.V1(f3, f2, f);
                        }
                        nmaVar.P = false;
                        nmaVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // h5d
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                w46 w46Var = (w46) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (w46Var.O) {
                            w46Var.O = false;
                        }
                        if (w46Var.x != w46Var.d.getCurrentItem()) {
                            w46Var.x = w46Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    w46Var.O = true;
                    w46Var.d.getCurrentItem();
                    w46Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 2:
                pb8 pb8Var = (pb8) obj;
                if (i == 0) {
                    pb8Var.d(pb8Var.e.getCurrentItem(), 0);
                }
                h5d h5dVar = pb8Var.c;
                if (h5dVar != null) {
                    h5dVar.c(i);
                    break;
                }
                break;
            case 4:
                tma tmaVar = (tma) obj;
                if (i == 1) {
                    tmaVar.x = true;
                    break;
                }
                break;
        }
    }

    private final void d(int i) {
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }

    private final void h(int i) {
    }

    private final void i(int i) {
    }

    private final void g(float f, int i, int i2) {
    }
}
