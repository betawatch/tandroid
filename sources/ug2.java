// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ug2 extends v66 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ug2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // ia9
    public final void R(vi2 vi2Var, ua9 ua9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(vi2Var, ua9Var, v4Var);
                if (!((xi4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(vi2Var, ua9Var, v4Var);
                if (((wlc) obj).W) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(vi2Var, ua9Var, v4Var);
                break;
        }
    }

    @Override // v66
    public final int V0(ua9 ua9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((scc) obj).i3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((a4c) obj).i3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(ua9Var);
    }

    @Override // v66
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((z37) this.J).b.setTranslationY(hm.L(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // v66, ia9
    public final int l0(int i, vi2 vi2Var, ua9 ua9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((kh4) obj).K.i()) {
                    i = 0;
                }
                return super.l0(i, vi2Var, ua9Var);
            case 4:
                x69 x69Var = (x69) obj;
                fv fvVar = x69Var.b;
                if (i < 0 && x69Var.C0 != 0.0f) {
                    float pullingLeftProgress = x69Var.getPullingLeftProgress();
                    x69Var.C0 += i;
                    if ((pullingLeftProgress > 1.0f) != (x69Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            fvVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = x69Var.C0;
                    if (f < 0.0f) {
                        i = (int) f;
                        x69Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    su suVar = x69Var.T;
                    if (suVar != null) {
                        suVar.invalidate();
                    }
                    fvVar.invalidate();
                }
                int l0 = super.l0(i, vi2Var, ua9Var);
                if (i > 0 && l0 == 0 && fvVar.getScrollState() == 1 && x69Var.n()) {
                    ValueAnimator valueAnimator = x69Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        x69Var.z0.cancel();
                    }
                    float pullingLeftProgress2 = x69Var.getPullingLeftProgress();
                    x69Var.C0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + x69Var.C0;
                    if ((pullingLeftProgress2 > 1.0f) != (x69Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            fvVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    su suVar2 = x69Var.T;
                    if (suVar2 != null) {
                        suVar2.invalidate();
                    }
                    fvVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, vi2Var, ua9Var);
        }
    }

    @Override // v66, ia9
    public final int n0(int i, vi2 vi2Var, ua9 ua9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                hh2 hh2Var = (hh2) obj;
                if (hh2Var.R || hh2Var.O != 0 || hh2Var.F.size() != 0) {
                    break;
                }
                break;
            case 5:
                rna rnaVar = (rna) obj;
                if (i > 0 && rnaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((rnaVar.getHeight() - rnaVar.V) * 0.5f)));
                        float p = rnaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - rnaVar.V)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, vi2Var, ua9Var);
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
        return super.n0(i, vi2Var, ua9Var);
    }

    @Override // ia9
    public final void u0(RecyclerView recyclerView, ua9 ua9Var, int i) {
        switch (this.I) {
            case 1:
                dh4 dh4Var = new dh4(this, recyclerView.getContext());
                dh4Var.a = i;
                v0(dh4Var);
                break;
            case 9:
                rlc rlcVar = new rlc(this, recyclerView.getContext());
                rlcVar.a = i;
                v0(rlcVar);
                break;
            default:
                super.u0(recyclerView, ua9Var, i);
                break;
        }
    }

    @Override // v66, ia9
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

    @Override // v66
    public final void y0(ua9 ua9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(ua9Var, iArr);
                break;
        }
    }

    public /* synthetic */ ug2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ug2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug2(scc sccVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = sccVar;
    }
}
