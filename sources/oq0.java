// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oq0 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vq0 b;

    public /* synthetic */ oq0(vq0 vq0Var, byte b) {
        this.a = b;
        this.b = vq0Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        vq0 vq0Var = this.b;
        switch (b) {
            case 0:
                vq0Var.dismiss();
                an.i3(new mq0(vq0Var, (byte) 2), 220L);
                break;
            case 1:
                vq0Var.k2.b(false);
                tp0.j(vq0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 2:
                vq0Var.h2 = vq0Var.S1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                vq0Var.b1(true, true);
                vq0Var.a1(true);
                break;
            case 3:
                vq0Var.dismiss();
                an.i3(new mq0(vq0Var, b2), 220L);
                break;
            case 4:
                vq0Var.k2.b(false);
                tp0.j(vq0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 5:
                ArrayList arrayList = vq0Var.Z1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                vq0Var.b1(true, true);
                break;
            default:
                vq0Var.k2.b(false);
                tp0.j(vq0Var.getContext(), (TLRPC.TL_error) obj);
                break;
        }
    }
}
