// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ki6 implements bl, ve, e5b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui6 b;

    public /* synthetic */ ki6(ui6 ui6Var, byte b) {
        this.a = b;
        this.b = ui6Var;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        this.b.i0(i);
    }

    @Override // e5b
    public final void m(int i) {
        byte b = this.a;
        ui6 ui6Var = this.b;
        switch (b) {
            case 2:
                if (i >= ui6Var.S.size()) {
                    ui6Var.x.setText("");
                    break;
                } else {
                    ui6Var.x.setText(oo6.s(ui6Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                ui6Var.J.clearFocus();
                ui6Var.R = true;
                ArrayList arrayList = ui6Var.U;
                int size = arrayList.size();
                pi6 pi6Var = ui6Var.J;
                if (i < size) {
                    pi6Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    pi6Var.setText("");
                }
                ui6Var.R = false;
                break;
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        ui6 ui6Var = this.b;
        ui6Var.W.a(ui6Var.e);
        ui6Var.finishFragment();
    }

    @Override // e5b
    public final void p() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void b() {
    }
}
