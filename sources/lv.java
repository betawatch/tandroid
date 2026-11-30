// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lv implements ukc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ukc
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pv pvVar = (pv) obj;
                pvVar.x = i;
                pvVar.d.invalidate();
                break;
            case 1:
                ((ys5) obj).I = i;
                break;
            case 2:
                uw7 uw7Var = (uw7) obj;
                LinearLayout linearLayout = uw7Var.d;
                ukc ukcVar = uw7Var.c;
                if (ukcVar != null) {
                    ukcVar.a(i);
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
                ((ftb) obj).c0.invalidate();
                break;
        }
    }

    @Override // ukc
    public final void b(float f, int i, int i2) {
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pv pvVar = (pv) obj;
                float measuredWidth = pvVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    pvVar.w = b00.c(pvVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    pvVar.d.invalidate();
                    break;
                }
                break;
            case 1:
                ys5 ys5Var = (ys5) obj;
                zw0 zw0Var = ys5Var.e;
                zw0Var.b = f;
                zw0Var.c = i;
                zw0Var.invalidate();
                float measuredWidth2 = ys5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (ys5Var.I * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 2:
                uw7 uw7Var = (uw7) obj;
                uw7Var.h = i;
                uw7Var.n = f;
                if (uw7Var.d.getChildAt(i) != null) {
                    uw7Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    uw7Var.invalidate();
                    ukc ukcVar = uw7Var.c;
                    if (ukcVar != null) {
                        ukcVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 3:
                cv8 cv8Var = (cv8) obj;
                if (!cv8Var.a && Math.abs(i - cv8Var.x) == 1) {
                    int i3 = cv8Var.x;
                    if (i > i3) {
                        cv8Var.i(0, 1, 1);
                    } else if (i < i3) {
                        cv8Var.i(1, 0, 0);
                        cv8Var.i(2, 0, -1);
                    }
                }
                int i4 = cv8Var.x;
                int i5 = cv8Var.y;
                cv8Var.x = i;
                cv8Var.y = i2;
                if (i4 != i || i5 != i2) {
                    cv8Var.I = true;
                    cv8Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 4:
                r6a r6aVar = (r6a) obj;
                if (r6aVar.x) {
                    l6a l6aVar = r6aVar.h;
                    l6aVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = l6aVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            l6aVar.N = null;
                        }
                        float f3 = (l6aVar.s / 2.0f) + ((-l6aVar.getMeasuredWidth()) / 2.0f) + ((r4 + l6aVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (l6aVar.s / 2.0f) + ((-l6aVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + l6aVar.n));
                        } else {
                            f2 = (l6aVar.s / 2.0f) + ((-l6aVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + l6aVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            l6aVar.e = f3;
                        } else {
                            l6aVar.e = gl.S1(f3, f2, f);
                        }
                        l6aVar.M = false;
                        l6aVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // ukc
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ys5 ys5Var = (ys5) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (ys5Var.L) {
                            ys5Var.L = false;
                        }
                        if (ys5Var.x != ys5Var.d.getCurrentItem()) {
                            ys5Var.x = ys5Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    ys5Var.L = true;
                    ys5Var.d.getCurrentItem();
                    ys5Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 2:
                uw7 uw7Var = (uw7) obj;
                if (i == 0) {
                    uw7Var.d(uw7Var.e.getCurrentItem(), 0);
                }
                ukc ukcVar = uw7Var.c;
                if (ukcVar != null) {
                    ukcVar.c(i);
                    break;
                }
                break;
            case 4:
                r6a r6aVar = (r6a) obj;
                if (i == 1) {
                    r6aVar.x = true;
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
