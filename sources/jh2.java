// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jh2 extends l96 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jh2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // pe9
    public final void R(ij2 ij2Var, bf9 bf9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(ij2Var, bf9Var, v4Var);
                if (!((zk4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(ij2Var, bf9Var, v4Var);
                if (((sqc) obj).W) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(ij2Var, bf9Var, v4Var);
                break;
        }
    }

    @Override // l96
    public final int V0(bf9 bf9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((mhc) obj).j3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((r8c) obj).j3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(bf9Var);
    }

    @Override // l96
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((q67) this.J).b.setTranslationY(ul.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // l96, pe9
    public final int l0(int i, ij2 ij2Var, bf9 bf9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((nj4) obj).K.g()) {
                    i = 0;
                }
                return super.l0(i, ij2Var, bf9Var);
            case 4:
                ib9 ib9Var = (ib9) obj;
                xu xuVar = ib9Var.b;
                if (i < 0 && ib9Var.C0 != 0.0f) {
                    float pullingLeftProgress = ib9Var.getPullingLeftProgress();
                    ib9Var.C0 += i;
                    if ((pullingLeftProgress > 1.0f) != (ib9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            xuVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = ib9Var.C0;
                    if (f < 0.0f) {
                        i = (int) f;
                        ib9Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    ku kuVar = ib9Var.T;
                    if (kuVar != null) {
                        kuVar.invalidate();
                    }
                    xuVar.invalidate();
                }
                int l0 = super.l0(i, ij2Var, bf9Var);
                if (i > 0 && l0 == 0 && xuVar.getScrollState() == 1 && ib9Var.n()) {
                    ValueAnimator valueAnimator = ib9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ib9Var.z0.cancel();
                    }
                    float pullingLeftProgress2 = ib9Var.getPullingLeftProgress();
                    ib9Var.C0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + ib9Var.C0;
                    if ((pullingLeftProgress2 > 1.0f) != (ib9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            xuVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    ku kuVar2 = ib9Var.T;
                    if (kuVar2 != null) {
                        kuVar2.invalidate();
                    }
                    xuVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, ij2Var, bf9Var);
        }
    }

    @Override // l96, pe9
    public final int n0(int i, ij2 ij2Var, bf9 bf9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                wh2 wh2Var = (wh2) obj;
                if (wh2Var.R || wh2Var.O != 0 || wh2Var.F.size() != 0) {
                    break;
                }
                break;
            case 5:
                gsa gsaVar = (gsa) obj;
                if (i > 0 && gsaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((gsaVar.getHeight() - gsaVar.V) * 0.5f)));
                        float p = gsaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - gsaVar.V)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, ij2Var, bf9Var);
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
        return super.n0(i, ij2Var, bf9Var);
    }

    @Override // pe9
    public final void u0(RecyclerView recyclerView, bf9 bf9Var, int i) {
        switch (this.I) {
            case 1:
                gj4 gj4Var = new gj4(this, recyclerView.getContext());
                gj4Var.a = i;
                v0(gj4Var);
                break;
            case 9:
                nqc nqcVar = new nqc(this, recyclerView.getContext());
                nqcVar.a = i;
                v0(nqcVar);
                break;
            default:
                super.u0(recyclerView, bf9Var, i);
                break;
        }
    }

    @Override // l96, pe9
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

    @Override // l96
    public final void y0(bf9 bf9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(bf9Var, iArr);
                break;
        }
    }

    public /* synthetic */ jh2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jh2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh2(mhc mhcVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = mhcVar;
    }
}
