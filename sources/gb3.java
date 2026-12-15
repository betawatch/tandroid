// default package

import java.io.File;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class gb3 extends l56 implements qv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gb3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // qv4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                jb3 jb3Var = (jb3) this.c;
                if (th != null) {
                    jb3Var.h.W(new ql4(th));
                }
                if (jb3Var.j.b != xl5.d) {
                    ((ch4) jb3Var.j.getValue()).close();
                }
                return fjc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new jp7(((oz2) this.c).a, file);
        }
    }
}
