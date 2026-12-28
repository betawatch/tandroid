// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uw implements bff {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // bff
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yw ywVar = (yw) obj;
                ywVar.x = i;
                ywVar.d.invalidate();
                break;
            case 1:
                mg5 mg5Var = (mg5) obj;
                mg5Var.k1.H0.k(i);
                xe5 xe5Var = mg5Var.s4;
                xe5Var.N = xe5Var.P;
                xe5Var.O = xe5Var.Q;
                xe5Var.R = 0.0f;
                xe5Var.S = 1;
                xe5Var.invalidate();
                break;
            case 2:
                break;
            case 3:
                ((az5) obj).L = i;
                break;
            case 4:
                s38 s38Var = (s38) obj;
                LinearLayout linearLayout = s38Var.d;
                bff bffVar = s38Var.c;
                if (bffVar != null) {
                    bffVar.a(i);
                }
                int i2 = 0;
                while (i2 < linearLayout.getChildCount()) {
                    linearLayout.getChildAt(i2).setSelected(i2 == i);
                    i2++;
                }
                break;
            case 5:
            case 6:
                break;
            default:
                ((ple) obj).f0.invalidate();
                break;
        }
    }

    @Override // bff
    public final void b(float f, int i, int i2) {
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yw ywVar = (yw) obj;
                float measuredWidth = ywVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    ywVar.w = h50.c(ywVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    ywVar.d.invalidate();
                    break;
                }
                break;
            case 2:
                nf5 nf5Var = (nf5) obj;
                nf5Var.p1 = i;
                nf5Var.o1 = f;
                nf5Var.A0();
                break;
            case 3:
                az5 az5Var = (az5) obj;
                py0 py0Var = az5Var.e;
                py0Var.b = f;
                py0Var.c = i;
                py0Var.invalidate();
                float measuredWidth2 = az5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (az5Var.L * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 4:
                s38 s38Var = (s38) obj;
                s38Var.h = i;
                s38Var.n = f;
                if (s38Var.d.getChildAt(i) != null) {
                    s38Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    s38Var.invalidate();
                    bff bffVar = s38Var.c;
                    if (bffVar != null) {
                        bffVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 5:
                j19 j19Var = (j19) obj;
                if (!j19Var.a && Math.abs(i - j19Var.x) == 1) {
                    int i3 = j19Var.x;
                    if (i > i3) {
                        j19Var.i(0, 1, 1);
                    } else if (i < i3) {
                        j19Var.i(1, 0, 0);
                        j19Var.i(2, 0, -1);
                    }
                }
                int i4 = j19Var.x;
                int i5 = j19Var.y;
                j19Var.x = i;
                j19Var.y = i2;
                if (i4 != i || i5 != i2) {
                    j19Var.L = true;
                    j19Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 6:
                jca jcaVar = (jca) obj;
                if (jcaVar.x) {
                    dca dcaVar = jcaVar.h;
                    dcaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = dcaVar.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            dcaVar.Q = null;
                        }
                        float f3 = (dcaVar.s / 2.0f) + ((-dcaVar.getMeasuredWidth()) / 2.0f) + ((r4 + dcaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (dcaVar.s / 2.0f) + ((-dcaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + dcaVar.n));
                        } else {
                            f2 = (dcaVar.s / 2.0f) + ((-dcaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + dcaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            dcaVar.e = f3;
                        } else {
                            dcaVar.e = nm.V1(f3, f2, f);
                        }
                        dcaVar.P = false;
                        dcaVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // bff
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                az5 az5Var = (az5) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (az5Var.O) {
                            az5Var.O = false;
                        }
                        if (az5Var.x != az5Var.d.getCurrentItem()) {
                            az5Var.x = az5Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    az5Var.O = true;
                    az5Var.d.getCurrentItem();
                    az5Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 4:
                s38 s38Var = (s38) obj;
                if (i == 0) {
                    s38Var.d(s38Var.e.getCurrentItem(), 0);
                }
                bff bffVar = s38Var.c;
                if (bffVar != null) {
                    bffVar.c(i);
                    break;
                }
                break;
            case 6:
                jca jcaVar = (jca) obj;
                if (i == 1) {
                    jcaVar.x = true;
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

    private final void g(int i) {
    }

    private final void h(int i) {
    }

    private final void k(int i) {
    }

    private final void l(int i) {
    }

    private final void m(int i) {
    }

    private final void i(float f, int i, int i2) {
    }

    private final void j(float f, int i, int i2) {
    }
}
