// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class m5i {
    public static pif a(View view, rif rifVar) {
        pif pifVar = rifVar.b;
        if (pifVar != null) {
            return pifVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            ej6.j("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        pif pifVar2 = (pif) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (pifVar2 == null) {
            zc zcVar = new zc(viewGroup.getContext(), (byte) 9);
            pif pifVar3 = new pif(zcVar);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, pifVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(zcVar, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(zcVar, new ViewGroup.LayoutParams(1, 1));
            }
            pifVar2 = pifVar3;
        }
        rifVar.b = pifVar2;
        return pifVar2;
    }
}
