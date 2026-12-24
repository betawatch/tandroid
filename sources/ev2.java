// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ev2 extends idd {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ev2(String str, cdd cddVar, int i, byte b) {
        super(str, cddVar, i);
        this.b = b;
    }

    @Override // idd
    public final void a() {
        byte b = this.b;
        cdd cddVar = this.a;
        switch (b) {
            case 0:
                try {
                    cddVar.b();
                    break;
                } catch (ddd e) {
                    sl4 sl4Var = cddVar.d;
                    sl4Var.e(e);
                    ArrayList arrayList = (ArrayList) sl4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ha5 ha5Var = (ha5) obj;
                        try {
                            try {
                                bm.g3(new rw6((Object) ha5Var.c, sl4Var.b, ha5Var.a, (Object) "connect error: ".concat(ia5.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            ha5Var.getClass();
                        }
                    }
                    return;
                }
            default:
                cddVar.d();
                break;
        }
    }
}
