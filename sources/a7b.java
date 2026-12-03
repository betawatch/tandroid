// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public abstract class a7b extends z6b {
    public final int w;
    public final /* synthetic */ p7b x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7b(p7b p7bVar, Context context, int i, int i2, lg0 lg0Var) {
        super(context, i2, lg0Var, null);
        this.x = p7bVar;
        this.w = i;
    }

    @Override // z6b
    public final void b(b7b b7bVar) {
        int i;
        p7b p7bVar = this.x;
        i = ((e) p7bVar).classGuid;
        b7bVar.a(this.w, i, p7bVar.a.stats_dc, new wp1(p7bVar, this.r, (byte) 1));
    }

    @Override // z6b
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            mg0 mg0Var = this.b;
            if (mg0Var.u0.H) {
                long selectedDate = mg0Var.getSelectedDate();
                b7b b7bVar = this.r;
                if (this.s == 4) {
                    b7bVar.e = new awa(b7bVar.d, selectedDate);
                    g(false);
                    return;
                }
                if (b7bVar.g == null) {
                    return;
                }
                p7b p7bVar = this.x;
                p7bVar.c0();
                String str = this.r.g + "_" + selectedDate;
                pl1 pl1Var = (pl1) p7bVar.V.i(str);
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
                o7b o7bVar = new o7b();
                p7bVar.Z = o7bVar;
                p7bVar.T.getClass();
                o7bVar.a = RecyclerView.S(this);
                mg0Var.u0.d(true, false);
                int i2 = this.w;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_loadAsyncGraph, new ts8(this, str, o7bVar, (byte) 21), null, null, 0, p7bVar.a.stats_dc, 1, true);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i = ((e) p7bVar).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i);
            }
        }
    }

    @Override // z6b
    public final void f() {
        this.x.c0();
    }
}
