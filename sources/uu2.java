// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class uu2 extends v7d {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uu2(String str, p7d p7dVar, int i, byte b) {
        super(str, p7dVar, i);
        this.b = b;
    }

    @Override // v7d
    public final void a() {
        byte b = this.b;
        p7d p7dVar = this.a;
        switch (b) {
            case 0:
                try {
                    p7dVar.b();
                    break;
                } catch (q7d e) {
                    hl4 hl4Var = p7dVar.d;
                    hl4Var.d(e);
                    ArrayList arrayList = (ArrayList) hl4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        e95 e95Var = (e95) obj;
                        try {
                            try {
                                am.f3(new ou6((Object) e95Var.c, hl4Var.b, e95Var.a, (Object) "connect error: ".concat(f95.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            e95Var.getClass();
                        }
                    }
                    return;
                }
            default:
                p7dVar.d();
                break;
        }
    }
}
