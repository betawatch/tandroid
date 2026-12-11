// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public abstract class ubf {
    public static bqc a(View view, dqc dqcVar) {
        bqc bqcVar = dqcVar.b;
        if (bqcVar != null) {
            return bqcVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            ih6.i("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        bqc bqcVar2 = (bqc) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (bqcVar2 == null) {
            cp4 cp4Var = new cp4(viewGroup.getContext());
            bqc bqcVar3 = new bqc(cp4Var);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, bqcVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(cp4Var, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(cp4Var, new ViewGroup.LayoutParams(1, 1));
            }
            bqcVar2 = bqcVar3;
        }
        dqcVar.b = bqcVar2;
        return bqcVar2;
    }
}
