// default package

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class otf extends c6 {
    public final /* synthetic */ WallpapersListActivity a;

    public otf(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // c6
    public final void b(int i) {
        mta mtaVar;
        mta mtaVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.i0;
        if (i == -1) {
            mtaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (!mtaVar.N()) {
                wallpapersListActivity.finishFragment();
                return;
            }
            longSparseArray.clear();
            mtaVar2 = ((e) wallpapersListActivity).simpleActionBar;
            mtaVar2.M();
            wallpapersListActivity.Q0();
            return;
        }
        if (i != 4) {
            if (i == 3) {
                zm3 zm3Var = new zm3(rh4.k(3, "onlySelect", "dialogsType", true));
                zm3Var.H2 = new ntf(this);
                wallpapersListActivity.presentFragment(zm3Var);
                return;
            }
            return;
        }
        if (wallpapersListActivity.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
            String G = ki6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = G;
            zeVar.X = ki6.a0("DeleteChatBackgroundsAlert", null, 2131751477, new Object[0]);
            alertDialog$Builder.j(ki6.M0(2131751521, null), new ntf(this));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            wallpapersListActivity.showDialog(zeVar);
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                cke.X(textView, aje.k7, null);
            }
        }
    }
}
