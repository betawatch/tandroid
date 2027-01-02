// default package

import java.io.File;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class t73 extends k06 implements ns4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t73(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // ns4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                w73 w73Var = (w73) this.c;
                if (th != null) {
                    w73Var.h.D(new hi4(th));
                }
                if (w73Var.j.b != hjh.d) {
                    ((ce4) w73Var.j.getValue()).close();
                }
                return egf.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new xj7(((gw2) this.c).a, file);
        }
    }
}
