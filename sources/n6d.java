// default package

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class n6d extends d6 {
    public final /* synthetic */ WallpapersListActivity a;

    public n6d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // d6
    public final void b(int i) {
        yua yuaVar;
        yua yuaVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        if (i == -1) {
            yuaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (!yuaVar.M()) {
                wallpapersListActivity.finishFragment();
                return;
            }
            longSparseArray.clear();
            yuaVar2 = ((e) wallpapersListActivity).simpleActionBar;
            yuaVar2.L();
            wallpapersListActivity.J0();
            return;
        }
        if (i != 4) {
            if (i == 3) {
                nm3 nm3Var = new nm3(go4.j(3, "onlySelect", "dialogsType", true));
                nm3Var.E2 = new m6d(this);
                wallpapersListActivity.presentFragment(nm3Var);
                return;
            }
            return;
        }
        if (wallpapersListActivity.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
            String G = fi6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
            de deVar = alertDialog$Builder.a;
            deVar.S = G;
            deVar.U = fi6.a0("DeleteChatBackgroundsAlert", null, 2131751513, new Object[0]);
            alertDialog$Builder.j(fi6.M0(2131751557, null), new m6d(this));
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
            wallpapersListActivity.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                xyb.X(textView, vxb.k7, null);
            }
        }
    }
}
