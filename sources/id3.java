// default package

import java.io.File;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class id3 extends vb6 implements w05 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ id3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // w05
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                ld3 ld3Var = (ld3) this.c;
                if (th != null) {
                    ld3Var.h.d1(new hq4(th));
                }
                if (ld3Var.j.b != yhg.c) {
                    ((rl4) ld3Var.j.getValue()).close();
                }
                return rde.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new rw7(((n13) this.c).a, file);
        }
    }
}
