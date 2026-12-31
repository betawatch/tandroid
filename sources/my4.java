// default package

import java.util.ArrayList;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class my4 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yjf b;

    public /* synthetic */ my4(yjf yjfVar, byte b) {
        this.a = b;
        this.b = yjfVar;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        yjf yjfVar = this.b;
        switch (b) {
            case 0:
                krd krdVar = (krd) obj;
                if (krdVar == null) {
                    yjfVar.a(null);
                    break;
                } else {
                    yjfVar.a(krdVar.attributes);
                    break;
                }
            case 1:
                int i = LocalTranslate.a;
                yjfVar.a((String) obj);
                break;
            default:
                cnd cndVar = (cnd) obj;
                if (!(cndVar instanceof dnd)) {
                    yjfVar.a(new ArrayList());
                    break;
                } else {
                    yjfVar.a(((dnd) cndVar).sets);
                    break;
                }
        }
    }
}
