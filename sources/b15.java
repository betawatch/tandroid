// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class b15 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w15 b;

    public /* synthetic */ b15(w15 w15Var, byte b) {
        this.a = b;
        this.b = w15Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        w15 w15Var = this.b;
        switch (b) {
            case 0:
                w15Var.q2.setTitleMinSideInset(ul.M(6.0f) + ((Integer) obj).intValue());
                break;
            default:
                List list = (List) obj;
                if (w15Var.getContext() != null && !w15Var.I) {
                    ArrayList c = ro0.c(1, list);
                    w15Var.Q1 = c;
                    List d = ro0.d(c);
                    w15Var.Q1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        w15Var.W0();
                        hhc hhcVar = w15Var.P1;
                        if (hhcVar != null) {
                            hhcVar.O(true);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
