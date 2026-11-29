// default package

import java.io.File;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class t93 extends x06 implements ws4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t93(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // ws4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                w93 w93Var = (w93) this.c;
                if (th != null) {
                    w93Var.h.G(new yi4(th));
                }
                if (w93Var.j.b != jh5.d) {
                    ((he4) w93Var.j.getValue()).close();
                }
                return icc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new fl7(((dy2) this.c).a, file);
        }
    }
}
