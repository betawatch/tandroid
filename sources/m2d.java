// default package

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
            if (!braVar.N()) {
                wallpapersListActivity.finishFragment();
                return;
            }
            longSparseArray.clear();
            braVar2 = ((e) wallpapersListActivity).simpleActionBar;
            braVar2.M();
            wallpapersListActivity.I0();
            return;
        }
        if (i != 4) {
            if (i == 3) {
                rl3 rl3Var = new rl3(jg4.j(3, "onlySelect", "dialogsType", true));
                rl3Var.E2 = new l2d(this);
                wallpapersListActivity.presentFragment(rl3Var);
                return;
            }
            return;
        }
        if (wallpapersListActivity.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
            String G = pf6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = G;
            pdVar.U = pf6.a0("DeleteChatBackgroundsAlert", null, 2131751511, new Object[0]);
            alertDialog$Builder.j(pf6.M0(2131751555, null), new l2d(this));
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
            wallpapersListActivity.showDialog(pdVar);
            TextView textView = (TextView) pdVar.c(-1);
            if (textView != null) {
                vub.X(textView, xtb.q7, null);
            }
        }
    }
}
