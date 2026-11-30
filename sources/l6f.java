// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class l6f extends n23 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l6f(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override // n23
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                v3f v3fVar = (v3f) obj;
                rh7 c = rh7.c();
                return new g5f(c.b(), (xla) c.a(xla.class), new n4f(rh7.c().b(), v3fVar), v3fVar.a);
            case 1:
                rh7 c2 = rh7.c();
                return new t8f(c2.b(), (xla) c2.a(xla.class), new k8f(rh7.c().b(), (y7f) obj));
            case 2:
                rh7 c3 = rh7.c();
                return new nbf(c3.b(), (xla) c3.a(xla.class), new bbf(rh7.c().b(), (vaf) obj));
            case 3:
                rh7 c4 = rh7.c();
                Context b = rh7.c().b();
                ArrayList arrayList = new ArrayList();
                ((xjf) obj).getClass();
                hgd hgdVar = new hgd();
                r51 r51Var = r51.e;
                y7c.b(b);
                y7c.a().c(r51Var);
                r51.d.contains(new w34("json"));
                arrayList.add(hgdVar);
                return new ukf(c4.b(), (xla) c4.a(xla.class));
            default:
                rh7 c5 = rh7.c();
                return new fmf(c5.b(), (xla) c5.a(xla.class), new amf(rh7.c().b(), (tlf) obj));
        }
    }
}
