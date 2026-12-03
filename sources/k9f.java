// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public abstract class k9f {
    public static vnc a(View view, xnc xncVar) {
        vnc vncVar = xncVar.b;
        if (vncVar != null) {
            return vncVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            of6.i("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        vnc vncVar2 = (vnc) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (vncVar2 == null) {
            oo4 oo4Var = new oo4(viewGroup.getContext());
            vnc vncVar3 = new vnc(oo4Var);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, vncVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(oo4Var, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(oo4Var, new ViewGroup.LayoutParams(1, 1));
            }
            vncVar2 = vncVar3;
        }
        xncVar.b = vncVar2;
        return vncVar2;
    }
}
