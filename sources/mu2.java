// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class mu2 extends d7d {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mu2(String str, x6d x6dVar, int i, byte b) {
        super(str, x6dVar, i);
        this.b = b;
    }

    @Override // d7d
    public final void a() {
        byte b = this.b;
        x6d x6dVar = this.a;
        switch (b) {
            case 0:
                try {
                    x6dVar.b();
                    break;
                } catch (y6d e) {
                    bl4 bl4Var = x6dVar.d;
                    bl4Var.e(e);
                    ArrayList arrayList = (ArrayList) bl4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        u75 u75Var = (u75) obj;
                        try {
                            try {
                                pl.e3(new pt6((Object) u75Var.c, bl4Var.b, u75Var.a, (Object) "connect error: ".concat(v75.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            u75Var.getClass();
                        }
                    }
                    return;
                }
            default:
                x6dVar.d();
                break;
        }
    }
}
