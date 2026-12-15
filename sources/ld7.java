// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ld7 extends fbb {
    public final /* synthetic */ md7 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld7(md7 md7Var, Context context, int i, wg0 wg0Var, cyb cybVar) {
        super(context, i, wg0Var, cybVar);
        this.w = md7Var;
    }

    @Override // fbb
    public final void c() {
        int i;
        int i2;
        int i3;
        od7 od7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            xg0 xg0Var = this.b;
            if (xg0Var.u0.H) {
                long selectedDate = xg0Var.getSelectedDate();
                hbb hbbVar = this.r;
                if (this.s == 4) {
                    hbbVar.e = new c0b(hbbVar.d, selectedDate);
                    g(false);
                    return;
                }
                if (hbbVar.g == null) {
                    return;
                }
                f();
                String str = this.r.g + "_" + selectedDate;
                am1 am1Var = (am1) od7Var.w.i(str);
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
                ubb ubbVar = new ubb();
                od7Var.x = ubbVar;
                od7Var.f.getClass();
                ubbVar.a = RecyclerView.T(this);
                xg0Var.u0.d(true, false);
                i = ((e) od7Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tL_loadAsyncGraph, new zc5(this, str, ubbVar, (byte) 15), null, null, 0, od7Var.a.stats_dc, 1, true);
                i2 = ((e) od7Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i3 = ((e) od7Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i3);
            }
        }
    }

    @Override // fbb
    public final void f() {
        od7 od7Var = this.w.d;
        ubb ubbVar = od7Var.x;
        if (ubbVar != null) {
            ubbVar.b = true;
        }
        int childCount = od7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = od7Var.f.getChildAt(i);
            if (childAt instanceof fbb) {
                ((fbb) childAt).b.u0.d(false, true);
            }
        }
    }
}
