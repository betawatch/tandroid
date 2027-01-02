// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sw implements brf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // brf
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vw vwVar = (vw) obj;
                vwVar.x = i;
                vwVar.d.invalidate();
                break;
            case 1:
                vb5 vb5Var = (vb5) obj;
                vb5Var.k1.H0.k(i);
                ia5 ia5Var = vb5Var.s4;
                ia5Var.N = ia5Var.P;
                ia5Var.O = ia5Var.Q;
                ia5Var.R = 0.0f;
                ia5Var.S = 1;
                ia5Var.invalidate();
                break;
            case 2:
                break;
            case 3:
                ((qt5) obj).L = i;
                break;
            case 4:
                ly7 ly7Var = (ly7) obj;
                LinearLayout linearLayout = ly7Var.d;
                brf brfVar = ly7Var.c;
                if (brfVar != null) {
                    brfVar.a(i);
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
                ((oxe) obj).f0.invalidate();
                break;
        }
    }

    @Override // brf
    public final void b(float f, int i, int i2) {
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vw vwVar = (vw) obj;
                float measuredWidth = vwVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    vwVar.w = b50.c(vwVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    vwVar.d.invalidate();
                    break;
                }
                break;
            case 2:
                ya5 ya5Var = (ya5) obj;
                ya5Var.p1 = i;
                ya5Var.o1 = f;
                ya5Var.A0();
                break;
            case 3:
                qt5 qt5Var = (qt5) obj;
                zx0 zx0Var = qt5Var.e;
                zx0Var.b = f;
                zx0Var.c = i;
                zx0Var.invalidate();
                float measuredWidth2 = qt5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (qt5Var.L * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 4:
                ly7 ly7Var = (ly7) obj;
                ly7Var.h = i;
                ly7Var.n = f;
                if (ly7Var.d.getChildAt(i) != null) {
                    ly7Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    ly7Var.invalidate();
                    brf brfVar = ly7Var.c;
                    if (brfVar != null) {
                        brfVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 5:
                ou8 ou8Var = (ou8) obj;
                if (!ou8Var.a && Math.abs(i - ou8Var.x) == 1) {
                    int i3 = ou8Var.x;
                    if (i > i3) {
                        ou8Var.i(0, 1, 1);
                    } else if (i < i3) {
                        ou8Var.i(1, 0, 0);
                        ou8Var.i(2, 0, -1);
                    }
                }
                int i4 = ou8Var.x;
                int i5 = ou8Var.y;
                ou8Var.x = i;
                ou8Var.y = i2;
                if (i4 != i || i5 != i2) {
                    ou8Var.L = true;
                    ou8Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 6:
                p3a p3aVar = (p3a) obj;
                if (p3aVar.x) {
                    j3a j3aVar = p3aVar.h;
                    j3aVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = j3aVar.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            j3aVar.Q = null;
                        }
                        float f3 = (j3aVar.s / 2.0f) + ((-j3aVar.getMeasuredWidth()) / 2.0f) + ((r4 + j3aVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (j3aVar.s / 2.0f) + ((-j3aVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + j3aVar.n));
                        } else {
                            f2 = (j3aVar.s / 2.0f) + ((-j3aVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + j3aVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            j3aVar.e = f3;
                        } else {
                            j3aVar.e = pm.V1(f3, f2, f);
                        }
                        j3aVar.P = false;
                        j3aVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // brf
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                qt5 qt5Var = (qt5) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (qt5Var.O) {
                            qt5Var.O = false;
                        }
                        if (qt5Var.x != qt5Var.d.getCurrentItem()) {
                            qt5Var.x = qt5Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    qt5Var.O = true;
                    qt5Var.d.getCurrentItem();
                    qt5Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 4:
                ly7 ly7Var = (ly7) obj;
                if (i == 0) {
                    ly7Var.d(ly7Var.e.getCurrentItem(), 0);
                }
                brf brfVar = ly7Var.c;
                if (brfVar != null) {
                    brfVar.c(i);
                    break;
                }
                break;
            case 6:
                p3a p3aVar = (p3a) obj;
                if (i == 1) {
                    p3aVar.x = true;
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
