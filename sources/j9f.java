// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public abstract class j9f {
    public static vnc a(View view, xnc xncVar) {
        vnc vncVar = xncVar.b;
        if (vncVar != null) {
            return vncVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            pf6.i("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        vnc vncVar2 = (vnc) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (vncVar2 == null) {
            po4 po4Var = new po4(viewGroup.getContext());
            vnc vncVar3 = new vnc(po4Var);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, vncVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(po4Var, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(po4Var, new ViewGroup.LayoutParams(1, 1));
            }
            vncVar2 = vncVar3;
        }
        xncVar.b = vncVar2;
        return vncVar2;
    }
}
