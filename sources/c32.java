// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class c32 extends FragmentContextView {
    public final /* synthetic */ FrameLayout a1;
    public final /* synthetic */ g32 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c32(g32 g32Var, Context context, e eVar, FrameLayout frameLayout, ule uleVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, uleVar);
        this.b1 = g32Var;
        this.a1 = frameLayout2;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        this.b1.R.j(this.a1, i == 0, true);
    }
}
