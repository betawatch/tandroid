// default package

import java.io.File;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gb3 extends q56 implements vv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gb3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // vv4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                jb3 jb3Var = (jb3) this.c;
                if (th != null) {
                    jb3Var.h.W(new tl4(th));
                }
                if (jb3Var.j.b != cm5.d) {
                    ((fh4) jb3Var.j.getValue()).close();
                }
                return qjc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new pp7(((oz2) this.c).a, file);
        }
    }
}
