// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ba7 extends f4b {
    public final /* synthetic */ st w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba7(st stVar, Context context, int i, gh0 gh0Var, wue wueVar) {
        super(context, i, gh0Var, wueVar);
        this.w = stVar;
    }

    @Override // f4b
    public final void c() {
        int i;
        int i2;
        int i3;
        da7 da7Var = (da7) this.w.e;
        if (this.r.c <= 0) {
            performClick();
            hh0 hh0Var = this.b;
            if (hh0Var.x0.K) {
                long selectedDate = hh0Var.getSelectedDate();
                g4b g4bVar = this.r;
                if (this.s == 4) {
                    g4bVar.e = new nta(g4bVar.d, selectedDate);
                    g(false);
                    return;
                }
                if (g4bVar.g == null) {
                    return;
                }
                f();
                String str = this.r.g + "_" + selectedDate;
                ll1 ll1Var = (ll1) da7Var.w.j(str);
                if (ll1Var != null) {
                    this.r.e = ll1Var;
                    g(false);
                    return;
                }
                nle nleVar = new nle();
                nleVar.token = this.r.g;
                if (selectedDate != 0) {
                    nleVar.x = selectedDate;
                    nleVar.flags |= 1;
                }
                qy qyVar = new qy();
                da7Var.x = qyVar;
                da7Var.f.getClass();
                qyVar.a = RecyclerView.U(this);
                hh0Var.x0.d(true, false);
                i = ((e) da7Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i).sendRequest(nleVar, new ub5(this, str, qyVar, (byte) 18), null, null, 0, da7Var.a.stats_dc, 1, true);
                i2 = ((e) da7Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i3 = ((e) da7Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i3);
            }
        }
    }

    @Override // f4b
    public final void f() {
        da7 da7Var = (da7) this.w.e;
        qy qyVar = da7Var.x;
        if (qyVar != null) {
            qyVar.b = true;
        }
        int childCount = da7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = da7Var.f.getChildAt(i);
            if (childAt instanceof f4b) {
                ((f4b) childAt).b.x0.d(false, true);
            }
        }
    }
}
