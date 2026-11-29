// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lw implements flc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // flc
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pw pwVar = (pw) obj;
                pwVar.x = i;
                pwVar.d.invalidate();
                break;
            case 1:
                ((tt5) obj).I = i;
                break;
            case 2:
                ex7 ex7Var = (ex7) obj;
                LinearLayout linearLayout = ex7Var.d;
                flc flcVar = ex7Var.c;
                if (flcVar != null) {
                    flcVar.a(i);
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
                ((stb) obj).c0.invalidate();
                break;
        }
    }

    @Override // flc
    public final void b(float f, int i, int i2) {
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pw pwVar = (pw) obj;
                float measuredWidth = pwVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    pwVar.w = b10.c(pwVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    pwVar.d.invalidate();
                    break;
                }
                break;
            case 1:
                tt5 tt5Var = (tt5) obj;
                yx0 yx0Var = tt5Var.e;
                yx0Var.b = f;
                yx0Var.c = i;
                yx0Var.invalidate();
                float measuredWidth2 = tt5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (tt5Var.I * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 2:
                ex7 ex7Var = (ex7) obj;
                ex7Var.h = i;
                ex7Var.n = f;
                if (ex7Var.d.getChildAt(i) != null) {
                    ex7Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    ex7Var.invalidate();
                    flc flcVar = ex7Var.c;
                    if (flcVar != null) {
                        flcVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 3:
                lv8 lv8Var = (lv8) obj;
                if (!lv8Var.a && Math.abs(i - lv8Var.x) == 1) {
                    int i3 = lv8Var.x;
                    if (i > i3) {
                        lv8Var.i(0, 1, 1);
                    } else if (i < i3) {
                        lv8Var.i(1, 0, 0);
                        lv8Var.i(2, 0, -1);
                    }
                }
                int i4 = lv8Var.x;
                int i5 = lv8Var.y;
                lv8Var.x = i;
                lv8Var.y = i2;
                if (i4 != i || i5 != i2) {
                    lv8Var.I = true;
                    lv8Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 4:
                y6a y6aVar = (y6a) obj;
                if (y6aVar.x) {
                    s6a s6aVar = y6aVar.h;
                    s6aVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = s6aVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            s6aVar.N = null;
                        }
                        float f3 = (s6aVar.s / 2.0f) + ((-s6aVar.getMeasuredWidth()) / 2.0f) + ((r4 + s6aVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (s6aVar.s / 2.0f) + ((-s6aVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + s6aVar.n));
                        } else {
                            f2 = (s6aVar.s / 2.0f) + ((-s6aVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + s6aVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            s6aVar.e = f3;
                        } else {
                            s6aVar.e = hm.R1(f3, f2, f);
                        }
                        s6aVar.M = false;
                        s6aVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // flc
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                tt5 tt5Var = (tt5) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (tt5Var.L) {
                            tt5Var.L = false;
                        }
                        if (tt5Var.x != tt5Var.d.getCurrentItem()) {
                            tt5Var.x = tt5Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    tt5Var.L = true;
                    tt5Var.d.getCurrentItem();
                    tt5Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 2:
                ex7 ex7Var = (ex7) obj;
                if (i == 0) {
                    ex7Var.d(ex7Var.e.getCurrentItem(), 0);
                }
                flc flcVar = ex7Var.c;
                if (flcVar != null) {
                    flcVar.c(i);
                    break;
                }
                break;
            case 4:
                y6a y6aVar = (y6a) obj;
                if (i == 1) {
                    y6aVar.x = true;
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
