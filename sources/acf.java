// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class acf extends g43 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ acf(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override // g43
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                j9f j9fVar = (j9f) obj;
                gl7 c = gl7.c();
                return new waf(c.b(), (uqa) c.a(uqa.class), new baf(gl7.c().b(), j9fVar), j9fVar.a);
            case 1:
                gl7 c2 = gl7.c();
                return new ief(c2.b(), (uqa) c2.a(uqa.class), new zdf(gl7.c().b(), (ndf) obj));
            case 2:
                gl7 c3 = gl7.c();
                return new dhf(c3.b(), (uqa) c3.a(uqa.class), new rgf(gl7.c().b(), (kgf) obj));
            case 3:
                gl7 c4 = gl7.c();
                Context b = gl7.c().b();
                ArrayList arrayList = new ArrayList();
                ((mpf) obj).getClass();
                wld wldVar = new wld();
                u61 u61Var = u61.e;
                adc.b(b);
                adc.a().c(u61Var);
                u61.d.contains(new v54("json"));
                arrayList.add(wldVar);
                return new jqf(c4.b(), (uqa) c4.a(uqa.class));
            default:
                gl7 c5 = gl7.c();
                return new urf(c5.b(), (uqa) c5.a(uqa.class), new prf(gl7.c().b(), (irf) obj));
        }
    }
}
