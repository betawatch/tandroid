// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dk7 extends pkb {
    public final /* synthetic */ ek7 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk7(ek7 ek7Var, Context context, int i, fi0 fi0Var, krd krdVar) {
        super(context, i, fi0Var, krdVar);
        this.w = ek7Var;
    }

    @Override // pkb
    public final void c() {
        int i;
        int i2;
        int i3;
        gk7 gk7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            gi0 gi0Var = this.b;
            if (gi0Var.x0.K) {
                long selectedDate = gi0Var.getSelectedDate();
                rkb rkbVar = this.r;
                if (this.s == 4) {
                    rkbVar.e = new m9b(rkbVar.d, selectedDate);
                    g(false);
                    return;
                }
                if (rkbVar.g == null) {
                    return;
                }
                f();
                String str = this.r.g + "_" + selectedDate;
                on1 on1Var = (on1) gk7Var.w.j(str);
                if (on1Var != null) {
                    this.r.e = on1Var;
                    g(false);
                    return;
                }
                rhd rhdVar = new rhd();
                rhdVar.token = this.r.g;
                if (selectedDate != 0) {
                    rhdVar.x = selectedDate;
                    rhdVar.flags |= 1;
                }
                jz jzVar = new jz();
                gk7Var.x = jzVar;
                gk7Var.f.getClass();
                jzVar.a = RecyclerView.U(this);
                gi0Var.x0.d(true, false);
                i = ((e) gk7Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i).sendRequest(rhdVar, new qi5(this, str, jzVar, (byte) 18), null, null, 0, gk7Var.a.stats_dc, 1, true);
                i2 = ((e) gk7Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i3 = ((e) gk7Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i3);
            }
        }
    }

    @Override // pkb
    public final void f() {
        gk7 gk7Var = this.w.d;
        jz jzVar = gk7Var.x;
        if (jzVar != null) {
            jzVar.b = true;
        }
        int childCount = gk7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = gk7Var.f.getChildAt(i);
            if (childAt instanceof pkb) {
                ((pkb) childAt).b.x0.d(false, true);
            }
        }
    }
}
