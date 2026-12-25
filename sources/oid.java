// default package

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class oid extends d6 {
    public final /* synthetic */ WallpapersListActivity a;

    public oid(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // d6
    public final void b(int i) {
        v3b v3bVar;
        v3b v3bVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.i0;
        if (i == -1) {
            v3bVar = ((e) wallpapersListActivity).simpleActionBar;
            if (!v3bVar.N()) {
                wallpapersListActivity.finishFragment();
                return;
            }
            longSparseArray.clear();
            v3bVar2 = ((e) wallpapersListActivity).simpleActionBar;
            v3bVar2.M();
            wallpapersListActivity.Q0();
            return;
        }
        if (i != 4) {
            if (i == 3) {
                eq3 eq3Var = new eq3(pl4.k(3, "onlySelect", "dialogsType", true));
                eq3Var.H2 = new nid(this);
                wallpapersListActivity.presentFragment(eq3Var);
                return;
            }
            return;
        }
        if (wallpapersListActivity.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
            String G = uo6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
            ef efVar = alertDialog$Builder.a;
            efVar.V = G;
            efVar.X = uo6.a0("DeleteChatBackgroundsAlert", null, 2131751477, new Object[0]);
            alertDialog$Builder.j(uo6.M0(2131751521, null), new nid(this));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            wallpapersListActivity.showDialog(efVar);
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                f8c.X(textView, d7c.k7, null);
            }
        }
    }
}
