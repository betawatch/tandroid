// default package

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class e5d extends d6 {
    public final /* synthetic */ WallpapersListActivity a;

    public e5d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // d6
    public final void b(int i) {
        xta xtaVar;
        xta xtaVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        if (i == -1) {
            xtaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (!xtaVar.M()) {
                wallpapersListActivity.finishFragment();
                return;
            }
            longSparseArray.clear();
            xtaVar2 = ((e) wallpapersListActivity).simpleActionBar;
            xtaVar2.L();
            wallpapersListActivity.I0();
            return;
        }
        if (i != 4) {
            if (i == 3) {
                bm3 bm3Var = new bm3(bh4.j(3, "onlySelect", "dialogsType", true));
                bm3Var.E2 = new d5d(this);
                wallpapersListActivity.presentFragment(bm3Var);
                return;
            }
            return;
        }
        if (wallpapersListActivity.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
            String G = kh6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
            de deVar = alertDialog$Builder.a;
            deVar.S = G;
            deVar.U = kh6.a0("DeleteChatBackgroundsAlert", null, 2131751512, new Object[0]);
            alertDialog$Builder.j(kh6.M0(2131751556, null), new d5d(this));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            wallpapersListActivity.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                lxb.X(textView, nwb.q7, null);
            }
        }
    }
}
