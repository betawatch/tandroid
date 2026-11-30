// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lv implements cmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // cmc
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
                ((bu5) obj).I = i;
                break;
            case 2:
                by7 by7Var = (by7) obj;
                LinearLayout linearLayout = by7Var.d;
                cmc cmcVar = by7Var.c;
                if (cmcVar != null) {
                    cmcVar.a(i);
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
                ((nub) obj).c0.invalidate();
                break;
        }
    }

    @Override // cmc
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
                bu5 bu5Var = (bu5) obj;
                zw0 zw0Var = bu5Var.e;
                zw0Var.b = f;
                zw0Var.c = i;
                zw0Var.invalidate();
                float measuredWidth2 = bu5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (bu5Var.I * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 2:
                by7 by7Var = (by7) obj;
                by7Var.h = i;
                by7Var.n = f;
                if (by7Var.d.getChildAt(i) != null) {
                    by7Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    by7Var.invalidate();
                    cmc cmcVar = by7Var.c;
                    if (cmcVar != null) {
                        cmcVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 3:
                lw8 lw8Var = (lw8) obj;
                if (!lw8Var.a && Math.abs(i - lw8Var.x) == 1) {
                    int i3 = lw8Var.x;
                    if (i > i3) {
                        lw8Var.i(0, 1, 1);
                    } else if (i < i3) {
                        lw8Var.i(1, 0, 0);
                        lw8Var.i(2, 0, -1);
                    }
                }
                int i4 = lw8Var.x;
                int i5 = lw8Var.y;
                lw8Var.x = i;
                lw8Var.y = i2;
                if (i4 != i || i5 != i2) {
                    lw8Var.I = true;
                    lw8Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 4:
                y7a y7aVar = (y7a) obj;
                if (y7aVar.x) {
                    s7a s7aVar = y7aVar.h;
                    s7aVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = s7aVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            s7aVar.N = null;
                        }
                        float f3 = (s7aVar.s / 2.0f) + ((-s7aVar.getMeasuredWidth()) / 2.0f) + ((r4 + s7aVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (s7aVar.s / 2.0f) + ((-s7aVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + s7aVar.n));
                        } else {
                            f2 = (s7aVar.s / 2.0f) + ((-s7aVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + s7aVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            s7aVar.e = f3;
                        } else {
                            s7aVar.e = hl.S1(f3, f2, f);
                        }
                        s7aVar.M = false;
                        s7aVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // cmc
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                bu5 bu5Var = (bu5) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (bu5Var.L) {
                            bu5Var.L = false;
                        }
                        if (bu5Var.x != bu5Var.d.getCurrentItem()) {
                            bu5Var.x = bu5Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    bu5Var.L = true;
                    bu5Var.d.getCurrentItem();
                    bu5Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 2:
                by7 by7Var = (by7) obj;
                if (i == 0) {
                    by7Var.d(by7Var.e.getCurrentItem(), 0);
                }
                cmc cmcVar = by7Var.c;
                if (cmcVar != null) {
                    cmcVar.c(i);
                    break;
                }
                break;
            case 4:
                y7a y7aVar = (y7a) obj;
                if (i == 1) {
                    y7aVar.x = true;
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
