// default package

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class iad extends d6 {
    public final /* synthetic */ WallpapersListActivity a;

    public iad(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // d6
    public final void b(int i) {
        dxa dxaVar;
        dxa dxaVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        if (i == -1) {
            dxaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (!dxaVar.L()) {
                wallpapersListActivity.finishFragment();
                return;
            }
            longSparseArray.clear();
            dxaVar2 = ((e) wallpapersListActivity).simpleActionBar;
            dxaVar2.K();
            wallpapersListActivity.J0();
            return;
        }
        if (i != 4) {
            if (i == 3) {
                om3 om3Var = new om3(ho4.j(3, "onlySelect", "dialogsType", true));
                om3Var.E2 = new had(this);
                wallpapersListActivity.presentFragment(om3Var);
                return;
            }
            return;
        }
        if (wallpapersListActivity.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
            String G = wi6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
            de deVar = alertDialog$Builder.a;
            deVar.S = G;
            deVar.U = wi6.a0("DeleteChatBackgroundsAlert", null, 2131751510, new Object[0]);
            alertDialog$Builder.j(wi6.M0(2131751554, null), new had(this));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            wallpapersListActivity.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                r1c.X(textView, p0c.k7, null);
            }
        }
    }
}
