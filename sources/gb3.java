// default package

import java.io.File;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gb3 extends o56 implements tv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gb3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // tv4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                jb3 jb3Var = (jb3) this.c;
                if (th != null) {
                    jb3Var.h.W(new tl4(th));
                }
                if (jb3Var.j.b != am5.d) {
                    ((fh4) jb3Var.j.getValue()).close();
                }
                return ojc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new np7(((oz2) this.c).a, file);
        }
    }
}
