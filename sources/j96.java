// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class j96 implements oj, md, rsa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t96 b;

    public /* synthetic */ j96(t96 t96Var, byte b) {
        this.a = b;
        this.b = t96Var;
    }

    @Override // rsa
    public final void k(int i) {
        byte b = this.a;
        t96 t96Var = this.b;
        switch (b) {
            case 2:
                if (i >= t96Var.P.size()) {
                    t96Var.x.setText("");
                    break;
                } else {
                    t96Var.x.setText(pf6.s(t96Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                t96Var.G.clearFocus();
                t96Var.O = true;
                ArrayList arrayList = t96Var.R;
                int size = arrayList.size();
                o96 o96Var = t96Var.G;
                if (i < size) {
                    o96Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    o96Var.setText("");
                }
                t96Var.O = false;
                break;
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        t96 t96Var = this.b;
        t96Var.T.a(t96Var.e);
        t96Var.finishFragment();
    }

    @Override // rsa
    public final void p() {
        byte b = this.a;
    }

    @Override // oj
    public final void y(int i, int i2, boolean z) {
        this.b.a0(i);
    }

    private final void a() {
    }

    private final void b() {
    }
}
