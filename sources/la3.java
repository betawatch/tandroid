// default package

import java.io.File;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class la3 extends x56 implements ww4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ la3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // ww4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                oa3 oa3Var = (oa3) this.c;
                if (th != null) {
                    oa3Var.h.G(new nm4(th));
                }
                if (oa3Var.j.b != g8h.c) {
                    ((yh4) oa3Var.j.getValue()).close();
                }
                return j4f.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new np7(((sy2) this.c).a, file);
        }
    }
}
