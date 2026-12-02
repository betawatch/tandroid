// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class kv implements jnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // jnc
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
                ((yu5) obj).I = i;
                break;
            case 2:
                gz7 gz7Var = (gz7) obj;
                LinearLayout linearLayout = gz7Var.d;
                jnc jncVar = gz7Var.c;
                if (jncVar != null) {
                    jncVar.a(i);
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
                ((uvb) obj).c0.invalidate();
                break;
        }
    }

    @Override // jnc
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
                yu5 yu5Var = (yu5) obj;
                kx0 kx0Var = yu5Var.e;
                kx0Var.b = f;
                kx0Var.c = i;
                kx0Var.invalidate();
                float measuredWidth2 = yu5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (yu5Var.I * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 2:
                gz7 gz7Var = (gz7) obj;
                gz7Var.h = i;
                gz7Var.n = f;
                if (gz7Var.d.getChildAt(i) != null) {
                    gz7Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    gz7Var.invalidate();
                    jnc jncVar = gz7Var.c;
                    if (jncVar != null) {
                        jncVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 3:
                px8 px8Var = (px8) obj;
                if (!px8Var.a && Math.abs(i - px8Var.x) == 1) {
                    int i3 = px8Var.x;
                    if (i > i3) {
                        px8Var.i(0, 1, 1);
                    } else if (i < i3) {
                        px8Var.i(1, 0, 0);
                        px8Var.i(2, 0, -1);
                    }
                }
                int i4 = px8Var.x;
                int i5 = px8Var.y;
                px8Var.x = i;
                px8Var.y = i2;
                if (i4 != i || i5 != i2) {
                    px8Var.I = true;
                    px8Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 4:
                c9a c9aVar = (c9a) obj;
                if (c9aVar.x) {
                    w8a w8aVar = c9aVar.h;
                    w8aVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = w8aVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            w8aVar.N = null;
                        }
                        float f3 = (w8aVar.s / 2.0f) + ((-w8aVar.getMeasuredWidth()) / 2.0f) + ((r4 + w8aVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (w8aVar.s / 2.0f) + ((-w8aVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + w8aVar.n));
                        } else {
                            f2 = (w8aVar.s / 2.0f) + ((-w8aVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + w8aVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            w8aVar.e = f3;
                        } else {
                            w8aVar.e = gl.S1(f3, f2, f);
                        }
                        w8aVar.M = false;
                        w8aVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // jnc
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                yu5 yu5Var = (yu5) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (yu5Var.L) {
                            yu5Var.L = false;
                        }
                        if (yu5Var.x != yu5Var.d.getCurrentItem()) {
                            yu5Var.x = yu5Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    yu5Var.L = true;
                    yu5Var.d.getCurrentItem();
                    yu5Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 2:
                gz7 gz7Var = (gz7) obj;
                if (i == 0) {
                    gz7Var.d(gz7Var.e.getCurrentItem(), 0);
                }
                jnc jncVar = gz7Var.c;
                if (jncVar != null) {
                    jncVar.c(i);
                    break;
                }
                break;
            case 4:
                c9a c9aVar = (c9a) obj;
                if (i == 1) {
                    c9aVar.x = true;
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
