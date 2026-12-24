// default package

import java.io.File;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class bb3 extends c66 implements aw4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bb3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // aw4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                eb3 eb3Var = (eb3) this.c;
                if (th != null) {
                    eb3Var.h.W(new pl4(th));
                }
                if (eb3Var.j.b != nm5.d) {
                    ((ch4) eb3Var.j.getValue()).close();
                }
                return emc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new rq7(((lz2) this.c).a, file);
        }
    }
}
