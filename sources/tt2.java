// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class tt2 extends q4d {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tt2(String str, k4d k4dVar, int i, byte b) {
        super(str, k4dVar, i);
        this.b = b;
    }

    @Override // q4d
    public final void a() {
        byte b = this.b;
        k4d k4dVar = this.a;
        switch (b) {
            case 0:
                try {
                    k4dVar.b();
                    break;
                } catch (l4d e) {
                    wj4 wj4Var = k4dVar.d;
                    wj4Var.f(e);
                    ArrayList arrayList = (ArrayList) wj4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        q65 q65Var = (q65) obj;
                        try {
                            try {
                                gl.d3(new ks6((Object) q65Var.c, wj4Var.b, q65Var.a, (Object) "connect error: ".concat(r65.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            q65Var.getClass();
                        }
                    }
                    return;
                }
            default:
                k4dVar.d();
                break;
        }
    }
}
