// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class mc6 implements ok, re, wwa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wc6 b;

    public /* synthetic */ mc6(wc6 wc6Var, byte b) {
        this.a = b;
        this.b = wc6Var;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        this.b.i0(i);
    }

    @Override // wwa
    public final void m(int i) {
        byte b = this.a;
        wc6 wc6Var = this.b;
        switch (b) {
            case 2:
                if (i >= wc6Var.S.size()) {
                    wc6Var.x.setText("");
                    break;
                } else {
                    wc6Var.x.setText(fj6.s(wc6Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                wc6Var.J.clearFocus();
                wc6Var.R = true;
                ArrayList arrayList = wc6Var.U;
                int size = arrayList.size();
                rc6 rc6Var = wc6Var.J;
                if (i < size) {
                    rc6Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    rc6Var.setText("");
                }
                wc6Var.R = false;
                break;
        }
    }

    @Override // wwa
    public final void o() {
        byte b = this.a;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        wc6 wc6Var = this.b;
        wc6Var.W.a(wc6Var.e);
        wc6Var.finishFragment();
    }

    private final void a() {
    }

    private final void b() {
    }
}
