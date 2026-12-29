// default package

import java.io.File;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ma3 extends y56 implements xw4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ma3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // xw4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                pa3 pa3Var = (pa3) this.c;
                if (th != null) {
                    pa3Var.h.G(new om4(th));
                }
                if (pa3Var.j.b != ach.c) {
                    ((zh4) pa3Var.j.getValue()).close();
                }
                return a8f.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new sq7(((uy2) this.c).a, file);
        }
    }
}
