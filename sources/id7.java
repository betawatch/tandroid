// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class id7 extends cbb {
    public final /* synthetic */ jd7 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id7(jd7 jd7Var, Context context, int i, wg0 wg0Var, yxb yxbVar) {
        super(context, i, wg0Var, yxbVar);
        this.w = jd7Var;
    }

    @Override // cbb
    public final void c() {
        int i;
        int i2;
        int i3;
        ld7 ld7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            xg0 xg0Var = this.b;
            if (xg0Var.u0.H) {
                long selectedDate = xg0Var.getSelectedDate();
                ebb ebbVar = this.r;
                if (this.s == 4) {
                    ebbVar.e = new zza(ebbVar.d, selectedDate);
                    g(false);
                    return;
                }
                if (ebbVar.g == null) {
                    return;
                }
                f();
                String str = this.r.g + "_" + selectedDate;
                am1 am1Var = (am1) ld7Var.w.i(str);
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
                rbb rbbVar = new rbb();
                ld7Var.x = rbbVar;
                ld7Var.f.getClass();
                rbbVar.a = RecyclerView.T(this);
                xg0Var.u0.d(true, false);
                i = ((e) ld7Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tL_loadAsyncGraph, new wc5(this, str, rbbVar, (byte) 15), null, null, 0, ld7Var.a.stats_dc, 1, true);
                i2 = ((e) ld7Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i3 = ((e) ld7Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i3);
            }
        }
    }

    @Override // cbb
    public final void f() {
        ld7 ld7Var = this.w.d;
        rbb rbbVar = ld7Var.x;
        if (rbbVar != null) {
            rbbVar.b = true;
        }
        int childCount = ld7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ld7Var.f.getChildAt(i);
            if (childAt instanceof cbb) {
                ((cbb) childAt).b.u0.d(false, true);
            }
        }
    }
}
