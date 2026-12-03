// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class c32 extends FragmentContextView {
    public final /* synthetic */ FrameLayout X0;
    public final /* synthetic */ g32 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c32(g32 g32Var, Context context, e eVar, FrameLayout frameLayout, stb stbVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, stbVar);
        this.Y0 = g32Var;
        this.X0 = frameLayout2;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        this.Y0.O.j(this.X0, i == 0, true);
    }
}
