// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public abstract class bef {
    public static gsc a(View view, isc iscVar) {
        gsc gscVar = iscVar.b;
        if (gscVar != null) {
            return gscVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            ji6.j("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        gsc gscVar2 = (gsc) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (gscVar2 == null) {
            ls1 ls1Var = new ls1(viewGroup.getContext());
            gsc gscVar3 = new gsc(ls1Var);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, gscVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(ls1Var, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(ls1Var, new ViewGroup.LayoutParams(1, 1));
            }
            gscVar2 = gscVar3;
        }
        iscVar.b = gscVar2;
        return gscVar2;
    }
}
