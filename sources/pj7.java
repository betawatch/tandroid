// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pj7 extends qjb {
    public final /* synthetic */ qj7 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj7(qj7 qj7Var, Context context, int i, fi0 fi0Var, bqd bqdVar) {
        super(context, i, fi0Var, bqdVar);
        this.w = qj7Var;
    }

    @Override // qjb
    public final void c() {
        int i;
        int i2;
        int i3;
        sj7 sj7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            gi0 gi0Var = this.b;
            if (gi0Var.x0.K) {
                long selectedDate = gi0Var.getSelectedDate();
                sjb sjbVar = this.r;
                if (this.s == 4) {
                    sjbVar.e = new n8b(sjbVar.d, selectedDate);
                    g(false);
                    return;
                }
                if (sjbVar.g == null) {
                    return;
                }
                f();
                String str = this.r.g + "_" + selectedDate;
                nn1 nn1Var = (nn1) sj7Var.w.j(str);
                if (nn1Var != null) {
                    this.r.e = nn1Var;
                    g(false);
                    return;
                }
                hgd hgdVar = new hgd();
                hgdVar.token = this.r.g;
                if (selectedDate != 0) {
                    hgdVar.x = selectedDate;
                    hgdVar.flags |= 1;
                }
                jz jzVar = new jz();
                sj7Var.x = jzVar;
                sj7Var.f.getClass();
                jzVar.a = RecyclerView.U(this);
                gi0Var.x0.d(true, false);
                i = ((e) sj7Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i).sendRequest(hgdVar, new oi5(this, str, jzVar, (byte) 15), null, null, 0, sj7Var.a.stats_dc, 1, true);
                i2 = ((e) sj7Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i3 = ((e) sj7Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i3);
            }
        }
    }

    @Override // qjb
    public final void f() {
        sj7 sj7Var = this.w.d;
        jz jzVar = sj7Var.x;
        if (jzVar != null) {
            jzVar.b = true;
        }
        int childCount = sj7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = sj7Var.f.getChildAt(i);
            if (childAt instanceof qjb) {
                ((qjb) childAt).b.x0.d(false, true);
            }
        }
    }
}
