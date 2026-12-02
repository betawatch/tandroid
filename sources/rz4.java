// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rz4 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m05 b;

    public /* synthetic */ rz4(m05 m05Var, byte b) {
        this.a = b;
        this.b = m05Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        m05 m05Var = this.b;
        switch (b) {
            case 0:
                m05Var.q2.setTitleMinSideInset(gl.M(6.0f) + ((Integer) obj).intValue());
                break;
            default:
                List list = (List) obj;
                if (m05Var.getContext() != null && !m05Var.I) {
                    ArrayList c = zn0.c(1, list);
                    m05Var.Q1 = c;
                    List d = zn0.d(c);
                    m05Var.Q1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        m05Var.W0();
                        qec qecVar = m05Var.P1;
                        if (qecVar != null) {
                            qecVar.O(true);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
