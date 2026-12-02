// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class fa7 extends g6b {
    public final /* synthetic */ ga7 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa7(ga7 ga7Var, Context context, int i, yf0 yf0Var, atb atbVar) {
        super(context, i, yf0Var, atbVar);
        this.w = ga7Var;
    }

    @Override // g6b
    public final void c() {
        int i;
        int i2;
        int i3;
        ia7 ia7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            zf0 zf0Var = this.b;
            if (zf0Var.u0.H) {
                long selectedDate = zf0Var.getSelectedDate();
                i6b i6bVar = this.r;
                if (this.s == 4) {
                    i6bVar.e = new hva(i6bVar.d, selectedDate);
                    g(false);
                    return;
                }
                if (i6bVar.g == null) {
                    return;
                }
                f();
                String str = this.r.g + "_" + selectedDate;
                cl1 cl1Var = (cl1) ia7Var.w.i(str);
                if (cl1Var != null) {
                    this.r.e = cl1Var;
                    g(false);
                    return;
                }
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
                tL_loadAsyncGraph.token = this.r.g;
                if (selectedDate != 0) {
                    tL_loadAsyncGraph.x = selectedDate;
                    tL_loadAsyncGraph.flags |= 1;
                }
                v6b v6bVar = new v6b();
                ia7Var.x = v6bVar;
                ia7Var.f.getClass();
                v6bVar.a = RecyclerView.S(this);
                zf0Var.u0.d(true, false);
                i = ((e) ia7Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tL_loadAsyncGraph, new k95(this, str, v6bVar, (byte) 15), null, null, 0, ia7Var.a.stats_dc, 1, true);
                i2 = ((e) ia7Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i3 = ((e) ia7Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i3);
            }
        }
    }

    @Override // g6b
    public final void f() {
        ia7 ia7Var = this.w.d;
        v6b v6bVar = ia7Var.x;
        if (v6bVar != null) {
            v6bVar.b = true;
        }
        int childCount = ia7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ia7Var.f.getChildAt(i);
            if (childAt instanceof g6b) {
                ((g6b) childAt).b.u0.d(false, true);
            }
        }
    }
}
