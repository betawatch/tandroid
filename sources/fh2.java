// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class fh2 extends w86 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fh2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // ad9
    public final void R(ej2 ej2Var, md9 md9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(ej2Var, md9Var, v4Var);
                if (!((mk4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(ej2Var, md9Var, v4Var);
                if (((voc) obj).W) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(ej2Var, md9Var, v4Var);
                break;
        }
    }

    @Override // w86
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

    @Override // w86
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((a67) this.J).b.setTranslationY(pl.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // w86, ad9
    public final int l0(int i, ej2 ej2Var, md9 md9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((aj4) obj).K.o()) {
                    i = 0;
                }
                return super.l0(i, ej2Var, md9Var);
            case 4:
                s99 s99Var = (s99) obj;
                su suVar = s99Var.b;
                if (i < 0 && s99Var.C0 != 0.0f) {
                    float pullingLeftProgress = s99Var.getPullingLeftProgress();
                    s99Var.C0 += i;
                    if ((pullingLeftProgress > 1.0f) != (s99Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            suVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = s99Var.C0;
                    if (f < 0.0f) {
                        i = (int) f;
                        s99Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    fu fuVar = s99Var.T;
                    if (fuVar != null) {
                        fuVar.invalidate();
                    }
                    suVar.invalidate();
                }
                int l0 = super.l0(i, ej2Var, md9Var);
                if (i > 0 && l0 == 0 && suVar.getScrollState() == 1 && s99Var.n()) {
                    ValueAnimator valueAnimator = s99Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        s99Var.z0.cancel();
                    }
                    float pullingLeftProgress2 = s99Var.getPullingLeftProgress();
                    s99Var.C0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + s99Var.C0;
                    if ((pullingLeftProgress2 > 1.0f) != (s99Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            suVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    fu fuVar2 = s99Var.T;
                    if (fuVar2 != null) {
                        fuVar2.invalidate();
                    }
                    suVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, ej2Var, md9Var);
        }
    }

    @Override // w86, ad9
    public final int n0(int i, ej2 ej2Var, md9 md9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                sh2 sh2Var = (sh2) obj;
                if (sh2Var.R || sh2Var.O != 0 || sh2Var.F.size() != 0) {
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
                            int n0 = super.n0(min, ej2Var, md9Var);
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
        return super.n0(i, ej2Var, md9Var);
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

    @Override // w86, ad9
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

    @Override // w86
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

    public /* synthetic */ fh2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fh2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh2(qfc qfcVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = qfcVar;
    }
}
