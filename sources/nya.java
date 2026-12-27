// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nya extends FragmentContextView {
    public final /* synthetic */ t0b a1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nya(t0b t0bVar, Context context, e eVar, t0b t0bVar2, bqd bqdVar) {
        super(context, eVar, t0bVar2, false, bqdVar);
        this.a1 = t0bVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        t0b t0bVar = this.a1;
        t0bVar.G0.j(t0bVar.H0, i == 0, true);
    }
}
