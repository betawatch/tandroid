// default package

import java.io.File;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mc3 extends va6 implements xz4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mc3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // xz4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                pc3 pc3Var = (pc3) this.c;
                if (th != null) {
                    pc3Var.h.i0(new kp4(th));
                }
                if (pc3Var.j.b != ewe.c) {
                    ((uk4) pc3Var.j.getValue()).close();
                }
                return fsc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new kv7(((t03) this.c).a, file);
        }
    }
}
