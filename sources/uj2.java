// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class uj2 extends xh6 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uj2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // ap9
    public final void R(vl2 vl2Var, mp9 mp9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(vl2Var, mp9Var, v4Var);
                if (!((gq4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(vl2Var, mp9Var, v4Var);
                if (((epe) obj).c0) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(vl2Var, mp9Var, v4Var);
                break;
        }
    }

    @Override // xh6
    public final int V0(mp9 mp9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((cee) obj).l3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((a5e) obj).l3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(mp9Var);
    }

    @Override // xh6
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((df7) this.J).b.setTranslationY(an.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // xh6, ap9
    public final int l0(int i, vl2 vl2Var, mp9 mp9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((so4) obj).N.l()) {
                    i = 0;
                }
                return super.l0(i, vl2Var, mp9Var);
            case 4:
                vl9 vl9Var = (vl9) obj;
                cw cwVar = vl9Var.b;
                if (i < 0 && vl9Var.F0 != 0.0f) {
                    float pullingLeftProgress = vl9Var.getPullingLeftProgress();
                    vl9Var.F0 += i;
                    if ((pullingLeftProgress > 1.0f) != (vl9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            cwVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = vl9Var.F0;
                    if (f < 0.0f) {
                        i = (int) f;
                        vl9Var.F0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    pga pgaVar = vl9Var.W;
                    if (pgaVar != null) {
                        pgaVar.invalidate();
                    }
                    cwVar.invalidate();
                }
                int l0 = super.l0(i, vl2Var, mp9Var);
                if (i > 0 && l0 == 0 && cwVar.getScrollState() == 1 && vl9Var.n()) {
                    ValueAnimator valueAnimator = vl9Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        vl9Var.C0.cancel();
                    }
                    float pullingLeftProgress2 = vl9Var.getPullingLeftProgress();
                    vl9Var.F0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + vl9Var.F0;
                    if ((pullingLeftProgress2 > 1.0f) != (vl9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            cwVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    pga pgaVar2 = vl9Var.W;
                    if (pgaVar2 != null) {
                        pgaVar2.invalidate();
                    }
                    cwVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, vl2Var, mp9Var);
        }
    }

    @Override // xh6, ap9
    public final int n0(int i, vl2 vl2Var, mp9 mp9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                hk2 hk2Var = (hk2) obj;
                if (hk2Var.U || hk2Var.R != 0 || hk2Var.I.size() != 0) {
                    break;
                }
                break;
            case 5:
                k3b k3bVar = (k3b) obj;
                if (i > 0 && k3bVar.R != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((k3bVar.getHeight() - k3bVar.b0) * 0.5f)));
                        float p = k3bVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - k3bVar.b0)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, vl2Var, mp9Var);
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
        return super.n0(i, vl2Var, mp9Var);
    }

    @Override // ap9
    public final void u0(RecyclerView recyclerView, mp9 mp9Var, int i) {
        switch (this.I) {
            case 1:
                lo4 lo4Var = new lo4(this, recyclerView.getContext());
                lo4Var.a = i;
                v0(lo4Var);
                break;
            case 9:
                zoe zoeVar = new zoe(this, recyclerView.getContext());
                zoeVar.a = i;
                v0(zoeVar);
                break;
            default:
                super.u0(recyclerView, mp9Var, i);
                break;
        }
    }

    @Override // xh6, ap9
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

    @Override // xh6
    public final void y0(mp9 mp9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(mp9Var, iArr);
                break;
        }
    }

    public /* synthetic */ uj2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uj2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj2(cee ceeVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = ceeVar;
    }
}
