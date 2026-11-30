// default package

import java.io.File;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class u83 extends c06 implements rs4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u83(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // rs4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                x83 x83Var = (x83) this.c;
                if (th != null) {
                    x83Var.h.H(new pi4(th));
                }
                if (x83Var.j.b != og5.d) {
                    ((ae4) x83Var.j.getValue()).close();
                }
                return xbc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new kk7(((gx2) this.c).a, file);
        }
    }
}
