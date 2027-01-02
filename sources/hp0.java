// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hp0 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ op0 b;

    public /* synthetic */ hp0(op0 op0Var, byte b) {
        this.a = b;
        this.b = op0Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        op0 op0Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = op0Var.Z1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                op0Var.b1(true, true);
                break;
            case 1:
                op0Var.dismiss();
                pm.i3(new fp0(op0Var, (byte) 2), 220L);
                break;
            case 2:
                op0Var.k2.b(false);
                q3h.j(op0Var.getContext(), (bvb) obj);
                break;
            case 3:
                op0Var.h2 = op0Var.S1.indexOf(Integer.valueOf(((zoc) obj).users));
                op0Var.b1(true, true);
                op0Var.a1(true);
                break;
            case 4:
                op0Var.dismiss();
                pm.i3(new fp0(op0Var, b2), 220L);
                break;
            case 5:
                op0Var.k2.b(false);
                q3h.j(op0Var.getContext(), (bvb) obj);
                break;
            default:
                op0Var.k2.b(false);
                q3h.j(op0Var.getContext(), (bvb) obj);
                break;
        }
    }
}
