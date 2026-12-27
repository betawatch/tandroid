// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ix implements noe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ix(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // noe
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mx mxVar = (mx) obj;
                mxVar.x = i;
                mxVar.d.invalidate();
                break;
            case 1:
                ((o46) obj).L = i;
                break;
            case 2:
                lb8 lb8Var = (lb8) obj;
                LinearLayout linearLayout = lb8Var.d;
                noe noeVar = lb8Var.c;
                if (noeVar != null) {
                    noeVar.a(i);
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
                ((jud) obj).f0.invalidate();
                break;
        }
    }

    @Override // noe
    public final void b(float f, int i, int i2) {
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mx mxVar = (mx) obj;
                float measuredWidth = mxVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    mxVar.w = w50.c(mxVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    mxVar.d.invalidate();
                    break;
                }
                break;
            case 1:
                o46 o46Var = (o46) obj;
                pz0 pz0Var = o46Var.e;
                pz0Var.b = f;
                pz0Var.c = i;
                pz0Var.invalidate();
                float measuredWidth2 = o46Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (o46Var.L * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 2:
                lb8 lb8Var = (lb8) obj;
                lb8Var.h = i;
                lb8Var.n = f;
                if (lb8Var.d.getChildAt(i) != null) {
                    lb8Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    lb8Var.invalidate();
                    noe noeVar = lb8Var.c;
                    if (noeVar != null) {
                        noeVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 3:
                da9 da9Var = (da9) obj;
                if (!da9Var.a && Math.abs(i - da9Var.x) == 1) {
                    int i3 = da9Var.x;
                    if (i > i3) {
                        da9Var.i(0, 1, 1);
                    } else if (i < i3) {
                        da9Var.i(1, 0, 0);
                        da9Var.i(2, 0, -1);
                    }
                }
                int i4 = da9Var.x;
                int i5 = da9Var.y;
                da9Var.x = i;
                da9Var.y = i2;
                if (i4 != i || i5 != i2) {
                    da9Var.L = true;
                    da9Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 4:
                lma lmaVar = (lma) obj;
                if (lmaVar.x) {
                    fma fmaVar = lmaVar.h;
                    fmaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = fmaVar.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            fmaVar.Q = null;
                        }
                        float f3 = (fmaVar.s / 2.0f) + ((-fmaVar.getMeasuredWidth()) / 2.0f) + ((r4 + fmaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (fmaVar.s / 2.0f) + ((-fmaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + fmaVar.n));
                        } else {
                            f2 = (fmaVar.s / 2.0f) + ((-fmaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + fmaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            fmaVar.e = f3;
                        } else {
                            fmaVar.e = an.V1(f3, f2, f);
                        }
                        fmaVar.P = false;
                        fmaVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // noe
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                o46 o46Var = (o46) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (o46Var.O) {
                            o46Var.O = false;
                        }
                        if (o46Var.x != o46Var.d.getCurrentItem()) {
                            o46Var.x = o46Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    o46Var.O = true;
                    o46Var.d.getCurrentItem();
                    o46Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 2:
                lb8 lb8Var = (lb8) obj;
                if (i == 0) {
                    lb8Var.d(lb8Var.e.getCurrentItem(), 0);
                }
                noe noeVar = lb8Var.c;
                if (noeVar != null) {
                    noeVar.c(i);
                    break;
                }
                break;
            case 4:
                lma lmaVar = (lma) obj;
                if (i == 1) {
                    lmaVar.x = true;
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
