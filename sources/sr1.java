// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sr1 extends FragmentContextView {
    public final /* synthetic */ byte a1;
    public final /* synthetic */ wu1 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr1(wu1 wu1Var, Context context, wu1 wu1Var2, wue wueVar, byte b) {
        super(context, wu1Var2, null, true, wueVar);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = wu1Var;
                super(context, wu1Var2, null, false, wueVar);
                break;
            default:
                this.b1 = wu1Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        wu1 wu1Var = this.b1;
        switch (b) {
            case 0:
                wu1Var.f1.j(wu1Var.t2, i == 0, true);
                break;
            default:
                wu1Var.f1.j(wu1Var.r2, i == 0, true);
                break;
        }
    }
}
