// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g52 extends FragmentContextView {
    public final /* synthetic */ FrameLayout a1;
    public final /* synthetic */ k52 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g52(k52 k52Var, Context context, e eVar, FrameLayout frameLayout, h8c h8cVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, h8cVar);
        this.b1 = k52Var;
        this.a1 = frameLayout2;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        this.b1.R.j(this.a1, i == 0, true);
    }
}
