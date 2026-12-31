// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class at2 extends d8g {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ at2(String str, x7g x7gVar, int i, byte b) {
        super(str, x7gVar, i);
        this.b = b;
    }

    @Override // d8g
    public final void a() {
        byte b = this.b;
        x7g x7gVar = this.a;
        switch (b) {
            case 0:
                try {
                    x7gVar.b();
                    break;
                } catch (y7g e) {
                    gk4 gk4Var = x7gVar.d;
                    gk4Var.g(e);
                    ArrayList arrayList = (ArrayList) gk4Var.v();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        u85 u85Var = (u85) obj;
                        try {
                            try {
                                pm.h3(new jt6((Object) u85Var.c, gk4Var.c, u85Var.a, (Object) "connect error: ".concat(v85.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            u85Var.getClass();
                        }
                    }
                    return;
                }
            default:
                x7gVar.d();
                break;
        }
    }
}
