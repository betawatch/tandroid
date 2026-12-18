// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class j42 extends FragmentContextView {
    public final /* synthetic */ FrameLayout a1;
    public final /* synthetic */ n42 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j42(n42 n42Var, Context context, e eVar, FrameLayout frameLayout, f6c f6cVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, f6cVar);
        this.b1 = n42Var;
        this.a1 = frameLayout2;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        this.b1.R.j(this.a1, i == 0, true);
    }
}
