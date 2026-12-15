// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class gv2 extends q9d {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gv2(String str, k9d k9dVar, int i, byte b) {
        super(str, k9dVar, i);
        this.b = b;
    }

    @Override // q9d
    public final void a() {
        byte b = this.b;
        k9d k9dVar = this.a;
        switch (b) {
            case 0:
                try {
                    k9dVar.b();
                    break;
                } catch (l9d e) {
                    tl4 tl4Var = k9dVar.d;
                    tl4Var.d(e);
                    ArrayList arrayList = (ArrayList) tl4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        v95 v95Var = (v95) obj;
                        try {
                            try {
                                bm.f3(new jv6((Object) v95Var.c, tl4Var.b, v95Var.a, (Object) "connect error: ".concat(w95.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            v95Var.getClass();
                        }
                    }
                    return;
                }
            default:
                k9dVar.d();
                break;
        }
    }
}
