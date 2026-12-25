// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kx implements w3d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kx(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // w3d
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ox oxVar = (ox) obj;
                oxVar.x = i;
                oxVar.d.invalidate();
                break;
            case 1:
                ((t46) obj).L = i;
                break;
            case 2:
                qa8 qa8Var = (qa8) obj;
                LinearLayout linearLayout = qa8Var.d;
                w3d w3dVar = qa8Var.c;
                if (w3dVar != null) {
                    w3dVar.a(i);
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
                ((y9c) obj).f0.invalidate();
                break;
        }
    }

    @Override // w3d
    public final void b(float f, int i, int i2) {
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ox oxVar = (ox) obj;
                float measuredWidth = oxVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    oxVar.w = y50.c(oxVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    oxVar.d.invalidate();
                    break;
                }
                break;
            case 1:
                t46 t46Var = (t46) obj;
                tz0 tz0Var = t46Var.e;
                tz0Var.b = f;
                tz0Var.c = i;
                tz0Var.invalidate();
                float measuredWidth2 = t46Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (t46Var.L * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 2:
                qa8 qa8Var = (qa8) obj;
                qa8Var.h = i;
                qa8Var.n = f;
                if (qa8Var.d.getChildAt(i) != null) {
                    qa8Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    qa8Var.invalidate();
                    w3d w3dVar = qa8Var.c;
                    if (w3dVar != null) {
                        w3dVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 3:
                i99 i99Var = (i99) obj;
                if (!i99Var.a && Math.abs(i - i99Var.x) == 1) {
                    int i3 = i99Var.x;
                    if (i > i3) {
                        i99Var.i(0, 1, 1);
                    } else if (i < i3) {
                        i99Var.i(1, 0, 0);
                        i99Var.i(2, 0, -1);
                    }
                }
                int i4 = i99Var.x;
                int i5 = i99Var.y;
                i99Var.x = i;
                i99Var.y = i2;
                if (i4 != i || i5 != i2) {
                    i99Var.L = true;
                    i99Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 4:
                tla tlaVar = (tla) obj;
                if (tlaVar.x) {
                    nla nlaVar = tlaVar.h;
                    nlaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = nlaVar.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            nlaVar.Q = null;
                        }
                        float f3 = (nlaVar.s / 2.0f) + ((-nlaVar.getMeasuredWidth()) / 2.0f) + ((r4 + nlaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (nlaVar.s / 2.0f) + ((-nlaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + nlaVar.n));
                        } else {
                            f2 = (nlaVar.s / 2.0f) + ((-nlaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + nlaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            nlaVar.e = f3;
                        } else {
                            nlaVar.e = cn.V1(f3, f2, f);
                        }
                        nlaVar.P = false;
                        nlaVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // w3d
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                t46 t46Var = (t46) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (t46Var.O) {
                            t46Var.O = false;
                        }
                        if (t46Var.x != t46Var.d.getCurrentItem()) {
                            t46Var.x = t46Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    t46Var.O = true;
                    t46Var.d.getCurrentItem();
                    t46Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 2:
                qa8 qa8Var = (qa8) obj;
                if (i == 0) {
                    qa8Var.d(qa8Var.e.getCurrentItem(), 0);
                }
                w3d w3dVar = qa8Var.c;
                if (w3dVar != null) {
                    w3dVar.c(i);
                    break;
                }
                break;
            case 4:
                tla tlaVar = (tla) obj;
                if (i == 1) {
                    tlaVar.x = true;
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
