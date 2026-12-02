// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public abstract class k8f {
    public static anc a(View view, cnc cncVar) {
        anc ancVar = cncVar.b;
        if (ancVar != null) {
            return ancVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            te6.i("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        anc ancVar2 = (anc) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (ancVar2 == null) {
            un4 un4Var = new un4(viewGroup.getContext());
            anc ancVar3 = new anc(un4Var);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, ancVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(un4Var, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(un4Var, new ViewGroup.LayoutParams(1, 1));
            }
            ancVar2 = ancVar3;
        }
        cncVar.b = ancVar2;
        return ancVar2;
    }
}
