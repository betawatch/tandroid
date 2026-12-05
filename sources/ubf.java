// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ubf extends b43 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ubf(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override // b43
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                e9f e9fVar = (e9f) obj;
                al7 c = al7.c();
                return new qaf(c.b(), (hqa) c.a(hqa.class), new w9f(al7.c().b(), e9fVar), e9fVar.a);
            case 1:
                al7 c2 = al7.c();
                return new cef(c2.b(), (hqa) c2.a(hqa.class), new tdf(al7.c().b(), (hdf) obj));
            case 2:
                al7 c3 = al7.c();
                return new xgf(c3.b(), (hqa) c3.a(hqa.class), new lgf(al7.c().b(), (egf) obj));
            case 3:
                al7 c4 = al7.c();
                Context b = al7.c().b();
                ArrayList arrayList = new ArrayList();
                ((gpf) obj).getClass();
                rld rldVar = new rld();
                p61 p61Var = p61.e;
                vcc.b(b);
                vcc.a().c(p61Var);
                p61.d.contains(new r54("json"));
                arrayList.add(rldVar);
                return new dqf(c4.b(), (hqa) c4.a(hqa.class));
            default:
                al7 c5 = al7.c();
                return new orf(c5.b(), (hqa) c5.a(hqa.class), new jrf(al7.c().b(), (crf) obj));
        }
    }
}
