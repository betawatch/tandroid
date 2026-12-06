// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public abstract class hbf {
    public static rpc a(View view, tpc tpcVar) {
        rpc rpcVar = tpcVar.b;
        if (rpcVar != null) {
            return rpcVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            eg6.i("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        rpc rpcVar2 = (rpc) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (rpcVar2 == null) {
            yo4 yo4Var = new yo4(viewGroup.getContext());
            rpc rpcVar3 = new rpc(yo4Var);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, rpcVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(yo4Var, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(yo4Var, new ViewGroup.LayoutParams(1, 1));
            }
            rpcVar2 = rpcVar3;
        }
        tpcVar.b = rpcVar2;
        return rpcVar2;
    }
}
