// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ih7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ qzc d;
    public final /* synthetic */ uv7 e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ih7(gj7 gj7Var, int i, tub tubVar, qzc qzcVar, boolean z) {
        this.e = gj7Var;
        this.b = i;
        this.f = tubVar;
        this.d = qzcVar;
        this.c = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        uv7 uv7Var = this.e;
        switch (b) {
            case 0:
                gj7 gj7Var = (gj7) uv7Var;
                tub tubVar = (tub) obj;
                gj7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    gj7Var.getMessagesStorage().j2(tubVar != null ? -tubVar.id : this.d.id, arrayList, !this.c, -1, 0, false, null);
                    gj7Var.f4((ezc) tLObject, false);
                    break;
                }
                break;
            default:
                nm.h3(new ca5((sh8) uv7Var, (String) obj, this.b, tLObject, this.c, this.d));
                break;
        }
    }

    public /* synthetic */ ih7(sh8 sh8Var, String str, int i, boolean z, qzc qzcVar) {
        this.e = sh8Var;
        this.f = str;
        this.b = i;
        this.c = z;
        this.d = qzcVar;
    }
}
