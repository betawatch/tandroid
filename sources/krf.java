// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class krf extends f73 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ krf(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override // f73
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                uof uofVar = (uof) obj;
                fu7 c = fu7.c();
                return new gqf(c.b(), (f2b) c.a(f2b.class), new mpf(fu7.c().b(), uofVar), uofVar.a);
            case 1:
                fu7 c2 = fu7.c();
                return new ttf(c2.b(), (f2b) c2.a(f2b.class), new ktf(fu7.c().b(), (xsf) obj));
            case 2:
                fu7 c3 = fu7.c();
                return new nwf(c3.b(), (f2b) c3.a(f2b.class), new bwf(fu7.c().b(), (uvf) obj));
            case 3:
                fu7 c4 = fu7.c();
                Context b = fu7.c().b();
                ArrayList arrayList = new ArrayList();
                ((w4g) obj).getClass();
                npd npdVar = new npd();
                t81 t81Var = t81.e;
                oqc.b(b);
                oqc.a().c(t81Var);
                t81.d.contains(new ra4("json"));
                arrayList.add(npdVar);
                return new t5g(c4.b(), (f2b) c4.a(f2b.class));
            default:
                fu7 c5 = fu7.c();
                return new e7g(c5.b(), (f2b) c5.a(f2b.class), new z6g(fu7.c().b(), (s6g) obj));
        }
    }
}
