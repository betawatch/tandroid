// default package

import java.util.ArrayList;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sw4 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjf b;

    public /* synthetic */ sw4(xjf xjfVar, byte b) {
        this.a = b;
        this.b = xjfVar;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        xjf xjfVar = this.b;
        switch (b) {
            case 0:
                prd prdVar = (prd) obj;
                if (prdVar == null) {
                    xjfVar.a(null);
                    break;
                } else {
                    xjfVar.a(prdVar.attributes);
                    break;
                }
            case 1:
                int i = LocalTranslate.a;
                xjfVar.a((String) obj);
                break;
            default:
                hnd hndVar = (hnd) obj;
                if (!(hndVar instanceof ind)) {
                    xjfVar.a(new ArrayList());
                    break;
                } else {
                    xjfVar.a(((ind) hndVar).sets);
                    break;
                }
        }
    }
}
