// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi6 implements bl, ve, d6b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi6 b;

    public /* synthetic */ mi6(wi6 wi6Var, byte b) {
        this.a = b;
        this.b = wi6Var;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        this.b.i0(i);
    }

    @Override // d6b
    public final void m(int i) {
        byte b = this.a;
        wi6 wi6Var = this.b;
        switch (b) {
            case 2:
                if (i >= wi6Var.S.size()) {
                    wi6Var.x.setText("");
                    break;
                } else {
                    wi6Var.x.setText(qo6.s(wi6Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                wi6Var.J.clearFocus();
                wi6Var.R = true;
                ArrayList arrayList = wi6Var.U;
                int size = arrayList.size();
                ri6 ri6Var = wi6Var.J;
                if (i < size) {
                    ri6Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    ri6Var.setText("");
                }
                wi6Var.R = false;
                break;
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        wi6 wi6Var = this.b;
        wi6Var.W.a(wi6Var.e);
        wi6Var.finishFragment();
    }

    @Override // d6b
    public final void p() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void b() {
    }
}
