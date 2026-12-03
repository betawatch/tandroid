// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class eh2 extends u86 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eh2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // zc9
    public final void R(dj2 dj2Var, ld9 ld9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(dj2Var, ld9Var, v4Var);
                if (!((lk4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(dj2Var, ld9Var, v4Var);
                if (((uoc) obj).W) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(dj2Var, ld9Var, v4Var);
                break;
        }
    }

    @Override // u86
    public final int V0(ld9 ld9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((pfc) obj).i3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((w6c) obj).i3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(ld9Var);
    }

    @Override // u86
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((y57) this.J).b.setTranslationY(ol.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // u86, zc9
    public final int l0(int i, dj2 dj2Var, ld9 ld9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((zi4) obj).K.o()) {
                    i = 0;
                }
                return super.l0(i, dj2Var, ld9Var);
            case 4:
                q99 q99Var = (q99) obj;
                ru ruVar = q99Var.b;
                if (i < 0 && q99Var.C0 != 0.0f) {
                    float pullingLeftProgress = q99Var.getPullingLeftProgress();
                    q99Var.C0 += i;
                    if ((pullingLeftProgress > 1.0f) != (q99Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            ruVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = q99Var.C0;
                    if (f < 0.0f) {
                        i = (int) f;
                        q99Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    eu euVar = q99Var.T;
                    if (euVar != null) {
                        euVar.invalidate();
                    }
                    ruVar.invalidate();
                }
                int l0 = super.l0(i, dj2Var, ld9Var);
                if (i > 0 && l0 == 0 && ruVar.getScrollState() == 1 && q99Var.n()) {
                    ValueAnimator valueAnimator = q99Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        q99Var.z0.cancel();
                    }
                    float pullingLeftProgress2 = q99Var.getPullingLeftProgress();
                    q99Var.C0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + q99Var.C0;
                    if ((pullingLeftProgress2 > 1.0f) != (q99Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            ruVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    eu euVar2 = q99Var.T;
                    if (euVar2 != null) {
                        euVar2.invalidate();
                    }
                    ruVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, dj2Var, ld9Var);
        }
    }

    @Override // u86, zc9
    public final int n0(int i, dj2 dj2Var, ld9 ld9Var) {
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
                mqa mqaVar = (mqa) obj;
                if (i > 0 && mqaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((mqaVar.getHeight() - mqaVar.V) * 0.5f)));
                        float p = mqaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - mqaVar.V)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, dj2Var, ld9Var);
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
        return super.n0(i, dj2Var, ld9Var);
    }

    @Override // zc9
    public final void u0(RecyclerView recyclerView, ld9 ld9Var, int i) {
        switch (this.I) {
            case 1:
                si4 si4Var = new si4(this, recyclerView.getContext());
                si4Var.a = i;
                v0(si4Var);
                break;
            case 9:
                poc pocVar = new poc(this, recyclerView.getContext());
                pocVar.a = i;
                v0(pocVar);
                break;
            default:
                super.u0(recyclerView, ld9Var, i);
                break;
        }
    }

    @Override // u86, zc9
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

    @Override // u86
    public final void y0(ld9 ld9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(ld9Var, iArr);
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
    public eh2(pfc pfcVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = pfcVar;
    }
}
