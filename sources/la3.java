// default package

import java.io.File;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class la3 extends y26 implements nu4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ la3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // nu4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                oa3 oa3Var = (oa3) this.c;
                if (th != null) {
                    oa3Var.h.J(new nk4(th));
                }
                if (oa3Var.j.b != lj5.d) {
                    ((yf4) oa3Var.j.getValue()).close();
                }
                return gfc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new cn7(((vy2) this.c).a, file);
        }
    }
}
