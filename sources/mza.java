// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mza extends FragmentContextView {
    public final /* synthetic */ s1b a1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mza(s1b s1bVar, Context context, e eVar, s1b s1bVar2, krd krdVar) {
        super(context, eVar, s1bVar2, false, krdVar);
        this.a1 = s1bVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        s1b s1bVar = this.a1;
        s1bVar.G0.j(s1bVar.H0, i == 0, true);
    }
}
