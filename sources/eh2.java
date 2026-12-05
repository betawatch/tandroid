// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class eh2 extends g96 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eh2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // fe9
    public final void R(dj2 dj2Var, re9 re9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(dj2Var, re9Var, v4Var);
                if (!((xk4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(dj2Var, re9Var, v4Var);
                if (((lqc) obj).W) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(dj2Var, re9Var, v4Var);
                break;
        }
    }

    @Override // g96
    public final int V0(re9 re9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((fhc) obj).i3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((l8c) obj).i3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(re9Var);
    }

    @Override // g96
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((k67) this.J).b.setTranslationY(pl.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // g96, fe9
    public final int l0(int i, dj2 dj2Var, re9 re9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((kj4) obj).K.i()) {
                    i = 0;
                }
                return super.l0(i, dj2Var, re9Var);
            case 4:
                za9 za9Var = (za9) obj;
                su suVar = za9Var.b;
                if (i < 0 && za9Var.C0 != 0.0f) {
                    float pullingLeftProgress = za9Var.getPullingLeftProgress();
                    za9Var.C0 += i;
                    if ((pullingLeftProgress > 1.0f) != (za9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            suVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = za9Var.C0;
                    if (f < 0.0f) {
                        i = (int) f;
                        za9Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    fu fuVar = za9Var.T;
                    if (fuVar != null) {
                        fuVar.invalidate();
                    }
                    suVar.invalidate();
                }
                int l0 = super.l0(i, dj2Var, re9Var);
                if (i > 0 && l0 == 0 && suVar.getScrollState() == 1 && za9Var.n()) {
                    ValueAnimator valueAnimator = za9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        za9Var.z0.cancel();
                    }
                    float pullingLeftProgress2 = za9Var.getPullingLeftProgress();
                    za9Var.C0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + za9Var.C0;
                    if ((pullingLeftProgress2 > 1.0f) != (za9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            suVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    fu fuVar2 = za9Var.T;
                    if (fuVar2 != null) {
                        fuVar2.invalidate();
                    }
                    suVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, dj2Var, re9Var);
        }
    }

    @Override // g96, fe9
    public final int n0(int i, dj2 dj2Var, re9 re9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                rh2 rh2Var = (rh2) obj;
                if (rh2Var.R || rh2Var.O != 0 || rh2Var.F.size() != 0) {
                    break;
                }
                break;
            case 5:
                tra traVar = (tra) obj;
                if (i > 0 && traVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((traVar.getHeight() - traVar.V) * 0.5f)));
                        float p = traVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - traVar.V)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, dj2Var, re9Var);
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
        return super.n0(i, dj2Var, re9Var);
    }

    @Override // fe9
    public final void u0(RecyclerView recyclerView, re9 re9Var, int i) {
        switch (this.I) {
            case 1:
                dj4 dj4Var = new dj4(this, recyclerView.getContext());
                dj4Var.a = i;
                v0(dj4Var);
                break;
            case 9:
                gqc gqcVar = new gqc(this, recyclerView.getContext());
                gqcVar.a = i;
                v0(gqcVar);
                break;
            default:
                super.u0(recyclerView, re9Var, i);
                break;
        }
    }

    @Override // g96, fe9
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

    @Override // g96
    public final void y0(re9 re9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(re9Var, iArr);
                break;
        }
    }

    public /* synthetic */ eh2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eh2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eh2(fhc fhcVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = fhcVar;
    }
}
