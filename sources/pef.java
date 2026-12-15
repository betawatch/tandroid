// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class pef extends x43 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pef(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override // x43
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                zbf zbfVar = (zbf) obj;
                an7 c = an7.c();
                return new ldf(c.b(), (wsa) c.a(wsa.class), new rcf(an7.c().b(), zbfVar), zbfVar.a);
            case 1:
                an7 c2 = an7.c();
                return new xgf(c2.b(), (wsa) c2.a(wsa.class), new ogf(an7.c().b(), (cgf) obj));
            case 2:
                an7 c3 = an7.c();
                return new sjf(c3.b(), (wsa) c3.a(wsa.class), new gjf(an7.c().b(), (zif) obj));
            case 3:
                an7 c4 = an7.c();
                Context b = an7.c().b();
                ArrayList arrayList = new ArrayList();
                ((csf) obj).getClass();
                mod modVar = new mod();
                c71 c71Var = c71.e;
                rfc.b(b);
                rfc.a().c(c71Var);
                c71.d.contains(new o64("json"));
                arrayList.add(modVar);
                return new zsf(c4.b(), (wsa) c4.a(wsa.class));
            default:
                an7 c5 = an7.c();
                return new kuf(c5.b(), (wsa) c5.a(wsa.class), new fuf(an7.c().b(), (ytf) obj));
        }
    }
}
