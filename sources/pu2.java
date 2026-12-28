// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class pu2 extends pwf {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pu2(String str, jwf jwfVar, int i, byte b) {
        super(str, jwfVar, i);
        this.b = b;
    }

    @Override // pwf
    public final void a() {
        byte b = this.b;
        jwf jwfVar = this.a;
        switch (b) {
            case 0:
                try {
                    jwfVar.b();
                    break;
                } catch (kwf e) {
                    sm4 sm4Var = jwfVar.d;
                    sm4Var.e(e);
                    ArrayList arrayList = (ArrayList) sm4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        mb5 mb5Var = (mb5) obj;
                        try {
                            try {
                                nm.h3(new qv6((Object) mb5Var.c, sm4Var.c, mb5Var.a, (Object) "connect error: ".concat(nb5.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            mb5Var.getClass();
                        }
                    }
                    return;
                }
            default:
                jwfVar.d();
                break;
        }
    }
}
