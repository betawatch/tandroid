// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi6 implements cl, we, l5b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aj6 b;

    public /* synthetic */ qi6(aj6 aj6Var, byte b) {
        this.a = b;
        this.b = aj6Var;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        this.b.h0(i);
    }

    @Override // l5b
    public final void j(int i) {
        byte b = this.a;
        aj6 aj6Var = this.b;
        switch (b) {
            case 2:
                if (i >= aj6Var.S.size()) {
                    aj6Var.x.setText("");
                    break;
                } else {
                    aj6Var.x.setText(uo6.s(aj6Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                aj6Var.J.clearFocus();
                aj6Var.R = true;
                ArrayList arrayList = aj6Var.U;
                int size = arrayList.size();
                vi6 vi6Var = aj6Var.J;
                if (i < size) {
                    vi6Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    vi6Var.setText("");
                }
                aj6Var.R = false;
                break;
        }
    }

    @Override // l5b
    public final void o() {
        byte b = this.a;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        aj6 aj6Var = this.b;
        aj6Var.W.a(aj6Var.e);
        aj6Var.finishFragment();
    }

    private final void a() {
    }

    private final void b() {
    }
}
