// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public abstract class ndf {
    public static urc a(View view, wrc wrcVar) {
        urc urcVar = wrcVar.b;
        if (urcVar != null) {
            return urcVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            ei6.j("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        urc urcVar2 = (urc) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (urcVar2 == null) {
            ls1 ls1Var = new ls1(viewGroup.getContext());
            urc urcVar3 = new urc(ls1Var);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, urcVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(ls1Var, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(ls1Var, new ViewGroup.LayoutParams(1, 1));
            }
            urcVar2 = urcVar3;
        }
        wrcVar.b = urcVar2;
        return urcVar2;
    }
}
