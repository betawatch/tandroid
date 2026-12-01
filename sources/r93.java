// default package

import java.io.File;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class r93 extends d26 implements tt4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r93(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // tt4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                u93 u93Var = (u93) this.c;
                if (th != null) {
                    u93Var.h.F(new tj4(th));
                }
                if (u93Var.j.b != qi5.d) {
                    ((cf4) u93Var.j.getValue()).close();
                }
                return jec.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new mm7(((by2) this.c).a, file);
        }
    }
}
