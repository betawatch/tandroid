// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pac extends ke9 {
    public final /* synthetic */ dbc a;

    public pac(dbc dbcVar) {
        this.a = dbcVar;
    }

    @Override // ke9
    public final void a(RecyclerView recyclerView, int i) {
        dbc dbcVar = this.a;
        oac oacVar = dbcVar.C1;
        if (i == 0) {
            dbcVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (dbcVar.B0(false) <= 0.0f || dbcVar.B0(false) >= pl.M(96.0f) || !oacVar.canScrollVertically(1) || !dbcVar.E0()) {
            return;
        }
        dbcVar.B1 = true;
        oacVar.A0(0, (int) dbcVar.B0(false), null);
    }

    @Override // ke9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        dbc dbcVar = this.a;
        dbcVar.b.invalidate();
        boolean canScrollVertically = dbcVar.C1.canScrollVertically(1);
        View view = dbcVar.G1;
        Boolean bool = dbcVar.M1;
        if (bool == null || bool.booleanValue() != canScrollVertically) {
            dbcVar.M1 = Boolean.valueOf(canScrollVertically);
            view.animate().cancel();
            xq8.t(view.animate().alpha(canScrollVertically ? 1.0f : 0.0f), j63.h, 320L);
        }
    }
}
