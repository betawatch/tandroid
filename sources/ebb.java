// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class ebb extends dbb {
    public final int w;
    public final /* synthetic */ tbb x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ebb(tbb tbbVar, Context context, int i, int i2, wg0 wg0Var) {
        super(context, i2, wg0Var, null);
        this.x = tbbVar;
        this.w = i;
    }

    @Override // dbb
    public final void b(fbb fbbVar) {
        int i;
        tbb tbbVar = this.x;
        i = ((e) tbbVar).classGuid;
        fbbVar.a(this.w, i, tbbVar.a.stats_dc, new eq1(tbbVar, this.r, (byte) 1));
    }

    @Override // dbb
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            xg0 xg0Var = this.b;
            if (xg0Var.u0.H) {
                long selectedDate = xg0Var.getSelectedDate();
                fbb fbbVar = this.r;
                if (this.s == 4) {
                    fbbVar.e = new a0b(fbbVar.d, selectedDate);
                    g(false);
                    return;
                }
                if (fbbVar.g == null) {
                    return;
                }
                tbb tbbVar = this.x;
                tbbVar.d0();
                String str = this.r.g + "_" + selectedDate;
                am1 am1Var = (am1) tbbVar.V.i(str);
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
                sbb sbbVar = new sbb();
                tbbVar.Z = sbbVar;
                tbbVar.T.getClass();
                sbbVar.a = RecyclerView.T(this);
                xg0Var.u0.d(true, false);
                int i2 = this.w;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_loadAsyncGraph, new iw8(this, str, sbbVar, (byte) 23), null, null, 0, tbbVar.a.stats_dc, 1, true);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i = ((e) tbbVar).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i);
            }
        }
    }

    @Override // dbb
    public final void f() {
        this.x.d0();
    }
}
