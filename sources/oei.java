// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class oei {
    public static tqf a(View view, vqf vqfVar) {
        tqf tqfVar = vqfVar.b;
        if (tqfVar != null) {
            return tqfVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            qf6.j("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        tqf tqfVar2 = (tqf) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (tqfVar2 == null) {
            bd bdVar = new bd(viewGroup.getContext(), (byte) 11);
            tqf tqfVar3 = new tqf(bdVar);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, tqfVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(bdVar, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(bdVar, new ViewGroup.LayoutParams(1, 1));
            }
            tqfVar2 = tqfVar3;
        }
        vqfVar.b = tqfVar2;
        return tqfVar2;
    }
}
