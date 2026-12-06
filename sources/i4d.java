// default package

import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class i4d extends d6 {
    public final /* synthetic */ WallpapersListActivity a;

    public i4d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override // d6
    public final void b(int i) {
        ata ataVar;
        ata ataVar2;
        WallpapersListActivity wallpapersListActivity = this.a;
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        if (i == -1) {
            ataVar = ((e) wallpapersListActivity).simpleActionBar;
            if (!ataVar.M()) {
                wallpapersListActivity.finishFragment();
                return;
            }
            longSparseArray.clear();
            ataVar2 = ((e) wallpapersListActivity).simpleActionBar;
            ataVar2.L();
            wallpapersListActivity.I0();
            return;
        }
        if (i != 4) {
            if (i == 3) {
                xl3 xl3Var = new xl3(xg4.j(3, "onlySelect", "dialogsType", true));
                xl3Var.E2 = new h4d(this);
                wallpapersListActivity.presentFragment(xl3Var);
                return;
            }
            return;
        }
        if (wallpapersListActivity.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
            String G = fg6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = G;
            wdVar.U = fg6.a0("DeleteChatBackgroundsAlert", null, 2131751512, new Object[0]);
            alertDialog$Builder.j(fg6.M0(2131751556, null), new h4d(this));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            wallpapersListActivity.showDialog(wdVar);
            TextView textView = (TextView) wdVar.f(-1);
            if (textView != null) {
                qwb.X(textView, svb.q7, null);
            }
        }
    }
}
