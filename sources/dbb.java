// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class dbb extends cbb {
    public final int w;
    public final /* synthetic */ sbb x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dbb(sbb sbbVar, Context context, int i, int i2, wg0 wg0Var) {
        super(context, i2, wg0Var, null);
        this.x = sbbVar;
        this.w = i;
    }

    @Override // cbb
    public final void b(ebb ebbVar) {
        int i;
        sbb sbbVar = this.x;
        i = ((e) sbbVar).classGuid;
        ebbVar.a(this.w, i, sbbVar.a.stats_dc, new eq1(sbbVar, this.r, (byte) 1));
    }

    @Override // cbb
    public final void c() {
        int i;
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
                sbb sbbVar = this.x;
                sbbVar.d0();
                String str = this.r.g + "_" + selectedDate;
                am1 am1Var = (am1) sbbVar.V.i(str);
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
                sbbVar.Z = rbbVar;
                sbbVar.T.getClass();
                rbbVar.a = RecyclerView.T(this);
                xg0Var.u0.d(true, false);
                int i2 = this.w;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_loadAsyncGraph, new hw8(this, str, rbbVar, (byte) 23), null, null, 0, sbbVar.a.stats_dc, 1, true);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i = ((e) sbbVar).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i);
            }
        }
    }

    @Override // cbb
    public final void f() {
        this.x.d0();
    }
}
