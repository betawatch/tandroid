// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class rg2 extends a86 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rg2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // kc9
    public final void R(qi2 qi2Var, wc9 wc9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(qi2Var, wc9Var, v4Var);
                if (!((sj4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(qi2Var, wc9Var, v4Var);
                if (((aoc) obj).W) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(qi2Var, wc9Var, v4Var);
                break;
        }
    }

    @Override // a86
    public final int V0(wc9 wc9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((vec) obj).i3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((e6c) obj).i3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(wc9Var);
    }

    @Override // a86
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((f57) this.J).b.setTranslationY(gl.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // a86, kc9
    public final int l0(int i, qi2 qi2Var, wc9 wc9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((fi4) obj).K.o()) {
                    i = 0;
                }
                return super.l0(i, qi2Var, wc9Var);
            case 4:
                a99 a99Var = (a99) obj;
                eu euVar = a99Var.b;
                if (i < 0 && a99Var.C0 != 0.0f) {
                    float pullingLeftProgress = a99Var.getPullingLeftProgress();
                    a99Var.C0 += i;
                    if ((pullingLeftProgress > 1.0f) != (a99Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            euVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = a99Var.C0;
                    if (f < 0.0f) {
                        i = (int) f;
                        a99Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    rt rtVar = a99Var.T;
                    if (rtVar != null) {
                        rtVar.invalidate();
                    }
                    euVar.invalidate();
                }
                int l0 = super.l0(i, qi2Var, wc9Var);
                if (i > 0 && l0 == 0 && euVar.getScrollState() == 1 && a99Var.n()) {
                    ValueAnimator valueAnimator = a99Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        a99Var.z0.cancel();
                    }
                    float pullingLeftProgress2 = a99Var.getPullingLeftProgress();
                    a99Var.C0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + a99Var.C0;
                    if ((pullingLeftProgress2 > 1.0f) != (a99Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            euVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    rt rtVar2 = a99Var.T;
                    if (rtVar2 != null) {
                        rtVar2.invalidate();
                    }
                    euVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, qi2Var, wc9Var);
        }
    }

    @Override // a86, kc9
    public final int n0(int i, qi2 qi2Var, wc9 wc9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                eh2 eh2Var = (eh2) obj;
                if (eh2Var.R || eh2Var.O != 0 || eh2Var.F.size() != 0) {
                    break;
                }
                break;
            case 5:
                xpa xpaVar = (xpa) obj;
                if (i > 0 && xpaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((xpaVar.getHeight() - xpaVar.V) * 0.5f)));
                        float p = xpaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - xpaVar.V)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, qi2Var, wc9Var);
                            i2 += n0;
                            if (n0 < min) {
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
                break;
        }
        return super.n0(i, qi2Var, wc9Var);
    }

    @Override // kc9
    public final void u0(RecyclerView recyclerView, wc9 wc9Var, int i) {
        switch (this.I) {
            case 1:
                yh4 yh4Var = new yh4(this, recyclerView.getContext());
                yh4Var.a = i;
                v0(yh4Var);
                break;
            case 9:
                vnc vncVar = new vnc(this, recyclerView.getContext());
                vncVar.a = i;
                v0(vncVar);
                break;
            default:
                super.u0(recyclerView, wc9Var, i);
                break;
        }
    }

    @Override // a86, kc9
    public final boolean x0() {
        switch (this.I) {
            case 1:
                return true;
            case 2:
            case 3:
            case 6:
                return false;
            case 4:
            case 5:
            default:
                return super.x0();
        }
    }

    @Override // a86
    public final void y0(wc9 wc9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(wc9Var, iArr);
                break;
        }
    }

    public /* synthetic */ rg2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rg2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rg2(vec vecVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = vecVar;
    }
}
