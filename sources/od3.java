// default package

import java.io.File;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class od3 extends ac6 implements a15 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ od3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // a15
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                rd3 rd3Var = (rd3) this.c;
                if (th != null) {
                    rd3Var.h.h0(new oq4(th));
                }
                if (rd3Var.j.b != jxe.c) {
                    ((wl4) rd3Var.j.getValue()).close();
                }
                return etc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new hw7(((t13) this.c).a, file);
        }
    }
}
