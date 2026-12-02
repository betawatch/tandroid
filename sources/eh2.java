// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class eh2 extends v86 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eh2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // ad9
    public final void R(dj2 dj2Var, md9 md9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(dj2Var, md9Var, v4Var);
                if (!((mk4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(dj2Var, md9Var, v4Var);
                if (((voc) obj).W) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(dj2Var, md9Var, v4Var);
                break;
        }
    }

    @Override // v86
    public final int V0(md9 md9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((qfc) obj).i3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((x6c) obj).i3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(md9Var);
    }

    @Override // v86
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((z57) this.J).b.setTranslationY(ol.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // v86, ad9
    public final int l0(int i, dj2 dj2Var, md9 md9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((aj4) obj).K.o()) {
                    i = 0;
                }
                return super.l0(i, dj2Var, md9Var);
            case 4:
                r99 r99Var = (r99) obj;
                ru ruVar = r99Var.b;
                if (i < 0 && r99Var.C0 != 0.0f) {
                    float pullingLeftProgress = r99Var.getPullingLeftProgress();
                    r99Var.C0 += i;
                    if ((pullingLeftProgress > 1.0f) != (r99Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            ruVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = r99Var.C0;
                    if (f < 0.0f) {
                        i = (int) f;
                        r99Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    eu euVar = r99Var.T;
                    if (euVar != null) {
                        euVar.invalidate();
                    }
                    ruVar.invalidate();
                }
                int l0 = super.l0(i, dj2Var, md9Var);
                if (i > 0 && l0 == 0 && ruVar.getScrollState() == 1 && r99Var.n()) {
                    ValueAnimator valueAnimator = r99Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        r99Var.z0.cancel();
                    }
                    float pullingLeftProgress2 = r99Var.getPullingLeftProgress();
                    r99Var.C0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + r99Var.C0;
                    if ((pullingLeftProgress2 > 1.0f) != (r99Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            ruVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    eu euVar2 = r99Var.T;
                    if (euVar2 != null) {
                        euVar2.invalidate();
                    }
                    ruVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, dj2Var, md9Var);
        }
    }

    @Override // v86, ad9
    public final int n0(int i, dj2 dj2Var, md9 md9Var) {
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
                nqa nqaVar = (nqa) obj;
                if (i > 0 && nqaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((nqaVar.getHeight() - nqaVar.V) * 0.5f)));
                        float p = nqaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - nqaVar.V)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, dj2Var, md9Var);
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
        return super.n0(i, dj2Var, md9Var);
    }

    @Override // ad9
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
        switch (this.I) {
            case 1:
                ti4 ti4Var = new ti4(this, recyclerView.getContext());
                ti4Var.a = i;
                v0(ti4Var);
                break;
            case 9:
                qoc qocVar = new qoc(this, recyclerView.getContext());
                qocVar.a = i;
                v0(qocVar);
                break;
            default:
                super.u0(recyclerView, md9Var, i);
                break;
        }
    }

    @Override // v86, ad9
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

    @Override // v86
    public final void y0(md9 md9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(md9Var, iArr);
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
    public eh2(qfc qfcVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = qfcVar;
    }
}
