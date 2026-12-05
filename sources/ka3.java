// default package

import java.io.File;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ka3 extends h36 implements vu4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ka3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // vu4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                na3 na3Var = (na3) this.c;
                if (th != null) {
                    na3Var.h.J(new yk4(th));
                }
                if (na3Var.j.b != tj5.d) {
                    ((hg4) na3Var.j.getValue()).close();
                }
                return vgc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new nn7(((uy2) this.c).a, file);
        }
    }
}
