// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp0 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yp0 b;

    public /* synthetic */ rp0(yp0 yp0Var, byte b) {
        this.a = b;
        this.b = yp0Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        yp0 yp0Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = yp0Var.Z1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                yp0Var.b1(true, true);
                break;
            case 1:
                yp0Var.dismiss();
                nm.i3(new pp0(yp0Var, (byte) 2), 220L);
                break;
            case 2:
                yp0Var.k2.b(false);
                xo0.j(yp0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 3:
                yp0Var.h2 = yp0Var.S1.indexOf(Integer.valueOf(((umc) obj).users));
                yp0Var.b1(true, true);
                yp0Var.a1(true);
                break;
            case 4:
                yp0Var.dismiss();
                nm.i3(new pp0(yp0Var, b2), 220L);
                break;
            case 5:
                yp0Var.k2.b(false);
                xo0.j(yp0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            default:
                yp0Var.k2.b(false);
                xo0.j(yp0Var.getContext(), (TLRPC.TL_error) obj);
                break;
        }
    }
}
