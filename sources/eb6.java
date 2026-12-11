// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class eb6 implements ak, ud, dva {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob6 b;

    public /* synthetic */ eb6(ob6 ob6Var, byte b) {
        this.a = b;
        this.b = ob6Var;
    }

    @Override // dva
    public final void k(int i) {
        byte b = this.a;
        ob6 ob6Var = this.b;
        switch (b) {
            case 2:
                if (i >= ob6Var.P.size()) {
                    ob6Var.x.setText("");
                    break;
                } else {
                    ob6Var.x.setText(jh6.s(ob6Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                ob6Var.G.clearFocus();
                ob6Var.O = true;
                ArrayList arrayList = ob6Var.R;
                int size = arrayList.size();
                jb6 jb6Var = ob6Var.G;
                if (i < size) {
                    jb6Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    jb6Var.setText("");
                }
                ob6Var.O = false;
                break;
        }
    }

    @Override // dva
    public final void n() {
        byte b = this.a;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        ob6 ob6Var = this.b;
        ob6Var.T.a(ob6Var.e);
        ob6Var.finishFragment();
    }

    @Override // ak
    public final void s(int i, int i2, boolean z) {
        this.b.b0(i);
    }

    private final void a() {
    }

    private final void b() {
    }
}
