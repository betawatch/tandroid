// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class t72 extends a4b {
    public final /* synthetic */ byte S;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t72(u72 u72Var) {
        super(null, true);
        this.S = (byte) 0;
        this.T = u72Var;
    }

    @Override // a4b
    public final boolean c(jlb jlbVar, w8d w8dVar) {
        switch (this.S) {
            case 1:
                return (((jlbVar == null || jlbVar.linked_community_id == 0) && (w8dVar == null || w8dVar.linked_community_id == 0)) || ((fg3) this.T).R0) ? false : true;
            default:
                return super.c(jlbVar, w8dVar);
        }
    }

    @Override // a4b
    public final boolean d(long j) {
        switch (this.S) {
            case 1:
                fg3 fg3Var = (fg3) this.T;
                dk3 dk3Var = fg3Var.H4;
                if (dk3Var != null && !fg3Var.R0) {
                    int i = fg3Var.I0;
                    if (j > 0) {
                        w8d b2 = rd7.w1(i).b2(Long.valueOf(j));
                        if (b2 != null && b2.linked_community_id != 0) {
                            dk3Var.showDialog(new jo2(dk3Var, b2.linked_community_id));
                            return true;
                        }
                    } else {
                        jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
                        if (O0 != null && O0.linked_community_id != 0) {
                            dk3Var.showDialog(new jo2(dk3Var, O0.linked_community_id));
                            return true;
                        }
                    }
                }
                return false;
            default:
                return super.d(j);
        }
    }

    @Override // a4b
    public final void e() {
        switch (this.S) {
            case 1:
                fg3 fg3Var = (fg3) this.T;
                bg3 bg3Var = fg3Var.g0;
                if (bg3Var != null) {
                    bg3Var.u(fg3Var);
                    break;
                }
                break;
        }
    }

    @Override // a4b
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                u72 u72Var = (u72) view;
                u72Var.L.getOrCreateStoryViewer().H(u72Var.getContext(), j, new rc1(this, (byte) 23));
                break;
            case 1:
                fg3 fg3Var = (fg3) view;
                bg3 bg3Var = fg3Var.g0;
                if (bg3Var != null) {
                    if (fg3Var.M0 == 0) {
                        bg3Var.k(fg3Var);
                        break;
                    } else {
                        bg3Var.r();
                        break;
                    }
                }
                break;
            case 2:
                ((p49) view).b(j);
                break;
            default:
                vhf vhfVar = (vhf) view;
                e R = LaunchActivity.R();
                if (R != null) {
                    R.getOrCreateStoryViewer().getClass();
                    R.getOrCreateStoryViewer().H(vhfVar.getContext(), j, w3b.a((a89) vhfVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t72(p49 p49Var, ave aveVar) {
        super(aveVar, false);
        this.S = (byte) 2;
        this.T = p49Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t72(ViewGroup viewGroup, byte b) {
        super(null, false);
        this.S = b;
        this.T = viewGroup;
    }
}
