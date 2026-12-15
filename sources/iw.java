// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class iw implements lsc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // lsc
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mw mwVar = (mw) obj;
                mwVar.x = i;
                mwVar.d.invalidate();
                break;
            case 1:
                ((iy5) obj).I = i;
                break;
            case 2:
                k38 k38Var = (k38) obj;
                LinearLayout linearLayout = k38Var.d;
                lsc lscVar = k38Var.c;
                if (lscVar != null) {
                    lscVar.a(i);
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
                ((w0c) obj).c0.invalidate();
                break;
        }
    }

    @Override // lsc
    public final void b(float f, int i, int i2) {
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mw mwVar = (mw) obj;
                float measuredWidth = mwVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    mwVar.w = o40.c(mwVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    mwVar.d.invalidate();
                    break;
                }
                break;
            case 1:
                iy5 iy5Var = (iy5) obj;
                hy0 hy0Var = iy5Var.e;
                hy0Var.b = f;
                hy0Var.c = i;
                hy0Var.invalidate();
                float measuredWidth2 = iy5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (iy5Var.I * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 2:
                k38 k38Var = (k38) obj;
                k38Var.h = i;
                k38Var.n = f;
                if (k38Var.d.getChildAt(i) != null) {
                    k38Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    k38Var.invalidate();
                    lsc lscVar = k38Var.c;
                    if (lscVar != null) {
                        lscVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 3:
                b29 b29Var = (b29) obj;
                if (!b29Var.a && Math.abs(i - b29Var.x) == 1) {
                    int i3 = b29Var.x;
                    if (i > i3) {
                        b29Var.i(0, 1, 1);
                    } else if (i < i3) {
                        b29Var.i(1, 0, 0);
                        b29Var.i(2, 0, -1);
                    }
                }
                int i4 = b29Var.x;
                int i5 = b29Var.y;
                b29Var.x = i;
                b29Var.y = i2;
                if (i4 != i || i5 != i2) {
                    b29Var.I = true;
                    b29Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 4:
                eda edaVar = (eda) obj;
                if (edaVar.x) {
                    yca ycaVar = edaVar.h;
                    ycaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = ycaVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            ycaVar.N = null;
                        }
                        float f3 = (ycaVar.s / 2.0f) + ((-ycaVar.getMeasuredWidth()) / 2.0f) + ((r4 + ycaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (ycaVar.s / 2.0f) + ((-ycaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + ycaVar.n));
                        } else {
                            f2 = (ycaVar.s / 2.0f) + ((-ycaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + ycaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            ycaVar.e = f3;
                        } else {
                            ycaVar.e = bm.U1(f3, f2, f);
                        }
                        ycaVar.M = false;
                        ycaVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // lsc
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                iy5 iy5Var = (iy5) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (iy5Var.L) {
                            iy5Var.L = false;
                        }
                        if (iy5Var.x != iy5Var.d.getCurrentItem()) {
                            iy5Var.x = iy5Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    iy5Var.L = true;
                    iy5Var.d.getCurrentItem();
                    iy5Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 2:
                k38 k38Var = (k38) obj;
                if (i == 0) {
                    k38Var.d(k38Var.e.getCurrentItem(), 0);
                }
                lsc lscVar = k38Var.c;
                if (lscVar != null) {
                    lscVar.c(i);
                    break;
                }
                break;
            case 4:
                eda edaVar = (eda) obj;
                if (i == 1) {
                    edaVar.x = true;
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
