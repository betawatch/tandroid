// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_stats_loadAsyncGraph;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class me7 extends zcb {
    public final /* synthetic */ ne7 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me7(ne7 ne7Var, Context context, int i, wg0 wg0Var, k0c k0cVar) {
        super(context, i, wg0Var, k0cVar);
        this.w = ne7Var;
    }

    @Override // zcb
    public final void c() {
        int i;
        int i2;
        int i3;
        pe7 pe7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            xg0 xg0Var = this.b;
            if (xg0Var.u0.H) {
                long selectedDate = xg0Var.getSelectedDate();
                bdb bdbVar = this.r;
                if (this.s == 4) {
                    bdbVar.e = new y1b(bdbVar.d, selectedDate);
                    g(false);
                    return;
                }
                if (bdbVar.g == null) {
                    return;
                }
                f();
                String str = this.r.g + "_" + selectedDate;
                xl1 xl1Var = (xl1) pe7Var.w.i(str);
                if (xl1Var != null) {
                    this.r.e = xl1Var;
                    g(false);
                    return;
                }
                TLMethod_stats_loadAsyncGraph tLMethod_stats_loadAsyncGraph = new TLMethod_stats_loadAsyncGraph();
                tLMethod_stats_loadAsyncGraph.token = this.r.g;
                if (selectedDate != 0) {
                    tLMethod_stats_loadAsyncGraph.x = selectedDate;
                    tLMethod_stats_loadAsyncGraph.flags |= 1;
                }
                odb odbVar = new odb();
                pe7Var.x = odbVar;
                pe7Var.f.getClass();
                odbVar.a = RecyclerView.U(this);
                xg0Var.u0.d(true, false);
                i = ((e) pe7Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tLMethod_stats_loadAsyncGraph, new jd5(this, str, odbVar, (byte) 18), null, null, 0, pe7Var.a.stats_dc, 1, true);
                i2 = ((e) pe7Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i3 = ((e) pe7Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i3);
            }
        }
    }

    @Override // zcb
    public final void f() {
        pe7 pe7Var = this.w.d;
        odb odbVar = pe7Var.x;
        if (odbVar != null) {
            odbVar.b = true;
        }
        int childCount = pe7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = pe7Var.f.getChildAt(i);
            if (childAt instanceof zcb) {
                ((zcb) childAt).b.u0.d(false, true);
            }
        }
    }
}
