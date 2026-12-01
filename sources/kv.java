// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kv implements fnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fnc
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ov ovVar = (ov) obj;
                ovVar.x = i;
                ovVar.d.invalidate();
                break;
            case 1:
                ((zu5) obj).I = i;
                break;
            case 2:
                fz7 fz7Var = (fz7) obj;
                LinearLayout linearLayout = fz7Var.d;
                fnc fncVar = fz7Var.c;
                if (fncVar != null) {
                    fncVar.a(i);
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
                ((svb) obj).c0.invalidate();
                break;
        }
    }

    @Override // fnc
    public final void b(float f, int i, int i2) {
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ov ovVar = (ov) obj;
                float measuredWidth = ovVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    ovVar.w = m00.c(ovVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    ovVar.d.invalidate();
                    break;
                }
                break;
            case 1:
                zu5 zu5Var = (zu5) obj;
                kx0 kx0Var = zu5Var.e;
                kx0Var.b = f;
                kx0Var.c = i;
                kx0Var.invalidate();
                float measuredWidth2 = zu5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (zu5Var.I * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 2:
                fz7 fz7Var = (fz7) obj;
                fz7Var.h = i;
                fz7Var.n = f;
                if (fz7Var.d.getChildAt(i) != null) {
                    fz7Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    fz7Var.invalidate();
                    fnc fncVar = fz7Var.c;
                    if (fncVar != null) {
                        fncVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 3:
                ox8 ox8Var = (ox8) obj;
                if (!ox8Var.a && Math.abs(i - ox8Var.x) == 1) {
                    int i3 = ox8Var.x;
                    if (i > i3) {
                        ox8Var.i(0, 1, 1);
                    } else if (i < i3) {
                        ox8Var.i(1, 0, 0);
                        ox8Var.i(2, 0, -1);
                    }
                }
                int i4 = ox8Var.x;
                int i5 = ox8Var.y;
                ox8Var.x = i;
                ox8Var.y = i2;
                if (i4 != i || i5 != i2) {
                    ox8Var.I = true;
                    ox8Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 4:
                b9a b9aVar = (b9a) obj;
                if (b9aVar.x) {
                    v8a v8aVar = b9aVar.h;
                    v8aVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = v8aVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            v8aVar.N = null;
                        }
                        float f3 = (v8aVar.s / 2.0f) + ((-v8aVar.getMeasuredWidth()) / 2.0f) + ((r4 + v8aVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (v8aVar.s / 2.0f) + ((-v8aVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + v8aVar.n));
                        } else {
                            f2 = (v8aVar.s / 2.0f) + ((-v8aVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + v8aVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            v8aVar.e = f3;
                        } else {
                            v8aVar.e = gl.S1(f3, f2, f);
                        }
                        v8aVar.M = false;
                        v8aVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // fnc
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                zu5 zu5Var = (zu5) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (zu5Var.L) {
                            zu5Var.L = false;
                        }
                        if (zu5Var.x != zu5Var.d.getCurrentItem()) {
                            zu5Var.x = zu5Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    zu5Var.L = true;
                    zu5Var.d.getCurrentItem();
                    zu5Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 2:
                fz7 fz7Var = (fz7) obj;
                if (i == 0) {
                    fz7Var.d(fz7Var.e.getCurrentItem(), 0);
                }
                fnc fncVar = fz7Var.c;
                if (fncVar != null) {
                    fncVar.c(i);
                    break;
                }
                break;
            case 4:
                b9a b9aVar = (b9a) obj;
                if (i == 1) {
                    b9aVar.x = true;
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
