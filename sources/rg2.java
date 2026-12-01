// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rg2 extends b86 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rg2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // jc9
    public final void R(qi2 qi2Var, vc9 vc9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(qi2Var, vc9Var, v4Var);
                if (!((sj4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(qi2Var, vc9Var, v4Var);
                if (((wnc) obj).W) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(qi2Var, vc9Var, v4Var);
                break;
        }
    }

    @Override // b86
    public final int V0(vc9 vc9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((tec) obj).i3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((c6c) obj).i3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(vc9Var);
    }

    @Override // b86
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((g57) this.J).b.setTranslationY(gl.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // b86, jc9
    public final int l0(int i, qi2 qi2Var, vc9 vc9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((gi4) obj).K.o()) {
                    i = 0;
                }
                return super.l0(i, qi2Var, vc9Var);
            case 4:
                y89 y89Var = (y89) obj;
                eu euVar = y89Var.b;
                if (i < 0 && y89Var.C0 != 0.0f) {
                    float pullingLeftProgress = y89Var.getPullingLeftProgress();
                    y89Var.C0 += i;
                    if ((pullingLeftProgress > 1.0f) != (y89Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            euVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = y89Var.C0;
                    if (f < 0.0f) {
                        i = (int) f;
                        y89Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    rt rtVar = y89Var.T;
                    if (rtVar != null) {
                        rtVar.invalidate();
                    }
                    euVar.invalidate();
                }
                int l0 = super.l0(i, qi2Var, vc9Var);
                if (i > 0 && l0 == 0 && euVar.getScrollState() == 1 && y89Var.n()) {
                    ValueAnimator valueAnimator = y89Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        y89Var.z0.cancel();
                    }
                    float pullingLeftProgress2 = y89Var.getPullingLeftProgress();
                    y89Var.C0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + y89Var.C0;
                    if ((pullingLeftProgress2 > 1.0f) != (y89Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            euVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    rt rtVar2 = y89Var.T;
                    if (rtVar2 != null) {
                        rtVar2.invalidate();
                    }
                    euVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, qi2Var, vc9Var);
        }
    }

    @Override // b86, jc9
    public final int n0(int i, qi2 qi2Var, vc9 vc9Var) {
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
                wpa wpaVar = (wpa) obj;
                if (i > 0 && wpaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((wpaVar.getHeight() - wpaVar.V) * 0.5f)));
                        float p = wpaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - wpaVar.V)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, qi2Var, vc9Var);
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
        return super.n0(i, qi2Var, vc9Var);
    }

    @Override // jc9
    public final void u0(RecyclerView recyclerView, vc9 vc9Var, int i) {
        switch (this.I) {
            case 1:
                zh4 zh4Var = new zh4(this, recyclerView.getContext());
                zh4Var.a = i;
                v0(zh4Var);
                break;
            case 9:
                rnc rncVar = new rnc(this, recyclerView.getContext());
                rncVar.a = i;
                v0(rncVar);
                break;
            default:
                super.u0(recyclerView, vc9Var, i);
                break;
        }
    }

    @Override // b86, jc9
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

    @Override // b86
    public final void y0(vc9 vc9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(vc9Var, iArr);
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
    public rg2(tec tecVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = tecVar;
    }
}
