// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class dfi {
    public static sqf a(View view, uqf uqfVar) {
        sqf sqfVar = uqfVar.b;
        if (sqfVar != null) {
            return sqfVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            ld6.l("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        sqf sqfVar2 = (sqf) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (sqfVar2 == null) {
            bd bdVar = new bd(viewGroup.getContext(), (byte) 11);
            sqf sqfVar3 = new sqf(bdVar);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, sqfVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(bdVar, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(bdVar, new ViewGroup.LayoutParams(1, 1));
            }
            sqfVar2 = sqfVar3;
        }
        uqfVar.b = sqfVar2;
        return sqfVar2;
    }
}
