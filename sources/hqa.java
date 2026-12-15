// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hqa extends FragmentContextView {
    public final /* synthetic */ qsa X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hqa(qsa qsaVar, Context context, e eVar, qsa qsaVar2, yxb yxbVar) {
        super(context, eVar, qsaVar2, false, yxbVar);
        this.X0 = qsaVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        qsa qsaVar = this.X0;
        qsaVar.S0.j(qsaVar.T0, i == 0, true);
    }
}
