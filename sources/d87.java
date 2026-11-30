// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class d87 extends u3b {
    public final /* synthetic */ e87 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d87(e87 e87Var, Context context, int i, of0 of0Var, kqb kqbVar) {
        super(context, i, of0Var, kqbVar);
        this.w = e87Var;
    }

    @Override // u3b
    public final void c() {
        int i;
        int i2;
        int i3;
        g87 g87Var = this.w.d;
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
                f();
                String str = this.r.g + "_" + selectedDate;
                qk1 qk1Var = (qk1) g87Var.w.f(str);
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
                g87Var.x = j4bVar;
                g87Var.f.getClass();
                j4bVar.a = RecyclerView.S(this);
                pf0Var.u0.d(true, false);
                i = ((e) g87Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tL_loadAsyncGraph, new j75(this, str, j4bVar, (byte) 15), null, null, 0, g87Var.a.stats_dc, 1, true);
                i2 = ((e) g87Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i3 = ((e) g87Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i3);
            }
        }
    }

    @Override // u3b
    public final void f() {
        g87 g87Var = this.w.d;
        j4b j4bVar = g87Var.x;
        if (j4bVar != null) {
            j4bVar.b = true;
        }
        int childCount = g87Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = g87Var.f.getChildAt(i);
            if (childAt instanceof u3b) {
                ((u3b) childAt).b.u0.d(false, true);
            }
        }
    }
}
