// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class b4b extends a4b {
    public final int w;
    public final /* synthetic */ q4b x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4b(q4b q4bVar, Context context, int i, int i2, og0 og0Var) {
        super(context, i2, og0Var, null);
        this.x = q4bVar;
        this.w = i;
    }

    @Override // a4b
    public final void b(c4b c4bVar) {
        int i;
        q4b q4bVar = this.x;
        i = ((e) q4bVar).classGuid;
        c4bVar.a(this.w, i, q4bVar.a.stats_dc, new vp1(q4bVar, this.r, (byte) 1));
    }

    @Override // a4b
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            pg0 pg0Var = this.b;
            if (pg0Var.u0.H) {
                long selectedDate = pg0Var.getSelectedDate();
                c4b c4bVar = this.r;
                if (this.s == 4) {
                    c4bVar.e = new dta(c4bVar.d, selectedDate);
                    g(false);
                    return;
                }
                if (c4bVar.g == null) {
                    return;
                }
                q4b q4bVar = this.x;
                q4bVar.c0();
                String str = this.r.g + "_" + selectedDate;
                ol1 ol1Var = (ol1) q4bVar.V.f(str);
                if (ol1Var != null) {
                    this.r.e = ol1Var;
                    g(false);
                    return;
                }
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
                tL_loadAsyncGraph.token = this.r.g;
                if (selectedDate != 0) {
                    tL_loadAsyncGraph.x = selectedDate;
                    tL_loadAsyncGraph.flags |= 1;
                }
                p4b p4bVar = new p4b();
                q4bVar.Z = p4bVar;
                q4bVar.T.getClass();
                p4bVar.a = RecyclerView.S(this);
                pg0Var.u0.d(true, false);
                int i2 = this.w;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_loadAsyncGraph, new dq8((Object) this, (Object) str, (Object) p4bVar, (byte) 20), null, null, 0, q4bVar.a.stats_dc, 1, true);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i = ((e) q4bVar).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i);
            }
        }
    }

    @Override // a4b
    public final void f() {
        this.x.c0();
    }
}
