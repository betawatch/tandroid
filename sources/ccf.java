// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public abstract class ccf {
    public static lqc a(View view, nqc nqcVar) {
        lqc lqcVar = nqcVar.b;
        if (lqcVar != null) {
            return lqcVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            jh6.j("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        lqc lqcVar2 = (lqc) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (lqcVar2 == null) {
            ep4 ep4Var = new ep4(viewGroup.getContext());
            lqc lqcVar3 = new lqc(ep4Var);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, lqcVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(ep4Var, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(ep4Var, new ViewGroup.LayoutParams(1, 1));
            }
            lqcVar2 = lqcVar3;
        }
        nqcVar.b = lqcVar2;
        return lqcVar2;
    }
}
