// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dw implements aqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // aqc
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hw hwVar = (hw) obj;
                hwVar.x = i;
                hwVar.d.invalidate();
                break;
            case 1:
                ((hw5) obj).I = i;
                break;
            case 2:
                k18 k18Var = (k18) obj;
                LinearLayout linearLayout = k18Var.d;
                aqc aqcVar = k18Var.c;
                if (aqcVar != null) {
                    aqcVar.a(i);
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
                ((jyb) obj).c0.invalidate();
                break;
        }
    }

    @Override // aqc
    public final void b(float f, int i, int i2) {
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hw hwVar = (hw) obj;
                float measuredWidth = hwVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    hwVar.w = f10.c(hwVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    hwVar.d.invalidate();
                    break;
                }
                break;
            case 1:
                hw5 hw5Var = (hw5) obj;
                cy0 cy0Var = hw5Var.e;
                cy0Var.b = f;
                cy0Var.c = i;
                cy0Var.invalidate();
                float measuredWidth2 = hw5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (hw5Var.I * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 2:
                k18 k18Var = (k18) obj;
                k18Var.h = i;
                k18Var.n = f;
                if (k18Var.d.getChildAt(i) != null) {
                    k18Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    k18Var.invalidate();
                    aqc aqcVar = k18Var.c;
                    if (aqcVar != null) {
                        aqcVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 3:
                yz8 yz8Var = (yz8) obj;
                if (!yz8Var.a && Math.abs(i - yz8Var.x) == 1) {
                    int i3 = yz8Var.x;
                    if (i > i3) {
                        yz8Var.i(0, 1, 1);
                    } else if (i < i3) {
                        yz8Var.i(1, 0, 0);
                        yz8Var.i(2, 0, -1);
                    }
                }
                int i4 = yz8Var.x;
                int i5 = yz8Var.y;
                yz8Var.x = i;
                yz8Var.y = i2;
                if (i4 != i || i5 != i2) {
                    yz8Var.I = true;
                    yz8Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 4:
                kba kbaVar = (kba) obj;
                if (kbaVar.x) {
                    eba ebaVar = kbaVar.h;
                    ebaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = ebaVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            ebaVar.N = null;
                        }
                        float f3 = (ebaVar.s / 2.0f) + ((-ebaVar.getMeasuredWidth()) / 2.0f) + ((r4 + ebaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (ebaVar.s / 2.0f) + ((-ebaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + ebaVar.n));
                        } else {
                            f2 = (ebaVar.s / 2.0f) + ((-ebaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + ebaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            ebaVar.e = f3;
                        } else {
                            ebaVar.e = ul.T1(f3, f2, f);
                        }
                        ebaVar.M = false;
                        ebaVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // aqc
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                hw5 hw5Var = (hw5) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (hw5Var.L) {
                            hw5Var.L = false;
                        }
                        if (hw5Var.x != hw5Var.d.getCurrentItem()) {
                            hw5Var.x = hw5Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    hw5Var.L = true;
                    hw5Var.d.getCurrentItem();
                    hw5Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 2:
                k18 k18Var = (k18) obj;
                if (i == 0) {
                    k18Var.d(k18Var.e.getCurrentItem(), 0);
                }
                aqc aqcVar = k18Var.c;
                if (aqcVar != null) {
                    aqcVar.c(i);
                    break;
                }
                break;
            case 4:
                kba kbaVar = (kba) obj;
                if (i == 1) {
                    kbaVar.x = true;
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
