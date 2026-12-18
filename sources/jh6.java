// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh6 implements ck, wd, n4b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ th6 b;

    public /* synthetic */ jh6(th6 th6Var, byte b) {
        this.a = b;
        this.b = th6Var;
    }

    @Override // ck
    public final void B(int i, int i2, boolean z) {
        this.b.h0(i);
    }

    @Override // n4b
    public final void n(int i) {
        byte b = this.a;
        th6 th6Var = this.b;
        switch (b) {
            case 2:
                if (i >= th6Var.S.size()) {
                    th6Var.x.setText("");
                    break;
                } else {
                    th6Var.x.setText(on6.s(th6Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                th6Var.J.clearFocus();
                th6Var.R = true;
                ArrayList arrayList = th6Var.U;
                int size = arrayList.size();
                oh6 oh6Var = th6Var.J;
                if (i < size) {
                    oh6Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    oh6Var.setText("");
                }
                th6Var.R = false;
                break;
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        th6 th6Var = this.b;
        th6Var.W.a(th6Var.e);
        th6Var.finishFragment();
    }

    @Override // n4b
    public final void q() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void b() {
    }
}
