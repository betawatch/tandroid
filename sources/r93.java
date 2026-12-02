// default package

import java.io.File;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class r93 extends c26 implements st4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r93(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // st4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                u93 u93Var = (u93) this.c;
                if (th != null) {
                    u93Var.h.F(new tj4(th));
                }
                if (u93Var.j.b != pi5.d) {
                    ((bf4) u93Var.j.getValue()).close();
                }
                return lec.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new mm7(((by2) this.c).a, file);
        }
    }
}
