// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class qkb extends pkb {
    public final int w;
    public final /* synthetic */ elb x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qkb(elb elbVar, Context context, int i, int i2, fi0 fi0Var) {
        super(context, i2, fi0Var, null);
        this.x = elbVar;
        this.w = i;
    }

    @Override // pkb
    public final void b(rkb rkbVar) {
        int i;
        elb elbVar = this.x;
        i = ((e) elbVar).classGuid;
        rkbVar.a(this.w, i, elbVar.a.stats_dc, new sr1(elbVar, this.r, (byte) 1));
    }

    @Override // pkb
    public final void c() {
        int i;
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
                elb elbVar = this.x;
                elbVar.k0();
                String str = this.r.g + "_" + selectedDate;
                on1 on1Var = (on1) elbVar.Y.j(str);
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
                elbVar.c0 = jzVar;
                elbVar.W.getClass();
                jzVar.a = RecyclerView.U(this);
                gi0Var.x0.d(true, false);
                int i2 = this.w;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(rhdVar, new ui8((Object) this, (Object) str, (Object) jzVar, (byte) 25), null, null, 0, elbVar.a.stats_dc, 1, true);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i = ((e) elbVar).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i);
            }
        }
    }

    @Override // pkb
    public final void f() {
        this.x.k0();
    }
}
