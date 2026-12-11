// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hw implements kqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // kqc
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                lw lwVar = (lw) obj;
                lwVar.x = i;
                lwVar.d.invalidate();
                break;
            case 1:
                ((kx5) obj).I = i;
                break;
            case 2:
                e28 e28Var = (e28) obj;
                LinearLayout linearLayout = e28Var.d;
                kqc kqcVar = e28Var.c;
                if (kqcVar != null) {
                    kqcVar.a(i);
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
                ((zyb) obj).c0.invalidate();
                break;
        }
    }

    @Override // kqc
    public final void b(float f, int i, int i2) {
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                lw lwVar = (lw) obj;
                float measuredWidth = lwVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    lwVar.w = j10.c(lwVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    lwVar.d.invalidate();
                    break;
                }
                break;
            case 1:
                kx5 kx5Var = (kx5) obj;
                hy0 hy0Var = kx5Var.e;
                hy0Var.b = f;
                hy0Var.c = i;
                hy0Var.invalidate();
                float measuredWidth2 = kx5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (kx5Var.I * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 2:
                e28 e28Var = (e28) obj;
                e28Var.h = i;
                e28Var.n = f;
                if (e28Var.d.getChildAt(i) != null) {
                    e28Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    e28Var.invalidate();
                    kqc kqcVar = e28Var.c;
                    if (kqcVar != null) {
                        kqcVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 3:
                w09 w09Var = (w09) obj;
                if (!w09Var.a && Math.abs(i - w09Var.x) == 1) {
                    int i3 = w09Var.x;
                    if (i > i3) {
                        w09Var.i(0, 1, 1);
                    } else if (i < i3) {
                        w09Var.i(1, 0, 0);
                        w09Var.i(2, 0, -1);
                    }
                }
                int i4 = w09Var.x;
                int i5 = w09Var.y;
                w09Var.x = i;
                w09Var.y = i2;
                if (i4 != i || i5 != i2) {
                    w09Var.I = true;
                    w09Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 4:
                xba xbaVar = (xba) obj;
                if (xbaVar.x) {
                    rba rbaVar = xbaVar.h;
                    rbaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = rbaVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            rbaVar.N = null;
                        }
                        float f3 = (rbaVar.s / 2.0f) + ((-rbaVar.getMeasuredWidth()) / 2.0f) + ((r4 + rbaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (rbaVar.s / 2.0f) + ((-rbaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + rbaVar.n));
                        } else {
                            f2 = (rbaVar.s / 2.0f) + ((-rbaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + rbaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            rbaVar.e = f3;
                        } else {
                            rbaVar.e = am.U1(f3, f2, f);
                        }
                        rbaVar.M = false;
                        rbaVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // kqc
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                kx5 kx5Var = (kx5) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (kx5Var.L) {
                            kx5Var.L = false;
                        }
                        if (kx5Var.x != kx5Var.d.getCurrentItem()) {
                            kx5Var.x = kx5Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    kx5Var.L = true;
                    kx5Var.d.getCurrentItem();
                    kx5Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 2:
                e28 e28Var = (e28) obj;
                if (i == 0) {
                    e28Var.d(e28Var.e.getCurrentItem(), 0);
                }
                kqc kqcVar = e28Var.c;
                if (kqcVar != null) {
                    kqcVar.c(i);
                    break;
                }
                break;
            case 4:
                xba xbaVar = (xba) obj;
                if (i == 1) {
                    xbaVar.x = true;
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
