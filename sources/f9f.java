// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class f9f extends i33 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f9f(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override // i33
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                p6f p6fVar = (p6f) obj;
                vj7 c = vj7.c();
                return new b8f(c.b(), (koa) c.a(koa.class), new h7f(vj7.c().b(), p6fVar), p6fVar.a);
            case 1:
                vj7 c2 = vj7.c();
                return new nbf(c2.b(), (koa) c2.a(koa.class), new ebf(vj7.c().b(), (saf) obj));
            case 2:
                vj7 c3 = vj7.c();
                return new hef(c3.b(), (koa) c3.a(koa.class), new wdf(vj7.c().b(), (pdf) obj));
            case 3:
                vj7 c4 = vj7.c();
                Context b = vj7.c().b();
                ArrayList arrayList = new ArrayList();
                ((rmf) obj).getClass();
                cjd cjdVar = new cjd();
                c61 c61Var = c61.e;
                kac.b(b);
                kac.a().c(c61Var);
                c61.d.contains(new w44("json"));
                arrayList.add(cjdVar);
                return new onf(c4.b(), (koa) c4.a(koa.class));
            default:
                vj7 c5 = vj7.c();
                return new zof(c5.b(), (koa) c5.a(koa.class), new uof(vj7.c().b(), (nof) obj));
        }
    }
}
