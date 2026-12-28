// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic6 implements ok, re, bva {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc6 b;

    public /* synthetic */ ic6(sc6 sc6Var, byte b) {
        this.a = b;
        this.b = sc6Var;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        this.b.i0(i);
    }

    @Override // bva
    public final void m(int i) {
        byte b = this.a;
        sc6 sc6Var = this.b;
        switch (b) {
            case 2:
                if (i >= sc6Var.S.size()) {
                    sc6Var.x.setText("");
                    break;
                } else {
                    sc6Var.x.setText(ki6.s(sc6Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                sc6Var.J.clearFocus();
                sc6Var.R = true;
                ArrayList arrayList = sc6Var.U;
                int size = arrayList.size();
                nc6 nc6Var = sc6Var.J;
                if (i < size) {
                    nc6Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    nc6Var.setText("");
                }
                sc6Var.R = false;
                break;
        }
    }

    @Override // bva
    public final void o() {
        byte b = this.a;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        sc6 sc6Var = this.b;
        sc6Var.W.a(sc6Var.e);
        sc6Var.finishFragment();
    }

    private final void a() {
    }

    private final void b() {
    }
}
