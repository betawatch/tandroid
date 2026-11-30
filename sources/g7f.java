// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public abstract class g7f {
    public static slc a(View view, ulc ulcVar) {
        slc slcVar = ulcVar.b;
        if (slcVar != null) {
            return slcVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            wd6.i("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        slc slcVar2 = (slc) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (slcVar2 == null) {
            xm4 xm4Var = new xm4(viewGroup.getContext());
            slc slcVar3 = new slc(xm4Var);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, slcVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(xm4Var, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(xm4Var, new ViewGroup.LayoutParams(1, 1));
            }
            slcVar2 = slcVar3;
        }
        ulcVar.b = slcVar2;
        return slcVar2;
    }
}
