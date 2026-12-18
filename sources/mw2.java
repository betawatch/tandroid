// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mw2 extends kkd {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mw2(String str, ekd ekdVar, int i, byte b) {
        super(str, ekdVar, i);
        this.b = b;
    }

    @Override // kkd
    public final void a() {
        byte b = this.b;
        ekd ekdVar = this.a;
        switch (b) {
            case 0:
                try {
                    ekdVar.b();
                    break;
                } catch (fkd e) {
                    pp4 pp4Var = ekdVar.d;
                    pp4Var.d(e);
                    ArrayList arrayList = (ArrayList) pp4Var.r();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        oe5 oe5Var = (oe5) obj;
                        try {
                            try {
                                cm.f3(new i17((Object) oe5Var.c, pp4Var.b, oe5Var.a, (Object) "connect error: ".concat(pe5.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            oe5Var.getClass();
                        }
                    }
                    return;
                }
            default:
                ekdVar.d();
                break;
        }
    }
}
