// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class h32 extends FragmentContextView {
    public final /* synthetic */ FrameLayout X0;
    public final /* synthetic */ l32 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h32(l32 l32Var, Context context, e eVar, FrameLayout frameLayout, nvb nvbVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, nvbVar);
        this.Y0 = l32Var;
        this.X0 = frameLayout2;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        this.Y0.O.j(this.X0, i == 0, true);
    }
}
