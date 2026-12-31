// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ea1 extends FragmentContextView {
    public final /* synthetic */ byte a1;
    public final /* synthetic */ ss7 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea1(l6f l6fVar, Context context, l6f l6fVar2) {
        super(context, l6fVar2, null, false, null);
        this.a1 = (byte) 2;
        this.b1 = l6fVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        ss7 ss7Var = this.b1;
        switch (b) {
            case 0:
                la1 la1Var = (la1) ss7Var;
                la1Var.L.j(la1Var.M, i == 0, true);
                break;
            case 1:
                tla tlaVar = (tla) ss7Var;
                tlaVar.G0.j(tlaVar.H0, i == 0, true);
                break;
            default:
                l6f l6fVar = (l6f) ss7Var;
                l6fVar.Y0.j(l6fVar.J0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ea1(ss7 ss7Var, Context context, e eVar, FrameLayout frameLayout, wue wueVar, byte b) {
        super(context, eVar, frameLayout, false, wueVar);
        this.a1 = b;
        this.b1 = ss7Var;
    }
}
