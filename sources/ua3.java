// default package

import java.io.File;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ua3 extends s46 implements fv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ua3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // fv4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                xa3 xa3Var = (xa3) this.c;
                if (th != null) {
                    xa3Var.h.G(new el4(th));
                }
                if (xa3Var.j.b != dl5.d) {
                    ((pg4) xa3Var.j.getValue()).close();
                }
                return whc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new ap7(((ez2) this.c).a, file);
        }
    }
}
