// default package

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p1f extends d6 {
    public final /* synthetic */ WallpapersListActivity a;

    public p1f(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // d6
    public final void b(int i) {
        o3b o3bVar;
        o3b o3bVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.i0;
        if (i == -1) {
            o3bVar = ((e) wallpapersListActivity).simpleActionBar;
            if (!o3bVar.M()) {
                wallpapersListActivity.finishFragment();
                return;
            }
            longSparseArray.clear();
            o3bVar2 = ((e) wallpapersListActivity).simpleActionBar;
            o3bVar2.L();
            wallpapersListActivity.Q0();
            return;
        }
        if (i != 4) {
            if (i == 3) {
                yp3 yp3Var = new yp3(jl4.k(3, "onlySelect", "dialogsType", true));
                yp3Var.H2 = new o1f(this);
                wallpapersListActivity.presentFragment(yp3Var);
                return;
            }
            return;
        }
        if (wallpapersListActivity.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
            String G = oo6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = G;
            dfVar.X = oo6.a0("DeleteChatBackgroundsAlert", null, 2131751477, new Object[0]);
            alertDialog$Builder.j(oo6.M0(2131751521, null), new o1f(this));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            wallpapersListActivity.showDialog(dfVar);
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                hrd.X(textView, fqd.k7, null);
            }
        }
    }
}
