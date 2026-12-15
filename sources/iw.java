// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class iw implements psc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // psc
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
                ((ly5) obj).I = i;
                break;
            case 2:
                n38 n38Var = (n38) obj;
                LinearLayout linearLayout = n38Var.d;
                psc pscVar = n38Var.c;
                if (pscVar != null) {
                    pscVar.a(i);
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
                ((a1c) obj).c0.invalidate();
                break;
        }
    }

    @Override // psc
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
                ly5 ly5Var = (ly5) obj;
                hy0 hy0Var = ly5Var.e;
                hy0Var.b = f;
                hy0Var.c = i;
                hy0Var.invalidate();
                float measuredWidth2 = ly5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (ly5Var.I * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 2:
                n38 n38Var = (n38) obj;
                n38Var.h = i;
                n38Var.n = f;
                if (n38Var.d.getChildAt(i) != null) {
                    n38Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    n38Var.invalidate();
                    psc pscVar = n38Var.c;
                    if (pscVar != null) {
                        pscVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 3:
                e29 e29Var = (e29) obj;
                if (!e29Var.a && Math.abs(i - e29Var.x) == 1) {
                    int i3 = e29Var.x;
                    if (i > i3) {
                        e29Var.i(0, 1, 1);
                    } else if (i < i3) {
                        e29Var.i(1, 0, 0);
                        e29Var.i(2, 0, -1);
                    }
                }
                int i4 = e29Var.x;
                int i5 = e29Var.y;
                e29Var.x = i;
                e29Var.y = i2;
                if (i4 != i || i5 != i2) {
                    e29Var.I = true;
                    e29Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 4:
                hda hdaVar = (hda) obj;
                if (hdaVar.x) {
                    bda bdaVar = hdaVar.h;
                    bdaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = bdaVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            bdaVar.N = null;
                        }
                        float f3 = (bdaVar.s / 2.0f) + ((-bdaVar.getMeasuredWidth()) / 2.0f) + ((r4 + bdaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (bdaVar.s / 2.0f) + ((-bdaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + bdaVar.n));
                        } else {
                            f2 = (bdaVar.s / 2.0f) + ((-bdaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + bdaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            bdaVar.e = f3;
                        } else {
                            bdaVar.e = bm.U1(f3, f2, f);
                        }
                        bdaVar.M = false;
                        bdaVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // psc
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ly5 ly5Var = (ly5) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (ly5Var.L) {
                            ly5Var.L = false;
                        }
                        if (ly5Var.x != ly5Var.d.getCurrentItem()) {
                            ly5Var.x = ly5Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    ly5Var.L = true;
                    ly5Var.d.getCurrentItem();
                    ly5Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 2:
                n38 n38Var = (n38) obj;
                if (i == 0) {
                    n38Var.d(n38Var.e.getCurrentItem(), 0);
                }
                psc pscVar = n38Var.c;
                if (pscVar != null) {
                    pscVar.c(i);
                    break;
                }
                break;
            case 4:
                hda hdaVar = (hda) obj;
                if (i == 1) {
                    hdaVar.x = true;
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
