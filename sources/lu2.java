// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class lu2 extends n5d {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lu2(String str, h5d h5dVar, int i, byte b) {
        super(str, h5dVar, i);
        this.b = b;
    }

    @Override // n5d
    public final void a() {
        byte b = this.b;
        h5d h5dVar = this.a;
        switch (b) {
            case 0:
                try {
                    h5dVar.b();
                    break;
                } catch (i5d e) {
                    pk4 pk4Var = h5dVar.d;
                    pk4Var.f(e);
                    ArrayList arrayList = (ArrayList) pk4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        k75 k75Var = (k75) obj;
                        try {
                            try {
                                ol.d3(new dt6((Object) k75Var.c, pk4Var.b, k75Var.a, (Object) "connect error: ".concat(l75.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            k75Var.getClass();
                        }
                    }
                    return;
                }
            default:
                h5dVar.d();
                break;
        }
    }
}
