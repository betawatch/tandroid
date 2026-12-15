// default package

import java.io.File;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gb3 extends n56 implements sv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gb3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // sv4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                jb3 jb3Var = (jb3) this.c;
                if (th != null) {
                    jb3Var.h.W(new sl4(th));
                }
                if (jb3Var.j.b != zl5.d) {
                    ((eh4) jb3Var.j.getValue()).close();
                }
                return mjc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new mp7(((oz2) this.c).a, file);
        }
    }
}
