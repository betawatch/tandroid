// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class c9h extends w63 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c9h(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override // w63
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                m6h m6hVar = (m6h) obj;
                nt7 c = nt7.c();
                return new x7h(c.b(), (y0b) c.a(y0b.class), new d7h(nt7.c().b(), m6hVar), m6hVar.a);
            case 1:
                nt7 c2 = nt7.c();
                return new kbh(c2.b(), (y0b) c2.a(y0b.class), new bbh(nt7.c().b(), (oah) obj));
            case 2:
                nt7 c3 = nt7.c();
                return new eeh(c3.b(), (y0b) c3.a(y0b.class), new sdh(nt7.c().b(), (ldh) obj));
            case 3:
                nt7 c4 = nt7.c();
                Context b = nt7.c().b();
                ArrayList arrayList = new ArrayList();
                ((nmh) obj).getClass();
                d7f d7fVar = new d7f();
                m81 m81Var = m81.e;
                g8e.b(b);
                g8e.a().c(m81Var);
                m81.d.contains(new ka4("json"));
                arrayList.add(d7fVar);
                return new knh(c4.b(), (y0b) c4.a(y0b.class));
            default:
                nt7 c5 = nt7.c();
                return new woh(c5.b(), (y0b) c5.a(y0b.class), new roh(nt7.c().b(), (joh) obj));
        }
    }
}
