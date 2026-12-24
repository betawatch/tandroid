// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public abstract class ghf {
    public static nvc a(View view, pvc pvcVar) {
        nvc nvcVar = pvcVar.b;
        if (nvcVar != null) {
            return nvcVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            vi6.i("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        nvc nvcVar2 = (nvc) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (nvcVar2 == null) {
            es1 es1Var = new es1(viewGroup.getContext());
            nvc nvcVar3 = new nvc(es1Var);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, nvcVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(es1Var, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(es1Var, new ViewGroup.LayoutParams(1, 1));
            }
            nvcVar2 = nvcVar3;
        }
        pvcVar.b = nvcVar2;
        return nvcVar2;
    }
}
