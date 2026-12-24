// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dk2 extends di6 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dk2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // gp9
    public final void R(em2 em2Var, sp9 sp9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(em2Var, sp9Var, v4Var);
                if (!((pq4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(em2Var, sp9Var, v4Var);
                if (((y5d) obj).c0) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(em2Var, sp9Var, v4Var);
                break;
        }
    }

    @Override // di6
    public final int V0(sp9 sp9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((yuc) obj).l3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((wlc) obj).l3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(sp9Var);
    }

    @Override // di6
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((mf7) this.J).b.setTranslationY(cn.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // di6, gp9
    public final int l0(int i, em2 em2Var, sp9 sp9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((bp4) obj).N.h()) {
                    i = 0;
                }
                return super.l0(i, em2Var, sp9Var);
            case 4:
                bm9 bm9Var = (bm9) obj;
                ew ewVar = bm9Var.b;
                if (i < 0 && bm9Var.F0 != 0.0f) {
                    float pullingLeftProgress = bm9Var.getPullingLeftProgress();
                    bm9Var.F0 += i;
                    if ((pullingLeftProgress > 1.0f) != (bm9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            ewVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = bm9Var.F0;
                    if (f < 0.0f) {
                        i = (int) f;
                        bm9Var.F0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    wga wgaVar = bm9Var.W;
                    if (wgaVar != null) {
                        wgaVar.invalidate();
                    }
                    ewVar.invalidate();
                }
                int l0 = super.l0(i, em2Var, sp9Var);
                if (i > 0 && l0 == 0 && ewVar.getScrollState() == 1 && bm9Var.n()) {
                    ValueAnimator valueAnimator = bm9Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        bm9Var.C0.cancel();
                    }
                    float pullingLeftProgress2 = bm9Var.getPullingLeftProgress();
                    bm9Var.F0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + bm9Var.F0;
                    if ((pullingLeftProgress2 > 1.0f) != (bm9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            ewVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    wga wgaVar2 = bm9Var.W;
                    if (wgaVar2 != null) {
                        wgaVar2.invalidate();
                    }
                    ewVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, em2Var, sp9Var);
        }
    }

    @Override // di6, gp9
    public final int n0(int i, em2 em2Var, sp9 sp9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                qk2 qk2Var = (qk2) obj;
                if (qk2Var.U || qk2Var.R != 0 || qk2Var.I.size() != 0) {
                    break;
                }
                break;
            case 5:
                s3b s3bVar = (s3b) obj;
                if (i > 0 && s3bVar.R != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((s3bVar.getHeight() - s3bVar.b0) * 0.5f)));
                        float p = s3bVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - s3bVar.b0)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, em2Var, sp9Var);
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
        return super.n0(i, em2Var, sp9Var);
    }

    @Override // gp9
    public final void u0(RecyclerView recyclerView, sp9 sp9Var, int i) {
        switch (this.I) {
            case 1:
                uo4 uo4Var = new uo4(this, recyclerView.getContext());
                uo4Var.a = i;
                v0(uo4Var);
                break;
            case 9:
                t5d t5dVar = new t5d(this, recyclerView.getContext());
                t5dVar.a = i;
                v0(t5dVar);
                break;
            default:
                super.u0(recyclerView, sp9Var, i);
                break;
        }
    }

    @Override // di6, gp9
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

    @Override // di6
    public final void y0(sp9 sp9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(sp9Var, iArr);
                break;
        }
    }

    public /* synthetic */ dk2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dk2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk2(yuc yucVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = yucVar;
    }
}
