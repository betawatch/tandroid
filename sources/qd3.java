// default package

import java.io.File;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qd3 extends dc6 implements c15 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qd3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // c15
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                td3 td3Var = (td3) this.c;
                if (th != null) {
                    td3Var.h.h0(new qq4(th));
                }
                if (td3Var.j.b != sye.c) {
                    ((yl4) td3Var.j.getValue()).close();
                }
                return nuc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new vw7(((v13) this.c).a, file);
        }
    }
}
