// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ref extends x43 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ref(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override // x43
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                bcf bcfVar = (bcf) obj;
                cn7 c = cn7.c();
                return new ndf(c.b(), (ysa) c.a(ysa.class), new tcf(cn7.c().b(), bcfVar), bcfVar.a);
            case 1:
                cn7 c2 = cn7.c();
                return new zgf(c2.b(), (ysa) c2.a(ysa.class), new qgf(cn7.c().b(), (egf) obj));
            case 2:
                cn7 c3 = cn7.c();
                return new ujf(c3.b(), (ysa) c3.a(ysa.class), new ijf(cn7.c().b(), (bjf) obj));
            case 3:
                cn7 c4 = cn7.c();
                Context b = cn7.c().b();
                ArrayList arrayList = new ArrayList();
                ((esf) obj).getClass();
                ood oodVar = new ood();
                c71 c71Var = c71.e;
                tfc.b(b);
                tfc.a().c(c71Var);
                c71.d.contains(new o64("json"));
                arrayList.add(oodVar);
                return new btf(c4.b(), (ysa) c4.a(ysa.class));
            default:
                cn7 c5 = cn7.c();
                return new muf(c5.b(), (ysa) c5.a(ysa.class), new huf(cn7.c().b(), (auf) obj));
        }
    }
}
