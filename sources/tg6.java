// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class tg6 extends ke9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gh6 b;

    public /* synthetic */ tg6(gh6 gh6Var, byte b) {
        this.a = b;
        this.b = gh6Var;
    }

    @Override // ke9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        gh6 gh6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && gh6Var.u0 && gh6Var.v0) {
                    pl.v1(gh6Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                boolean z = i != 0;
                gh6Var.N = z;
                if (!z && gh6Var.I != null) {
                    gh6Var.I = null;
                    break;
                }
                break;
        }
    }

    @Override // ke9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                gh6 gh6Var = this.b;
                gh6Var.N0(false);
                if (gh6Var.I != null) {
                    gh6Var.K += i2;
                    break;
                }
                break;
        }
    }
}
