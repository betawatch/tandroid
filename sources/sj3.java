// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sj3 extends FragmentContextView {
    public final /* synthetic */ byte a1;
    public final /* synthetic */ jl3 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj3(jl3 jl3Var, Context context, jl3 jl3Var2, byte b) {
        super(context, jl3Var2, true);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = jl3Var;
                super(context, jl3Var2, false);
                break;
            default:
                this.b1 = jl3Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        jl3 jl3Var = this.b1;
        switch (b) {
            case 0:
                jl3Var.O1.j(jl3Var.L1, i == 0, true);
                break;
            default:
                jl3Var.O1.j(jl3Var.N1, i == 0, true);
                break;
        }
    }
}
