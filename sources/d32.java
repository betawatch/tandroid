// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class d32 extends FragmentContextView {
    public final /* synthetic */ FrameLayout X0;
    public final /* synthetic */ h32 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d32(h32 h32Var, Context context, e eVar, FrameLayout frameLayout, stb stbVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, stbVar);
        this.Y0 = h32Var;
        this.X0 = frameLayout2;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        this.Y0.O.j(this.X0, i == 0, true);
    }
}
