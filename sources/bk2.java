// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bk2 extends bi6 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bk2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // go9
    public final void R(cm2 cm2Var, so9 so9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(cm2Var, so9Var, v4Var);
                if (!((nq4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(cm2Var, so9Var, v4Var);
                if (((n4d) obj).c0) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(cm2Var, so9Var, v4Var);
                break;
        }
    }

    @Override // bi6
    public final int V0(so9 so9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((ptc) obj).l3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((mkc) obj).l3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(so9Var);
    }

    @Override // bi6
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((xe7) this.J).b.setTranslationY(cn.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // bi6, go9
    public final int l0(int i, cm2 cm2Var, so9 so9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((ap4) obj).N.h()) {
                    i = 0;
                }
                return super.l0(i, cm2Var, so9Var);
            case 4:
                bl9 bl9Var = (bl9) obj;
                ew ewVar = bl9Var.b;
                if (i < 0 && bl9Var.F0 != 0.0f) {
                    float pullingLeftProgress = bl9Var.getPullingLeftProgress();
                    bl9Var.F0 += i;
                    if ((pullingLeftProgress > 1.0f) != (bl9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            ewVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = bl9Var.F0;
                    if (f < 0.0f) {
                        i = (int) f;
                        bl9Var.F0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    xfa xfaVar = bl9Var.W;
                    if (xfaVar != null) {
                        xfaVar.invalidate();
                    }
                    ewVar.invalidate();
                }
                int l0 = super.l0(i, cm2Var, so9Var);
                if (i > 0 && l0 == 0 && ewVar.getScrollState() == 1 && bl9Var.n()) {
                    ValueAnimator valueAnimator = bl9Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        bl9Var.C0.cancel();
                    }
                    float pullingLeftProgress2 = bl9Var.getPullingLeftProgress();
                    bl9Var.F0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + bl9Var.F0;
                    if ((pullingLeftProgress2 > 1.0f) != (bl9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            ewVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    xfa xfaVar2 = bl9Var.W;
                    if (xfaVar2 != null) {
                        xfaVar2.invalidate();
                    }
                    ewVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, cm2Var, so9Var);
        }
    }

    @Override // bi6, go9
    public final int n0(int i, cm2 cm2Var, so9 so9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                ok2 ok2Var = (ok2) obj;
                if (ok2Var.U || ok2Var.R != 0 || ok2Var.I.size() != 0) {
                    break;
                }
                break;
            case 5:
                s2b s2bVar = (s2b) obj;
                if (i > 0 && s2bVar.R != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((s2bVar.getHeight() - s2bVar.b0) * 0.5f)));
                        float p = s2bVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - s2bVar.b0)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, cm2Var, so9Var);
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
        return super.n0(i, cm2Var, so9Var);
    }

    @Override // go9
    public final void u0(RecyclerView recyclerView, so9 so9Var, int i) {
        switch (this.I) {
            case 1:
                so4 so4Var = new so4(this, recyclerView.getContext());
                so4Var.a = i;
                v0(so4Var);
                break;
            case 9:
                i4d i4dVar = new i4d(this, recyclerView.getContext());
                i4dVar.a = i;
                v0(i4dVar);
                break;
            default:
                super.u0(recyclerView, so9Var, i);
                break;
        }
    }

    @Override // bi6, go9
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

    @Override // bi6
    public final void y0(so9 so9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(so9Var, iArr);
                break;
        }
    }

    public /* synthetic */ bk2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bk2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk2(ptc ptcVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = ptcVar;
    }
}
