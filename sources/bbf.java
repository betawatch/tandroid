// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public abstract class bbf {
    public static kpc a(View view, mpc mpcVar) {
        kpc kpcVar = mpcVar.b;
        if (kpcVar != null) {
            return kpcVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            zf6.i("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        kpc kpcVar2 = (kpc) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (kpcVar2 == null) {
            xo4 xo4Var = new xo4(viewGroup.getContext());
            kpc kpcVar3 = new kpc(xo4Var);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, kpcVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(xo4Var, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(xo4Var, new ViewGroup.LayoutParams(1, 1));
            }
            kpcVar2 = kpcVar3;
        }
        mpcVar.b = kpcVar2;
        return kpcVar2;
    }
}
