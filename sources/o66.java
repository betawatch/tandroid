// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o66 implements gj, ed, lpa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y66 b;

    public /* synthetic */ o66(y66 y66Var, byte b) {
        this.a = b;
        this.b = y66Var;
    }

    @Override // lpa
    public final void l(int i) {
        byte b = this.a;
        y66 y66Var = this.b;
        switch (b) {
            case 2:
                if (i >= y66Var.P.size()) {
                    y66Var.x.setText("");
                    break;
                } else {
                    y66Var.x.setText(sc6.s(y66Var.getConnectionsManager().getCurrentTime() + ((Integer) r0.get(i)).intValue(), false));
                    break;
                }
            default:
                y66Var.G.clearFocus();
                y66Var.O = true;
                ArrayList arrayList = y66Var.R;
                int size = arrayList.size();
                t66 t66Var = y66Var.G;
                if (i < size) {
                    t66Var.setText(((Integer) arrayList.get(i)).toString());
                } else {
                    t66Var.setText("");
                }
                y66Var.O = false;
                break;
        }
    }

    @Override // lpa
    public final void n() {
        byte b = this.a;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        y66 y66Var = this.b;
        y66Var.T.a(y66Var.e);
        y66Var.finishFragment();
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        this.b.Y(i);
    }

    private final void a() {
    }

    private final void b() {
    }
}
