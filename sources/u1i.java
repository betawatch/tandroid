// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class u1i {
    public static sef a(View view, uef uefVar) {
        sef sefVar = uefVar.b;
        if (sefVar != null) {
            return sefVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            ji6.l("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        sef sefVar2 = (sef) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (sefVar2 == null) {
            zc zcVar = new zc(viewGroup.getContext(), (byte) 9);
            sef sefVar3 = new sef(zcVar);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, sefVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(zcVar, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(zcVar, new ViewGroup.LayoutParams(1, 1));
            }
            sefVar2 = sefVar3;
        }
        uefVar.b = sefVar2;
        return sefVar2;
    }
}
