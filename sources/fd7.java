// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fd7 extends zab {
    public final /* synthetic */ gd7 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd7(gd7 gd7Var, Context context, int i, wg0 wg0Var, rxb rxbVar) {
        super(context, i, wg0Var, rxbVar);
        this.w = gd7Var;
    }

    @Override // zab
    public final void c() {
        int i;
        int i2;
        int i3;
        id7 id7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            xg0 xg0Var = this.b;
            if (xg0Var.u0.H) {
                long selectedDate = xg0Var.getSelectedDate();
                bbb bbbVar = this.r;
                if (this.s == 4) {
                    bbbVar.e = new wza(bbbVar.d, selectedDate);
                    g(false);
                    return;
                }
                if (bbbVar.g == null) {
                    return;
                }
                f();
                String str = this.r.g + "_" + selectedDate;
                am1 am1Var = (am1) id7Var.w.i(str);
                if (am1Var != null) {
                    this.r.e = am1Var;
                    g(false);
                    return;
                }
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
                tL_loadAsyncGraph.token = this.r.g;
                if (selectedDate != 0) {
                    tL_loadAsyncGraph.x = selectedDate;
                    tL_loadAsyncGraph.flags |= 1;
                }
                obb obbVar = new obb();
                id7Var.x = obbVar;
                id7Var.f.getClass();
                obbVar.a = RecyclerView.T(this);
                xg0Var.u0.d(true, false);
                i = ((e) id7Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tL_loadAsyncGraph, new uc5(this, str, obbVar, (byte) 15), null, null, 0, id7Var.a.stats_dc, 1, true);
                i2 = ((e) id7Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i3 = ((e) id7Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i3);
            }
        }
    }

    @Override // zab
    public final void f() {
        id7 id7Var = this.w.d;
        obb obbVar = id7Var.x;
        if (obbVar != null) {
            obbVar.b = true;
        }
        int childCount = id7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = id7Var.f.getChildAt(i);
            if (childAt instanceof zab) {
                ((zab) childAt).b.u0.d(false, true);
            }
        }
    }
}
