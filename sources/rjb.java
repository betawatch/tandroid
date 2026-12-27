// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class rjb extends qjb {
    public final int w;
    public final /* synthetic */ fkb x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rjb(fkb fkbVar, Context context, int i, int i2, fi0 fi0Var) {
        super(context, i2, fi0Var, null);
        this.x = fkbVar;
        this.w = i;
    }

    @Override // qjb
    public final void b(sjb sjbVar) {
        int i;
        fkb fkbVar = this.x;
        i = ((e) fkbVar).classGuid;
        sjbVar.a(this.w, i, fkbVar.a.stats_dc, new rr1(fkbVar, this.r, (byte) 1));
    }

    @Override // qjb
    public final void c() {
        int i;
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
                fkb fkbVar = this.x;
                fkbVar.k0();
                String str = this.r.g + "_" + selectedDate;
                nn1 nn1Var = (nn1) fkbVar.Y.j(str);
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
                fkbVar.c0 = jzVar;
                fkbVar.W.getClass();
                jzVar.a = RecyclerView.U(this);
                gi0Var.x0.d(true, false);
                int i2 = this.w;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(hgdVar, new l39(this, str, jzVar, (byte) 22), null, null, 0, fkbVar.a.stats_dc, 1, true);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i = ((e) fkbVar).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i);
            }
        }
    }

    @Override // qjb
    public final void f() {
        this.x.k0();
    }
}
