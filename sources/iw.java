// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class iw implements dsc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // dsc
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
                ((gy5) obj).I = i;
                break;
            case 2:
                g38 g38Var = (g38) obj;
                LinearLayout linearLayout = g38Var.d;
                dsc dscVar = g38Var.c;
                if (dscVar != null) {
                    dscVar.a(i);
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
                ((p0c) obj).c0.invalidate();
                break;
        }
    }

    @Override // dsc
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
                gy5 gy5Var = (gy5) obj;
                hy0 hy0Var = gy5Var.e;
                hy0Var.b = f;
                hy0Var.c = i;
                hy0Var.invalidate();
                float measuredWidth2 = gy5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (gy5Var.I * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 2:
                g38 g38Var = (g38) obj;
                g38Var.h = i;
                g38Var.n = f;
                if (g38Var.d.getChildAt(i) != null) {
                    g38Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    g38Var.invalidate();
                    dsc dscVar = g38Var.c;
                    if (dscVar != null) {
                        dscVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 3:
                y19 y19Var = (y19) obj;
                if (!y19Var.a && Math.abs(i - y19Var.x) == 1) {
                    int i3 = y19Var.x;
                    if (i > i3) {
                        y19Var.i(0, 1, 1);
                    } else if (i < i3) {
                        y19Var.i(1, 0, 0);
                        y19Var.i(2, 0, -1);
                    }
                }
                int i4 = y19Var.x;
                int i5 = y19Var.y;
                y19Var.x = i;
                y19Var.y = i2;
                if (i4 != i || i5 != i2) {
                    y19Var.I = true;
                    y19Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 4:
                bda bdaVar = (bda) obj;
                if (bdaVar.x) {
                    vca vcaVar = bdaVar.h;
                    vcaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = vcaVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            vcaVar.N = null;
                        }
                        float f3 = (vcaVar.s / 2.0f) + ((-vcaVar.getMeasuredWidth()) / 2.0f) + ((r4 + vcaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (vcaVar.s / 2.0f) + ((-vcaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + vcaVar.n));
                        } else {
                            f2 = (vcaVar.s / 2.0f) + ((-vcaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + vcaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            vcaVar.e = f3;
                        } else {
                            vcaVar.e = bm.U1(f3, f2, f);
                        }
                        vcaVar.M = false;
                        vcaVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // dsc
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                gy5 gy5Var = (gy5) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (gy5Var.L) {
                            gy5Var.L = false;
                        }
                        if (gy5Var.x != gy5Var.d.getCurrentItem()) {
                            gy5Var.x = gy5Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    gy5Var.L = true;
                    gy5Var.d.getCurrentItem();
                    gy5Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 2:
                g38 g38Var = (g38) obj;
                if (i == 0) {
                    g38Var.d(g38Var.e.getCurrentItem(), 0);
                }
                dsc dscVar = g38Var.c;
                if (dscVar != null) {
                    dscVar.c(i);
                    break;
                }
                break;
            case 4:
                bda bdaVar = (bda) obj;
                if (i == 1) {
                    bdaVar.x = true;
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
