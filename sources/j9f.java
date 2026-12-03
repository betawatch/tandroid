// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public abstract class j9f {
    public static unc a(View view, wnc wncVar) {
        unc uncVar = wncVar.b;
        if (uncVar != null) {
            return uncVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            nf6.i("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        unc uncVar2 = (unc) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (uncVar2 == null) {
            no4 no4Var = new no4(viewGroup.getContext());
            unc uncVar3 = new unc(no4Var);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, uncVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(no4Var, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(no4Var, new ViewGroup.LayoutParams(1, 1));
            }
            uncVar2 = uncVar3;
        }
        wncVar.b = uncVar2;
        return uncVar2;
    }
}
