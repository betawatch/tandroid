// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class e52 extends FragmentContextView {
    public final /* synthetic */ FrameLayout a1;
    public final /* synthetic */ i52 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e52(i52 i52Var, Context context, e eVar, FrameLayout frameLayout, z6c z6cVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, z6cVar);
        this.b1 = i52Var;
        this.a1 = frameLayout2;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        this.b1.R.j(this.a1, i == 0, true);
    }
}
