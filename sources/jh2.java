// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jh2 extends xb6 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jh2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // nh9
    public final void R(jj2 jj2Var, zh9 zh9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(jj2Var, zh9Var, v4Var);
                if (!((nm4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(jj2Var, zh9Var, v4Var);
                if (((pjf) obj).c0) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(jj2Var, zh9Var, v4Var);
                break;
        }
    }

    @Override // xb6
    public final int V0(zh9 zh9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((l8f) obj).l3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((fze) obj).l3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(zh9Var);
    }

    @Override // xb6
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((l97) this.J).b.setTranslationY(nm.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // xb6, nh9
    public final int l0(int i, jj2 jj2Var, zh9 zh9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((cl4) obj).N.h()) {
                    i = 0;
                }
                return super.l0(i, jj2Var, zh9Var);
            case 4:
                ne9 ne9Var = (ne9) obj;
                le8 le8Var = ne9Var.b;
                if (i < 0 && ne9Var.F0 != 0.0f) {
                    float pullingLeftProgress = ne9Var.getPullingLeftProgress();
                    ne9Var.F0 += i;
                    if ((pullingLeftProgress > 1.0f) != (ne9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            le8Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = ne9Var.F0;
                    if (f < 0.0f) {
                        i = (int) f;
                        ne9Var.F0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    p8a p8aVar = ne9Var.W;
                    if (p8aVar != null) {
                        p8aVar.invalidate();
                    }
                    le8Var.invalidate();
                }
                int l0 = super.l0(i, jj2Var, zh9Var);
                if (i > 0 && l0 == 0 && le8Var.getScrollState() == 1 && ne9Var.n()) {
                    ValueAnimator valueAnimator = ne9Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ne9Var.C0.cancel();
                    }
                    float pullingLeftProgress2 = ne9Var.getPullingLeftProgress();
                    ne9Var.F0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + ne9Var.F0;
                    if ((pullingLeftProgress2 > 1.0f) != (ne9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            le8Var.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    p8a p8aVar2 = ne9Var.W;
                    if (p8aVar2 != null) {
                        p8aVar2.invalidate();
                    }
                    le8Var.invalidate();
                }
                return l0;
            default:
                return super.l0(i, jj2Var, zh9Var);
        }
    }

    @Override // xb6, nh9
    public final int n0(int i, jj2 jj2Var, zh9 zh9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                vh2 vh2Var = (vh2) obj;
                if (vh2Var.U || vh2Var.R != 0 || vh2Var.I.size() != 0) {
                    break;
                }
                break;
            case 5:
                fua fuaVar = (fua) obj;
                if (i > 0 && fuaVar.R != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((fuaVar.getHeight() - fuaVar.b0) * 0.5f)));
                        float p = fuaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - fuaVar.b0)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, jj2Var, zh9Var);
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
        return super.n0(i, jj2Var, zh9Var);
    }

    @Override // nh9
    public final void u0(RecyclerView recyclerView, zh9 zh9Var, int i) {
        switch (this.I) {
            case 1:
                uk4 uk4Var = new uk4(this, recyclerView.getContext());
                uk4Var.a = i;
                v0(uk4Var);
                break;
            case 9:
                kjf kjfVar = new kjf(this, recyclerView.getContext());
                kjfVar.a = i;
                v0(kjfVar);
                break;
            default:
                super.u0(recyclerView, zh9Var, i);
                break;
        }
    }

    @Override // xb6, nh9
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

    @Override // xb6
    public final void y0(zh9 zh9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(zh9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jh2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    public /* synthetic */ jh2(Object obj, byte b, boolean z) {
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh2(l8f l8fVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = l8fVar;
    }
}
