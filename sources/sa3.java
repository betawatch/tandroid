// default package

import java.io.File;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sa3 extends p46 implements dv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sa3(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override // dv4
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                va3 va3Var = (va3) this.c;
                if (th != null) {
                    va3Var.h.I(new el4(th));
                }
                if (va3Var.j.b != cl5.d) {
                    ((og4) va3Var.j.getValue()).close();
                }
                return mhc.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new no7(((bz2) this.c).a, file);
        }
    }
}
