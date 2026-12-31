// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gci extends m23 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gci(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override // m23
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                q9i q9iVar = (q9i) obj;
                xj7 c = xj7.c();
                return new bbi(c.b(), (yla) c.a(yla.class), new iai(xj7.c().b(), q9iVar), q9iVar.a);
            case 1:
                xj7 c2 = xj7.c();
                return new nei(c2.b(), (yla) c2.a(yla.class), new fei(xj7.c().b(), (sdi) obj));
            case 2:
                xj7 c3 = xj7.c();
                return new hhi(c3.b(), (yla) c3.a(yla.class), new vgi(xj7.c().b(), (pgi) obj));
            case 3:
                xj7 c4 = xj7.c();
                Context b = xj7.c().b();
                ArrayList arrayList = new ArrayList();
                ((ppi) obj).getClass();
                shf shfVar = new shf();
                y61 y61Var = y61.e;
                ocf.b(b);
                ocf.a().c(y61Var);
                y61.d.contains(new y44("json"));
                arrayList.add(shfVar);
                return new mqi(c4.b(), (yla) c4.a(yla.class));
            default:
                xj7 c5 = xj7.c();
                return new xri(c5.b(), (yla) c5.a(yla.class), new sri(xj7.c().b(), (lri) obj));
        }
    }
}
