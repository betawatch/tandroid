// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qu2 extends k7d {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qu2(String str, e7d e7dVar, int i, byte b) {
        super(str, e7dVar, i);
        this.b = b;
    }

    @Override // k7d
    public final void a() {
        byte b = this.b;
        e7d e7dVar = this.a;
        switch (b) {
            case 0:
                try {
                    e7dVar.b();
                    break;
                } catch (f7d e) {
                    dl4 dl4Var = e7dVar.d;
                    dl4Var.d(e);
                    ArrayList arrayList = (ArrayList) dl4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        a85 a85Var = (a85) obj;
                        try {
                            try {
                                ul.e3(new vt6((Object) a85Var.c, dl4Var.b, a85Var.a, (Object) "connect error: ".concat(b85.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            a85Var.getClass();
                        }
                    }
                    return;
                }
            default:
                e7dVar.d();
                break;
        }
    }
}
