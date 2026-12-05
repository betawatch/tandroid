// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class n8b extends m8b {
    public final int w;
    public final /* synthetic */ c9b x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8b(c9b c9bVar, Context context, int i, int i2, mg0 mg0Var) {
        super(context, i2, mg0Var, null);
        this.x = c9bVar;
        this.w = i;
    }

    @Override // m8b
    public final void b(o8b o8bVar) {
        int i;
        c9b c9bVar = this.x;
        i = ((e) c9bVar).classGuid;
        o8bVar.a(this.w, i, c9bVar.a.stats_dc, new xp1(c9bVar, this.r, (byte) 1));
    }

    @Override // m8b
    public final void c() {
        int i;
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
                c9b c9bVar = this.x;
                c9bVar.c0();
                String str = this.r.g + "_" + selectedDate;
                pl1 pl1Var = (pl1) c9bVar.V.i(str);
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
                c9bVar.Z = b9bVar;
                c9bVar.T.getClass();
                b9bVar.a = RecyclerView.S(this);
                ng0Var.u0.d(true, false);
                int i2 = this.w;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_loadAsyncGraph, new du8(this, str, b9bVar, (byte) 22), null, null, 0, c9bVar.a.stats_dc, 1, true);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i = ((e) c9bVar).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i);
            }
        }
    }

    @Override // m8b
    public final void f() {
        this.x.c0();
    }
}
