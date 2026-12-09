// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nh2 extends ra6 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nh2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // tf9
    public final void R(mj2 mj2Var, fg9 fg9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(mj2Var, fg9Var, v4Var);
                if (!((dl4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(mj2Var, fg9Var, v4Var);
                if (((lrc) obj).W) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(mj2Var, fg9Var, v4Var);
                break;
        }
    }

    @Override // ra6
    public final int V0(fg9 fg9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((gic) obj).j3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((l9c) obj).j3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(fg9Var);
    }

    @Override // ra6
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((u77) this.J).b.setTranslationY(bm.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // ra6, tf9
    public final int l0(int i, mj2 mj2Var, fg9 fg9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((rj4) obj).K.g()) {
                    i = 0;
                }
                return super.l0(i, mj2Var, fg9Var);
            case 4:
                nc9 nc9Var = (nc9) obj;
                cv cvVar = nc9Var.b;
                if (i < 0 && nc9Var.C0 != 0.0f) {
                    float pullingLeftProgress = nc9Var.getPullingLeftProgress();
                    nc9Var.C0 += i;
                    if ((pullingLeftProgress > 1.0f) != (nc9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            cvVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = nc9Var.C0;
                    if (f < 0.0f) {
                        i = (int) f;
                        nc9Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    pu puVar = nc9Var.T;
                    if (puVar != null) {
                        puVar.invalidate();
                    }
                    cvVar.invalidate();
                }
                int l0 = super.l0(i, mj2Var, fg9Var);
                if (i > 0 && l0 == 0 && cvVar.getScrollState() == 1 && nc9Var.n()) {
                    ValueAnimator valueAnimator = nc9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        nc9Var.z0.cancel();
                    }
                    float pullingLeftProgress2 = nc9Var.getPullingLeftProgress();
                    nc9Var.C0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + nc9Var.C0;
                    if ((pullingLeftProgress2 > 1.0f) != (nc9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            cvVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    pu puVar2 = nc9Var.T;
                    if (puVar2 != null) {
                        puVar2.invalidate();
                    }
                    cvVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, mj2Var, fg9Var);
        }
    }

    @Override // ra6, tf9
    public final int n0(int i, mj2 mj2Var, fg9 fg9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                ai2 ai2Var = (ai2) obj;
                if (ai2Var.R || ai2Var.O != 0 || ai2Var.F.size() != 0) {
                    break;
                }
                break;
            case 5:
                cta ctaVar = (cta) obj;
                if (i > 0 && ctaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((ctaVar.getHeight() - ctaVar.V) * 0.5f)));
                        float p = ctaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - ctaVar.V)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, mj2Var, fg9Var);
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
        return super.n0(i, mj2Var, fg9Var);
    }

    @Override // tf9
    public final void u0(RecyclerView recyclerView, fg9 fg9Var, int i) {
        switch (this.I) {
            case 1:
                kj4 kj4Var = new kj4(this, recyclerView.getContext());
                kj4Var.a = i;
                v0(kj4Var);
                break;
            case 9:
                grc grcVar = new grc(this, recyclerView.getContext());
                grcVar.a = i;
                v0(grcVar);
                break;
            default:
                super.u0(recyclerView, fg9Var, i);
                break;
        }
    }

    @Override // ra6, tf9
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

    @Override // ra6
    public final void y0(fg9 fg9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(fg9Var, iArr);
                break;
        }
    }

    public /* synthetic */ nh2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nh2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nh2(gic gicVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = gicVar;
    }
}
