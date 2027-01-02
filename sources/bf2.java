// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bf2 extends h66 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bf2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // k89
    public final void R(bh2 bh2Var, w89 w89Var, x4 x4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(bh2Var, w89Var, x4Var);
                if (!((gi4) obj).isEnabled()) {
                    x4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(bh2Var, w89Var, x4Var);
                if (((rrf) obj).c0) {
                    x4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(bh2Var, w89Var, x4Var);
                break;
        }
    }

    @Override // h66
    public final int V0(w89 w89Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((ogf) obj).l3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((r7f) obj).l3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(w89Var);
    }

    @Override // h66
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((b37) this.J).b.setTranslationY(pm.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // h66, k89
    public final int l0(int i, bh2 bh2Var, w89 w89Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((yg4) obj).N.o()) {
                    i = 0;
                }
                return super.l0(i, bh2Var, w89Var);
            case 4:
                o59 o59Var = (o59) obj;
                b78 b78Var = o59Var.b;
                if (i < 0 && o59Var.F0 != 0.0f) {
                    float pullingLeftProgress = o59Var.getPullingLeftProgress();
                    o59Var.F0 += i;
                    if ((pullingLeftProgress > 1.0f) != (o59Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            b78Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = o59Var.F0;
                    if (f < 0.0f) {
                        i = (int) f;
                        o59Var.F0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    ey9 ey9Var = o59Var.W;
                    if (ey9Var != null) {
                        ey9Var.invalidate();
                    }
                    b78Var.invalidate();
                }
                int l0 = super.l0(i, bh2Var, w89Var);
                if (i > 0 && l0 == 0 && b78Var.getScrollState() == 1 && o59Var.n()) {
                    ValueAnimator valueAnimator = o59Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        o59Var.C0.cancel();
                    }
                    float pullingLeftProgress2 = o59Var.getPullingLeftProgress();
                    o59Var.F0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + o59Var.F0;
                    if ((pullingLeftProgress2 > 1.0f) != (o59Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            b78Var.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    ey9 ey9Var2 = o59Var.W;
                    if (ey9Var2 != null) {
                        ey9Var2.invalidate();
                    }
                    b78Var.invalidate();
                }
                return l0;
            default:
                return super.l0(i, bh2Var, w89Var);
        }
    }

    @Override // h66, k89
    public final int n0(int i, bh2 bh2Var, w89 w89Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                nf2 nf2Var = (nf2) obj;
                if (nf2Var.U || nf2Var.R != 0 || nf2Var.I.size() != 0) {
                    break;
                }
                break;
            case 5:
                ria riaVar = (ria) obj;
                if (i > 0 && riaVar.R != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((riaVar.getHeight() - riaVar.b0) * 0.5f)));
                        float p = riaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - riaVar.b0)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, bh2Var, w89Var);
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
        return super.n0(i, bh2Var, w89Var);
    }

    @Override // k89
    public final void u0(RecyclerView recyclerView, w89 w89Var, int i) {
        switch (this.I) {
            case 1:
                rg4 rg4Var = new rg4(this, recyclerView.getContext());
                rg4Var.a = i;
                v0(rg4Var);
                break;
            case 9:
                mrf mrfVar = new mrf(this, recyclerView.getContext());
                mrfVar.a = i;
                v0(mrfVar);
                break;
            default:
                super.u0(recyclerView, w89Var, i);
                break;
        }
    }

    @Override // h66, k89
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

    @Override // h66
    public final void y0(w89 w89Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(w89Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bf2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    public /* synthetic */ bf2(Object obj, byte b, boolean z) {
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf2(ogf ogfVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = ogfVar;
    }
}
