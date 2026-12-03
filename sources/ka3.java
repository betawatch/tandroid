// default package

import java.io.File;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ka3 extends x26 implements mu4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ka3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // mu4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                na3 na3Var = (na3) this.c;
                if (th != null) {
                    na3Var.h.J(new nk4(th));
                }
                if (na3Var.j.b != kj5.d) {
                    ((xf4) na3Var.j.getValue()).close();
                }
                return gfc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new cn7(((uy2) this.c).a, file);
        }
    }
}
