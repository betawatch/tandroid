// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class faf extends c43 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ faf(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override // c43
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                o7f o7fVar = (o7f) obj;
                pk7 c = pk7.c();
                return new b9f(c.b(), (apa) c.a(apa.class), new g8f(pk7.c().b(), o7fVar), o7fVar.a);
            case 1:
                pk7 c2 = pk7.c();
                return new ncf(c2.b(), (apa) c2.a(apa.class), new ecf(pk7.c().b(), (sbf) obj));
            case 2:
                pk7 c3 = pk7.c();
                return new hff(c3.b(), (apa) c3.a(apa.class), new wef(pk7.c().b(), (pef) obj));
            case 3:
                pk7 c4 = pk7.c();
                Context b = pk7.c().b();
                ArrayList arrayList = new ArrayList();
                ((rnf) obj).getClass();
                bkd bkdVar = new bkd();
                p61 p61Var = p61.e;
                gbc.b(b);
                gbc.a().c(p61Var);
                p61.d.contains(new r54("json"));
                arrayList.add(bkdVar);
                return new oof(c4.b(), (apa) c4.a(apa.class));
            default:
                pk7 c5 = pk7.c();
                return new zpf(c5.b(), (apa) c5.a(apa.class), new upf(pk7.c().b(), (npf) obj));
        }
    }
}
