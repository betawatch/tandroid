// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sa1 extends FragmentContextView {
    public final /* synthetic */ byte a1;
    public final /* synthetic */ ax7 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa1(xxe xxeVar, Context context, xxe xxeVar2) {
        super(context, xxeVar2, null, false, null);
        this.a1 = (byte) 2;
        this.b1 = xxeVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        ax7 ax7Var = this.b1;
        switch (b) {
            case 0:
                ab1 ab1Var = (ab1) ax7Var;
                ab1Var.L.j(ab1Var.M, i == 0, true);
                break;
            case 1:
                nsa nsaVar = (nsa) ax7Var;
                nsaVar.G0.j(nsaVar.H0, i == 0, true);
                break;
            default:
                xxe xxeVar = (xxe) ax7Var;
                xxeVar.Y0.j(xxeVar.J0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sa1(ax7 ax7Var, Context context, e eVar, FrameLayout frameLayout, ule uleVar, byte b) {
        super(context, eVar, frameLayout, false, uleVar);
        this.a1 = b;
        this.b1 = ax7Var;
    }
}
