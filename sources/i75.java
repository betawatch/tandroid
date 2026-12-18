// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class i75 extends pcb {
    public final /* synthetic */ byte D3 = 1;
    public final /* synthetic */ k01 E3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i75(u75 u75Var, Context context, int i, long j, f6c f6cVar) {
        super(context, i, j, f6cVar, null);
        this.E3 = u75Var;
    }

    @Override // jz0
    public final int I() {
        switch (this.D3) {
            case 1:
                return ((pcb) this.E3).I();
            default:
                return super.I();
        }
    }

    @Override // pcb, jz0, uh0
    public final d51 j() {
        switch (this.D3) {
            case 0:
                u75 u75Var = (u75) this.E3;
                return new d51(u75Var.c, u75Var.K0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i75(pcb pcbVar, Context context, int i, long j, f6c f6cVar, View view) {
        super(context, i, j, f6cVar, view);
        this.E3 = pcbVar;
    }
}
