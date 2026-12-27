// default package

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class e3f extends d6 {
    public final /* synthetic */ WallpapersListActivity a;

    public e3f(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // d6
    public final void b(int i) {
        n4b n4bVar;
        n4b n4bVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.i0;
        if (i == -1) {
            n4bVar = ((e) wallpapersListActivity).simpleActionBar;
            if (!n4bVar.M()) {
                wallpapersListActivity.finishFragment();
                return;
            }
            longSparseArray.clear();
            n4bVar2 = ((e) wallpapersListActivity).simpleActionBar;
            n4bVar2.L();
            wallpapersListActivity.Q0();
            return;
        }
        if (i != 4) {
            if (i == 3) {
                zp3 zp3Var = new zp3(kl4.k(3, "onlySelect", "dialogsType", true));
                zp3Var.H2 = new d3f(this);
                wallpapersListActivity.presentFragment(zp3Var);
                return;
            }
            return;
        }
        if (wallpapersListActivity.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
            String G = qo6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = G;
            dfVar.X = qo6.a0("DeleteChatBackgroundsAlert", null, 2131751477, new Object[0]);
            alertDialog$Builder.j(qo6.M0(2131751521, null), new d3f(this));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            wallpapersListActivity.showDialog(dfVar);
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                qsd.X(textView, ord.k7, null);
            }
        }
    }
}
