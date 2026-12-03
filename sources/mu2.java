// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class mu2 extends o5d {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mu2(String str, i5d i5dVar, int i, byte b) {
        super(str, i5dVar, i);
        this.b = b;
    }

    @Override // o5d
    public final void a() {
        byte b = this.b;
        i5d i5dVar = this.a;
        switch (b) {
            case 0:
                try {
                    i5dVar.b();
                    break;
                } catch (j5d e) {
                    qk4 qk4Var = i5dVar.d;
                    qk4Var.f(e);
                    ArrayList arrayList = (ArrayList) qk4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        m75 m75Var = (m75) obj;
                        try {
                            try {
                                pl.e3(new ft6((Object) m75Var.c, qk4Var.b, m75Var.a, (Object) "connect error: ".concat(n75.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            m75Var.getClass();
                        }
                    }
                    return;
                }
            default:
                i5dVar.d();
                break;
        }
    }
}
