// default package

import java.io.File;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hd3 extends tb6 implements v05 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hd3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // v05
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                kd3 kd3Var = (kd3) this.c;
                if (th != null) {
                    kd3Var.h.c1(new gq4(th));
                }
                if (kd3Var.j.b != jgg.c) {
                    ((ql4) kd3Var.j.getValue()).close();
                }
                return fce.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new dw7(((m13) this.c).a, file);
        }
    }
}
