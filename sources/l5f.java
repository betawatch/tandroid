// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public abstract class l5f {
    public static kkc a(View view, mkc mkcVar) {
        kkc kkcVar = mkcVar.b;
        if (kkcVar != null) {
            return kkcVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            kr5.i("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        kkc kkcVar2 = (kkc) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (kkcVar2 == null) {
            sm4 sm4Var = new sm4(viewGroup.getContext());
            kkc kkcVar3 = new kkc(sm4Var);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, kkcVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(sm4Var, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(sm4Var, new ViewGroup.LayoutParams(1, 1));
            }
            kkcVar2 = kkcVar3;
        }
        mkcVar.b = kkcVar2;
        return kkcVar2;
    }
}
