// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public abstract class j8f {
    public static wmc a(View view, ymc ymcVar) {
        wmc wmcVar = ymcVar.b;
        if (wmcVar != null) {
            return wmcVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            ue6.j("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        wmc wmcVar2 = (wmc) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (wmcVar2 == null) {
            vn4 vn4Var = new vn4(viewGroup.getContext());
            wmc wmcVar3 = new wmc(vn4Var);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, wmcVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(vn4Var, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(vn4Var, new ViewGroup.LayoutParams(1, 1));
            }
            wmcVar2 = wmcVar3;
        }
        ymcVar.b = wmcVar2;
        return wmcVar2;
    }
}
