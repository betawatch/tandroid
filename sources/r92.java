// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class r92 extends jgb {
    public final /* synthetic */ byte S;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r92(s92 s92Var) {
        super(null, true);
        this.S = (byte) 0;
        this.T = s92Var;
    }

    @Override // jgb
    public final boolean c(bxb bxbVar, k2d k2dVar) {
        switch (this.S) {
            case 1:
                return (((bxbVar == null || bxbVar.linked_community_id == 0) && (k2dVar == null || k2dVar.linked_community_id == 0)) || ((yi3) this.T).R0) ? false : true;
            default:
                return super.c(bxbVar, k2dVar);
        }
    }

    @Override // jgb
    public final boolean d(long j) {
        switch (this.S) {
            case 1:
                yi3 yi3Var = (yi3) this.T;
                an3 an3Var = yi3Var.H4;
                if (an3Var != null && !yi3Var.R0) {
                    int i = yi3Var.I0;
                    if (j > 0) {
                        k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
                        if (b2 != null && b2.linked_community_id != 0) {
                            an3Var.showDialog(new uq2(an3Var, b2.linked_community_id));
                            return true;
                        }
                    } else {
                        bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
                        if (O0 != null && O0.linked_community_id != 0) {
                            an3Var.showDialog(new uq2(an3Var, O0.linked_community_id));
                            return true;
                        }
                    }
                }
                return false;
            default:
                return super.d(j);
        }
    }

    @Override // jgb
    public final void e() {
        switch (this.S) {
            case 1:
                yi3 yi3Var = (yi3) this.T;
                ui3 ui3Var = yi3Var.g0;
                if (ui3Var != null) {
                    ui3Var.u(yi3Var);
                    break;
                }
                break;
        }
    }

    @Override // jgb
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                s92 s92Var = (s92) view;
                s92Var.L.getOrCreateStoryViewer().H(s92Var.getContext(), j, new md1(this, (byte) 23));
                break;
            case 1:
                yi3 yi3Var = (yi3) view;
                ui3 ui3Var = yi3Var.g0;
                if (ui3Var != null) {
                    if (yi3Var.M0 == 0) {
                        ui3Var.k(yi3Var);
                        break;
                    } else {
                        ui3Var.r();
                        break;
                    }
                }
                break;
            case 2:
                ((ld9) view).b(j);
                break;
            default:
                q9f q9fVar = (q9f) view;
                e R = LaunchActivity.R();
                if (R != null) {
                    R.getOrCreateStoryViewer().getClass();
                    R.getOrCreateStoryViewer().H(q9fVar.getContext(), j, fgb.a((ch9) q9fVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r92(ld9 ld9Var, ule uleVar) {
        super(uleVar, false);
        this.S = (byte) 2;
        this.T = ld9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r92(ViewGroup viewGroup, byte b) {
        super(null, false);
        this.S = b;
        this.T = viewGroup;
    }
}
