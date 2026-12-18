// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class eya extends FragmentContextView {
    public final /* synthetic */ m0b a1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eya(m0b m0bVar, Context context, e eVar, m0b m0bVar2, f6c f6cVar) {
        super(context, eVar, m0bVar2, false, f6cVar);
        this.a1 = m0bVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        m0b m0bVar = this.a1;
        m0bVar.G0.j(m0bVar.H0, i == 0, true);
    }
}
