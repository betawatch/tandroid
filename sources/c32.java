// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
