// default package

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class m2d extends d6 {
    public final /* synthetic */ WallpapersListActivity a;

    public m2d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // d6
    public final void b(int i) {
        bra braVar;
        bra braVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        if (i == -1) {
            braVar = ((e) wallpapersListActivity).simpleActionBar;
            if (!braVar.M()) {
                wallpapersListActivity.finishFragment();
                return;
            }
            longSparseArray.clear();
            braVar2 = ((e) wallpapersListActivity).simpleActionBar;
            braVar2.L();
            wallpapersListActivity.I0();
            return;
        }
        if (i != 4) {
            if (i == 3) {
                sl3 sl3Var = new sl3(en4.j(3, "onlySelect", "dialogsType", true));
                sl3Var.E2 = new l2d(this);
                wallpapersListActivity.presentFragment(sl3Var);
                return;
            }
            return;
        }
        if (wallpapersListActivity.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
            String G = qf6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = G;
            qdVar.U = qf6.a0("DeleteChatBackgroundsAlert", null, 2131751511, new Object[0]);
            alertDialog$Builder.j(qf6.M0(2131751555, null), new l2d(this));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            wallpapersListActivity.showDialog(qdVar);
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, null);
            }
        }
    }
}
