// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ix implements yme {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ix(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yme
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
                ((m46) obj).L = i;
                break;
            case 2:
                la8 la8Var = (la8) obj;
                LinearLayout linearLayout = la8Var.d;
                yme ymeVar = la8Var.c;
                if (ymeVar != null) {
                    ymeVar.a(i);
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
                ((atd) obj).f0.invalidate();
                break;
        }
    }

    @Override // yme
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
                m46 m46Var = (m46) obj;
                pz0 pz0Var = m46Var.e;
                pz0Var.b = f;
                pz0Var.c = i;
                pz0Var.invalidate();
                float measuredWidth2 = m46Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (m46Var.L * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 2:
                la8 la8Var = (la8) obj;
                la8Var.h = i;
                la8Var.n = f;
                if (la8Var.d.getChildAt(i) != null) {
                    la8Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    la8Var.invalidate();
                    yme ymeVar = la8Var.c;
                    if (ymeVar != null) {
                        ymeVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 3:
                e99 e99Var = (e99) obj;
                if (!e99Var.a && Math.abs(i - e99Var.x) == 1) {
                    int i3 = e99Var.x;
                    if (i > i3) {
                        e99Var.i(0, 1, 1);
                    } else if (i < i3) {
                        e99Var.i(1, 0, 0);
                        e99Var.i(2, 0, -1);
                    }
                }
                int i4 = e99Var.x;
                int i5 = e99Var.y;
                e99Var.x = i;
                e99Var.y = i2;
                if (i4 != i || i5 != i2) {
                    e99Var.L = true;
                    e99Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 4:
                lla llaVar = (lla) obj;
                if (llaVar.x) {
                    fla flaVar = llaVar.h;
                    flaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = flaVar.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            flaVar.Q = null;
                        }
                        float f3 = (flaVar.s / 2.0f) + ((-flaVar.getMeasuredWidth()) / 2.0f) + ((r4 + flaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (flaVar.s / 2.0f) + ((-flaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + flaVar.n));
                        } else {
                            f2 = (flaVar.s / 2.0f) + ((-flaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + flaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            flaVar.e = f3;
                        } else {
                            flaVar.e = an.V1(f3, f2, f);
                        }
                        flaVar.P = false;
                        flaVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // yme
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                m46 m46Var = (m46) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (m46Var.O) {
                            m46Var.O = false;
                        }
                        if (m46Var.x != m46Var.d.getCurrentItem()) {
                            m46Var.x = m46Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    m46Var.O = true;
                    m46Var.d.getCurrentItem();
                    m46Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 2:
                la8 la8Var = (la8) obj;
                if (i == 0) {
                    la8Var.d(la8Var.e.getCurrentItem(), 0);
                }
                yme ymeVar = la8Var.c;
                if (ymeVar != null) {
                    ymeVar.c(i);
                    break;
                }
                break;
            case 4:
                lla llaVar = (lla) obj;
                if (i == 1) {
                    llaVar.x = true;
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
