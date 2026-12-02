// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class g9f extends i33 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g9f(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override // i33
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                q6f q6fVar = (q6f) obj;
                vj7 c = vj7.c();
                return new c8f(c.b(), (loa) c.a(loa.class), new i7f(vj7.c().b(), q6fVar), q6fVar.a);
            case 1:
                vj7 c2 = vj7.c();
                return new obf(c2.b(), (loa) c2.a(loa.class), new fbf(vj7.c().b(), (taf) obj));
            case 2:
                vj7 c3 = vj7.c();
                return new ief(c3.b(), (loa) c3.a(loa.class), new xdf(vj7.c().b(), (qdf) obj));
            case 3:
                vj7 c4 = vj7.c();
                Context b = vj7.c().b();
                ArrayList arrayList = new ArrayList();
                ((smf) obj).getClass();
                djd djdVar = new djd();
                c61 c61Var = c61.e;
                nac.b(b);
                nac.a().c(c61Var);
                c61.d.contains(new v44("json"));
                arrayList.add(djdVar);
                return new pnf(c4.b(), (loa) c4.a(loa.class));
            default:
                vj7 c5 = vj7.c();
                return new apf(c5.b(), (loa) c5.a(loa.class), new vof(vj7.c().b(), (oof) obj));
        }
    }
}
