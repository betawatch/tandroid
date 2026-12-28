// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ih2 extends tb6 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ih2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // vf9
    public final void R(ij2 ij2Var, hg9 hg9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(ij2Var, hg9Var, v4Var);
                if (!((mm4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(ij2Var, hg9Var, v4Var);
                if (((sff) obj).c0) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(ij2Var, hg9Var, v4Var);
                break;
        }
    }

    @Override // tb6
    public final int V0(hg9 hg9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((t4f) obj).l3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((awe) obj).l3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(hg9Var);
    }

    @Override // tb6
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((f87) this.J).b.setTranslationY(nm.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // tb6, vf9
    public final int l0(int i, ij2 ij2Var, hg9 hg9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((bl4) obj).N.h()) {
                    i = 0;
                }
                return super.l0(i, ij2Var, hg9Var);
            case 4:
                vc9 vc9Var = (vc9) obj;
                sc8 sc8Var = vc9Var.b;
                if (i < 0 && vc9Var.F0 != 0.0f) {
                    float pullingLeftProgress = vc9Var.getPullingLeftProgress();
                    vc9Var.F0 += i;
                    if ((pullingLeftProgress > 1.0f) != (vc9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            sc8Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = vc9Var.F0;
                    if (f < 0.0f) {
                        i = (int) f;
                        vc9Var.F0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    u6a u6aVar = vc9Var.W;
                    if (u6aVar != null) {
                        u6aVar.invalidate();
                    }
                    sc8Var.invalidate();
                }
                int l0 = super.l0(i, ij2Var, hg9Var);
                if (i > 0 && l0 == 0 && sc8Var.getScrollState() == 1 && vc9Var.n()) {
                    ValueAnimator valueAnimator = vc9Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        vc9Var.C0.cancel();
                    }
                    float pullingLeftProgress2 = vc9Var.getPullingLeftProgress();
                    vc9Var.F0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + vc9Var.F0;
                    if ((pullingLeftProgress2 > 1.0f) != (vc9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            sc8Var.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    u6a u6aVar2 = vc9Var.W;
                    if (u6aVar2 != null) {
                        u6aVar2.invalidate();
                    }
                    sc8Var.invalidate();
                }
                return l0;
            default:
                return super.l0(i, ij2Var, hg9Var);
        }
    }

    @Override // tb6, vf9
    public final int n0(int i, ij2 ij2Var, hg9 hg9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                uh2 uh2Var = (uh2) obj;
                if (uh2Var.U || uh2Var.R != 0 || uh2Var.I.size() != 0) {
                    break;
                }
                break;
            case 5:
                msa msaVar = (msa) obj;
                if (i > 0 && msaVar.R != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((msaVar.getHeight() - msaVar.b0) * 0.5f)));
                        float p = msaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - msaVar.b0)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, ij2Var, hg9Var);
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
        return super.n0(i, ij2Var, hg9Var);
    }

    @Override // vf9
    public final void u0(RecyclerView recyclerView, hg9 hg9Var, int i) {
        switch (this.I) {
            case 1:
                tk4 tk4Var = new tk4(this, recyclerView.getContext());
                tk4Var.a = i;
                v0(tk4Var);
                break;
            case 9:
                nff nffVar = new nff(this, recyclerView.getContext());
                nffVar.a = i;
                v0(nffVar);
                break;
            default:
                super.u0(recyclerView, hg9Var, i);
                break;
        }
    }

    @Override // tb6, vf9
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

    @Override // tb6
    public final void y0(hg9 hg9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(hg9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ih2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    public /* synthetic */ ih2(Object obj, byte b, boolean z) {
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ih2(t4f t4fVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = t4fVar;
    }
}
