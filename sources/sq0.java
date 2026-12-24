// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sq0 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zq0 b;

    public /* synthetic */ sq0(zq0 zq0Var, byte b) {
        this.a = b;
        this.b = zq0Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        zq0 zq0Var = this.b;
        switch (b) {
            case 0:
                zq0Var.dismiss();
                cn.h3(new qq0(zq0Var, (byte) 2), 220L);
                break;
            case 1:
                zq0Var.k2.b(false);
                xp0.j(zq0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 2:
                zq0Var.h2 = zq0Var.S1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                zq0Var.b1(true, true);
                zq0Var.a1(true);
                break;
            case 3:
                zq0Var.dismiss();
                cn.h3(new qq0(zq0Var, b2), 220L);
                break;
            case 4:
                zq0Var.k2.b(false);
                xp0.j(zq0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 5:
                ArrayList arrayList = zq0Var.Z1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                zq0Var.b1(true, true);
                break;
            default:
                zq0Var.k2.b(false);
                xp0.j(zq0Var.getContext(), (TLRPC.TL_error) obj);
                break;
        }
    }
}
