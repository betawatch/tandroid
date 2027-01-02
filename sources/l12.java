// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l12 extends FragmentContextView {
    public final /* synthetic */ FrameLayout a1;
    public final /* synthetic */ p12 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l12(p12 p12Var, Context context, e eVar, FrameLayout frameLayout, ave aveVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, aveVar);
        this.b1 = p12Var;
        this.a1 = frameLayout2;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        this.b1.R.j(this.a1, i == 0, true);
    }
}
