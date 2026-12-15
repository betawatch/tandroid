// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class def extends x43 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ def(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override // x43
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                nbf nbfVar = (nbf) obj;
                wm7 c = wm7.c();
                return new zcf(c.b(), (ssa) c.a(ssa.class), new fcf(wm7.c().b(), nbfVar), nbfVar.a);
            case 1:
                wm7 c2 = wm7.c();
                return new lgf(c2.b(), (ssa) c2.a(ssa.class), new cgf(wm7.c().b(), (qff) obj));
            case 2:
                wm7 c3 = wm7.c();
                return new gjf(c3.b(), (ssa) c3.a(ssa.class), new uif(wm7.c().b(), (nif) obj));
            case 3:
                wm7 c4 = wm7.c();
                Context b = wm7.c().b();
                ArrayList arrayList = new ArrayList();
                ((qrf) obj).getClass();
                bod bodVar = new bod();
                c71 c71Var = c71.e;
                ifc.b(b);
                ifc.a().c(c71Var);
                c71.d.contains(new l64("json"));
                arrayList.add(bodVar);
                return new nsf(c4.b(), (ssa) c4.a(ssa.class));
            default:
                wm7 c5 = wm7.c();
                return new ytf(c5.b(), (ssa) c5.a(ssa.class), new ttf(wm7.c().b(), (mtf) obj));
        }
    }
}
