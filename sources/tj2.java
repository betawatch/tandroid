// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tj2 extends vh6 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tj2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // bo9
    public final void R(ul2 ul2Var, no9 no9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(ul2Var, no9Var, v4Var);
                if (!((fq4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(ul2Var, no9Var, v4Var);
                if (((pne) obj).c0) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(ul2Var, no9Var, v4Var);
                break;
        }
    }

    @Override // vh6
    public final int V0(no9 no9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((qce) obj).l3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((n3e) obj).l3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(no9Var);
    }

    @Override // vh6
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((pe7) this.J).b.setTranslationY(an.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // vh6, bo9
    public final int l0(int i, ul2 ul2Var, no9 no9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((ro4) obj).N.l()) {
                    i = 0;
                }
                return super.l0(i, ul2Var, no9Var);
            case 4:
                wk9 wk9Var = (wk9) obj;
                cw cwVar = wk9Var.b;
                if (i < 0 && wk9Var.F0 != 0.0f) {
                    float pullingLeftProgress = wk9Var.getPullingLeftProgress();
                    wk9Var.F0 += i;
                    if ((pullingLeftProgress > 1.0f) != (wk9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            cwVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = wk9Var.F0;
                    if (f < 0.0f) {
                        i = (int) f;
                        wk9Var.F0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    qfa qfaVar = wk9Var.W;
                    if (qfaVar != null) {
                        qfaVar.invalidate();
                    }
                    cwVar.invalidate();
                }
                int l0 = super.l0(i, ul2Var, no9Var);
                if (i > 0 && l0 == 0 && cwVar.getScrollState() == 1 && wk9Var.n()) {
                    ValueAnimator valueAnimator = wk9Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        wk9Var.C0.cancel();
                    }
                    float pullingLeftProgress2 = wk9Var.getPullingLeftProgress();
                    wk9Var.F0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + wk9Var.F0;
                    if ((pullingLeftProgress2 > 1.0f) != (wk9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            cwVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    qfa qfaVar2 = wk9Var.W;
                    if (qfaVar2 != null) {
                        qfaVar2.invalidate();
                    }
                    cwVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, ul2Var, no9Var);
        }
    }

    @Override // vh6, bo9
    public final int n0(int i, ul2 ul2Var, no9 no9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                gk2 gk2Var = (gk2) obj;
                if (gk2Var.U || gk2Var.R != 0 || gk2Var.I.size() != 0) {
                    break;
                }
                break;
            case 5:
                l2b l2bVar = (l2b) obj;
                if (i > 0 && l2bVar.R != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((l2bVar.getHeight() - l2bVar.b0) * 0.5f)));
                        float p = l2bVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - l2bVar.b0)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, ul2Var, no9Var);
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
        return super.n0(i, ul2Var, no9Var);
    }

    @Override // bo9
    public final void u0(RecyclerView recyclerView, no9 no9Var, int i) {
        switch (this.I) {
            case 1:
                ko4 ko4Var = new ko4(this, recyclerView.getContext());
                ko4Var.a = i;
                v0(ko4Var);
                break;
            case 9:
                kne kneVar = new kne(this, recyclerView.getContext());
                kneVar.a = i;
                v0(kneVar);
                break;
            default:
                super.u0(recyclerView, no9Var, i);
                break;
        }
    }

    @Override // vh6, bo9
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

    @Override // vh6
    public final void y0(no9 no9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(no9Var, iArr);
                break;
        }
    }

    public /* synthetic */ tj2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tj2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj2(qce qceVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = qceVar;
    }
}
