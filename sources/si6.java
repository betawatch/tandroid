// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si6 implements cl, we, k6b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cj6 b;

    public /* synthetic */ si6(cj6 cj6Var, byte b) {
        this.a = b;
        this.b = cj6Var;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        this.b.h0(i);
    }

    @Override // k6b
    public final void j(int i) {
        byte b = this.a;
        cj6 cj6Var = this.b;
        switch (b) {
            case 2:
                if (i >= cj6Var.S.size()) {
                    cj6Var.x.setText("");
                    break;
                } else {
                    cj6Var.x.setText(xo6.s(cj6Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                cj6Var.J.clearFocus();
                cj6Var.R = true;
                ArrayList arrayList = cj6Var.U;
                int size = arrayList.size();
                xi6 xi6Var = cj6Var.J;
                if (i < size) {
                    xi6Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    xi6Var.setText("");
                }
                cj6Var.R = false;
                break;
        }
    }

    @Override // k6b
    public final void o() {
        byte b = this.a;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        cj6 cj6Var = this.b;
        cj6Var.W.a(cj6Var.e);
        cj6Var.finishFragment();
    }

    private final void a() {
    }

    private final void b() {
    }
}
