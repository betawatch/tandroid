// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ k2d d;
    public final /* synthetic */ ax7 e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ni7(mk7 mk7Var, int i, bxb bxbVar, k2d k2dVar, boolean z) {
        this.e = mk7Var;
        this.b = i;
        this.f = bxbVar;
        this.d = k2dVar;
        this.c = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        ax7 ax7Var = this.e;
        switch (b) {
            case 0:
                mk7 mk7Var = (mk7) ax7Var;
                bxb bxbVar = (bxb) obj;
                mk7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    mk7Var.getMessagesStorage().k2(bxbVar != null ? -bxbVar.id : this.d.id, arrayList, !this.c, -1, 0, false, null);
                    mk7Var.d4((y1d) tLObject, false);
                    break;
                }
                break;
            default:
                nm.h3(new da5((kj8) ax7Var, (String) obj, this.b, tLObject, this.c, this.d));
                break;
        }
    }

    public /* synthetic */ ni7(kj8 kj8Var, String str, int i, boolean z, k2d k2dVar) {
        this.e = kj8Var;
        this.f = str;
        this.b = i;
        this.c = z;
        this.d = k2dVar;
    }
}
