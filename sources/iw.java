// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class iw implements uqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // uqc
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
                ((mx5) obj).I = i;
                break;
            case 2:
                q28 q28Var = (q28) obj;
                LinearLayout linearLayout = q28Var.d;
                uqc uqcVar = q28Var.c;
                if (uqcVar != null) {
                    uqcVar.a(i);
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
                ((dzb) obj).c0.invalidate();
                break;
        }
    }

    @Override // uqc
    public final void b(float f, int i, int i2) {
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mw mwVar = (mw) obj;
                float measuredWidth = mwVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    mwVar.w = k10.c(mwVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    mwVar.d.invalidate();
                    break;
                }
                break;
            case 1:
                mx5 mx5Var = (mx5) obj;
                hy0 hy0Var = mx5Var.e;
                hy0Var.b = f;
                hy0Var.c = i;
                hy0Var.invalidate();
                float measuredWidth2 = mx5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (mx5Var.I * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 2:
                q28 q28Var = (q28) obj;
                q28Var.h = i;
                q28Var.n = f;
                if (q28Var.d.getChildAt(i) != null) {
                    q28Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    q28Var.invalidate();
                    uqc uqcVar = q28Var.c;
                    if (uqcVar != null) {
                        uqcVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 3:
                g19 g19Var = (g19) obj;
                if (!g19Var.a && Math.abs(i - g19Var.x) == 1) {
                    int i3 = g19Var.x;
                    if (i > i3) {
                        g19Var.i(0, 1, 1);
                    } else if (i < i3) {
                        g19Var.i(1, 0, 0);
                        g19Var.i(2, 0, -1);
                    }
                }
                int i4 = g19Var.x;
                int i5 = g19Var.y;
                g19Var.x = i;
                g19Var.y = i2;
                if (i4 != i || i5 != i2) {
                    g19Var.I = true;
                    g19Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 4:
                eca ecaVar = (eca) obj;
                if (ecaVar.x) {
                    yba ybaVar = ecaVar.h;
                    ybaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = ybaVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            ybaVar.N = null;
                        }
                        float f3 = (ybaVar.s / 2.0f) + ((-ybaVar.getMeasuredWidth()) / 2.0f) + ((r4 + ybaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (ybaVar.s / 2.0f) + ((-ybaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + ybaVar.n));
                        } else {
                            f2 = (ybaVar.s / 2.0f) + ((-ybaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + ybaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            ybaVar.e = f3;
                        } else {
                            ybaVar.e = bm.U1(f3, f2, f);
                        }
                        ybaVar.M = false;
                        ybaVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // uqc
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                mx5 mx5Var = (mx5) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (mx5Var.L) {
                            mx5Var.L = false;
                        }
                        if (mx5Var.x != mx5Var.d.getCurrentItem()) {
                            mx5Var.x = mx5Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    mx5Var.L = true;
                    mx5Var.d.getCurrentItem();
                    mx5Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 2:
                q28 q28Var = (q28) obj;
                if (i == 0) {
                    q28Var.d(q28Var.e.getCurrentItem(), 0);
                }
                uqc uqcVar = q28Var.c;
                if (uqcVar != null) {
                    uqcVar.c(i);
                    break;
                }
                break;
            case 4:
                eca ecaVar = (eca) obj;
                if (i == 1) {
                    ecaVar.x = true;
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
