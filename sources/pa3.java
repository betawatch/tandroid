// default package

import java.io.File;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pa3 extends m36 implements av4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pa3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // av4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                sa3 sa3Var = (sa3) this.c;
                if (th != null) {
                    sa3Var.h.K(new al4(th));
                }
                if (sa3Var.j.b != zj5.d) {
                    ((lg4) sa3Var.j.getValue()).close();
                }
                return chc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new tn7(((zy2) this.c).a, file);
        }
    }
}
