// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class q92 extends qeb {
    public final /* synthetic */ byte S;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q92(r92 r92Var) {
        super(null, true);
        this.S = (byte) 0;
        this.T = r92Var;
    }

    @Override // qeb
    public final boolean c(tub tubVar, qzc qzcVar) {
        switch (this.S) {
            case 1:
                return (((tubVar == null || tubVar.linked_community_id == 0) && (qzcVar == null || qzcVar.linked_community_id == 0)) || ((xi3) this.T).R0) ? false : true;
            default:
                return super.c(tubVar, qzcVar);
        }
    }

    @Override // qeb
    public final boolean d(long j) {
        switch (this.S) {
            case 1:
                xi3 xi3Var = (xi3) this.T;
                zm3 zm3Var = xi3Var.H4;
                if (zm3Var != null && !xi3Var.R0) {
                    int i = xi3Var.I0;
                    if (j > 0) {
                        qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
                        if (b2 != null && b2.linked_community_id != 0) {
                            zm3Var.showDialog(new tq2(zm3Var, b2.linked_community_id));
                            return true;
                        }
                    } else {
                        tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
                        if (O0 != null && O0.linked_community_id != 0) {
                            zm3Var.showDialog(new tq2(zm3Var, O0.linked_community_id));
                            return true;
                        }
                    }
                }
                return false;
            default:
                return super.d(j);
        }
    }

    @Override // qeb
    public final void e() {
        switch (this.S) {
            case 1:
                xi3 xi3Var = (xi3) this.T;
                ti3 ti3Var = xi3Var.g0;
                if (ti3Var != null) {
                    ti3Var.u(xi3Var);
                    break;
                }
                break;
        }
    }

    @Override // qeb
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                r92 r92Var = (r92) view;
                r92Var.L.getOrCreateStoryViewer().H(r92Var.getContext(), j, new ld1(this, (byte) 23));
                break;
            case 1:
                xi3 xi3Var = (xi3) view;
                ti3 ti3Var = xi3Var.g0;
                if (ti3Var != null) {
                    if (xi3Var.M0 == 0) {
                        ti3Var.k(xi3Var);
                        break;
                    } else {
                        ti3Var.r();
                        break;
                    }
                }
                break;
            case 2:
                ((sb9) view).b(j);
                break;
            default:
                y5f y5fVar = (y5f) view;
                e R = LaunchActivity.R();
                if (R != null) {
                    R.getOrCreateStoryViewer().getClass();
                    R.getOrCreateStoryViewer().H(y5fVar.getContext(), j, leb.a((kf9) y5fVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q92(sb9 sb9Var, wie wieVar) {
        super(wieVar, false);
        this.S = (byte) 2;
        this.T = sb9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q92(ViewGroup viewGroup, byte b) {
        super(null, false);
        this.S = b;
        this.T = viewGroup;
    }
}
