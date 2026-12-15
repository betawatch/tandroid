// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class nef extends x43 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nef(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override // x43
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                xbf xbfVar = (xbf) obj;
                zm7 c = zm7.c();
                return new jdf(c.b(), (vsa) c.a(vsa.class), new pcf(zm7.c().b(), xbfVar), xbfVar.a);
            case 1:
                zm7 c2 = zm7.c();
                return new vgf(c2.b(), (vsa) c2.a(vsa.class), new mgf(zm7.c().b(), (agf) obj));
            case 2:
                zm7 c3 = zm7.c();
                return new qjf(c3.b(), (vsa) c3.a(vsa.class), new ejf(zm7.c().b(), (xif) obj));
            case 3:
                zm7 c4 = zm7.c();
                Context b = zm7.c().b();
                ArrayList arrayList = new ArrayList();
                ((asf) obj).getClass();
                kod kodVar = new kod();
                c71 c71Var = c71.e;
                pfc.b(b);
                pfc.a().c(c71Var);
                c71.d.contains(new n64("json"));
                arrayList.add(kodVar);
                return new xsf(c4.b(), (vsa) c4.a(vsa.class));
            default:
                zm7 c5 = zm7.c();
                return new iuf(c5.b(), (vsa) c5.a(vsa.class), new duf(zm7.c().b(), (wtf) obj));
        }
    }
}
