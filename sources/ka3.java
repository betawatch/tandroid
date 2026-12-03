// default package

import java.io.File;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ka3 extends w26 implements lu4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ka3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // lu4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                na3 na3Var = (na3) this.c;
                if (th != null) {
                    na3Var.h.J(new mk4(th));
                }
                if (na3Var.j.b != jj5.d) {
                    ((wf4) na3Var.j.getValue()).close();
                }
                return ffc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new bn7(((uy2) this.c).a, file);
        }
    }
}
