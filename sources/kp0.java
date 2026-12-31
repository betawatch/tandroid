// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp0 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rp0 b;

    public /* synthetic */ kp0(rp0 rp0Var, byte b) {
        this.a = b;
        this.b = rp0Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        rp0 rp0Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = rp0Var.Z1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                rp0Var.b1(true, true);
                break;
            case 1:
                rp0Var.dismiss();
                pm.i3(new ip0(rp0Var, (byte) 2), 220L);
                break;
            case 2:
                rp0Var.k2.b(false);
                x3h.j(rp0Var.getContext(), (jxb) obj);
                break;
            case 3:
                rp0Var.h2 = rp0Var.S1.indexOf(Integer.valueOf(((qpc) obj).users));
                rp0Var.b1(true, true);
                rp0Var.a1(true);
                break;
            case 4:
                rp0Var.dismiss();
                pm.i3(new ip0(rp0Var, b2), 220L);
                break;
            case 5:
                rp0Var.k2.b(false);
                x3h.j(rp0Var.getContext(), (jxb) obj);
                break;
            default:
                rp0Var.k2.b(false);
                x3h.j(rp0Var.getContext(), (jxb) obj);
                break;
        }
    }
}
