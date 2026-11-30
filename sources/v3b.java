// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class v3b extends u3b {
    public final int w;
    public final /* synthetic */ k4b x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3b(k4b k4bVar, Context context, int i, int i2, of0 of0Var) {
        super(context, i2, of0Var, null);
        this.x = k4bVar;
        this.w = i;
    }

    @Override // u3b
    public final void b(w3b w3bVar) {
        int i;
        k4b k4bVar = this.x;
        i = ((e) k4bVar).classGuid;
        w3bVar.a(this.w, i, k4bVar.a.stats_dc, new xo1(k4bVar, this.r, (byte) 1));
    }

    @Override // u3b
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            pf0 pf0Var = this.b;
            if (pf0Var.u0.H) {
                long selectedDate = pf0Var.getSelectedDate();
                w3b w3bVar = this.r;
                if (this.s == 4) {
                    w3bVar.e = new usa(w3bVar.d, selectedDate);
                    g(false);
                    return;
                }
                if (w3bVar.g == null) {
                    return;
                }
                k4b k4bVar = this.x;
                k4bVar.a0();
                String str = this.r.g + "_" + selectedDate;
                qk1 qk1Var = (qk1) k4bVar.V.f(str);
                if (qk1Var != null) {
                    this.r.e = qk1Var;
                    g(false);
                    return;
                }
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
                tL_loadAsyncGraph.token = this.r.g;
                if (selectedDate != 0) {
                    tL_loadAsyncGraph.x = selectedDate;
                    tL_loadAsyncGraph.flags |= 1;
                }
                j4b j4bVar = new j4b();
                k4bVar.Z = j4bVar;
                k4bVar.T.getClass();
                j4bVar.a = RecyclerView.S(this);
                pf0Var.u0.d(true, false);
                int i2 = this.w;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_loadAsyncGraph, new qp8(this, str, j4bVar, (byte) 21), null, null, 0, k4bVar.a.stats_dc, 1, true);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i = ((e) k4bVar).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i);
            }
        }
    }

    @Override // u3b
    public final void f() {
        this.x.a0();
    }
}
