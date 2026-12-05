// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kb7 extends m8b {
    public final /* synthetic */ lb7 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb7(lb7 lb7Var, Context context, int i, mg0 mg0Var, hvb hvbVar) {
        super(context, i, mg0Var, hvbVar);
        this.w = lb7Var;
    }

    @Override // m8b
    public final void c() {
        int i;
        int i2;
        int i3;
        nb7 nb7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            ng0 ng0Var = this.b;
            if (ng0Var.u0.H) {
                long selectedDate = ng0Var.getSelectedDate();
                o8b o8bVar = this.r;
                if (this.s == 4) {
                    o8bVar.e = new nxa(o8bVar.d, selectedDate);
                    g(false);
                    return;
                }
                if (o8bVar.g == null) {
                    return;
                }
                f();
                String str = this.r.g + "_" + selectedDate;
                pl1 pl1Var = (pl1) nb7Var.w.i(str);
                if (pl1Var != null) {
                    this.r.e = pl1Var;
                    g(false);
                    return;
                }
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
                tL_loadAsyncGraph.token = this.r.g;
                if (selectedDate != 0) {
                    tL_loadAsyncGraph.x = selectedDate;
                    tL_loadAsyncGraph.flags |= 1;
                }
                b9b b9bVar = new b9b();
                nb7Var.x = b9bVar;
                nb7Var.f.getClass();
                b9bVar.a = RecyclerView.S(this);
                ng0Var.u0.d(true, false);
                i = ((e) nb7Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tL_loadAsyncGraph, new oa5(this, str, b9bVar, (byte) 15), null, null, 0, nb7Var.a.stats_dc, 1, true);
                i2 = ((e) nb7Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i3 = ((e) nb7Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i3);
            }
        }
    }

    @Override // m8b
    public final void f() {
        nb7 nb7Var = this.w.d;
        b9b b9bVar = nb7Var.x;
        if (b9bVar != null) {
            b9bVar.b = true;
        }
        int childCount = nb7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = nb7Var.f.getChildAt(i);
            if (childAt instanceof m8b) {
                ((m8b) childAt).b.u0.d(false, true);
            }
        }
    }
}
