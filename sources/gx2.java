// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gx2 extends q4f {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gx2(String str, k4f k4fVar, int i, byte b) {
        super(str, k4fVar, i);
        this.b = b;
    }

    @Override // q4f
    public final void a() {
        byte b = this.b;
        k4f k4fVar = this.a;
        switch (b) {
            case 0:
                try {
                    k4fVar.b();
                    break;
                } catch (l4f e) {
                    lq4 lq4Var = k4fVar.d;
                    lq4Var.d(e);
                    ArrayList arrayList = (ArrayList) lq4Var.q();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        of5 of5Var = (of5) obj;
                        try {
                            try {
                                an.h3(new z17((Object) of5Var.c, lq4Var.b, of5Var.a, (Object) "connect error: ".concat(pf5.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            of5Var.getClass();
                        }
                    }
                    return;
                }
            default:
                k4fVar.d();
                break;
        }
    }
}
