// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_agent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pc implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qc b;

    public /* synthetic */ pc(qc qcVar, byte b) {
        this.a = b;
        this.b = qcVar;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        qc qcVar = this.b;
        switch (b) {
            case 0:
                TL_agent.settings settingsVar = (TL_agent.settings) obj;
                qcVar.h = -1;
                if (settingsVar != null) {
                    qcVar.e = true;
                    qcVar.a(settingsVar);
                    break;
                }
                break;
            case 1:
                wgc wgcVar = (wgc) obj;
                ArrayList arrayList = qcVar.b;
                qcVar.f = -1;
                if (!(wgcVar instanceof xgc)) {
                    if (wgcVar instanceof ygc) {
                        qcVar.g = System.currentTimeMillis();
                        break;
                    }
                } else {
                    qcVar.g = System.currentTimeMillis();
                    xgc xgcVar = (xgc) wgcVar;
                    qcVar.c = xgcVar.hash;
                    arrayList.clear();
                    arrayList.addAll(xgcVar.providers);
                    qcVar.i();
                    break;
                }
                break;
            case 2:
                TL_agent.settings settingsVar2 = (TL_agent.settings) obj;
                if (settingsVar2 == null) {
                    qcVar.h();
                    break;
                } else {
                    qcVar.a(settingsVar2);
                    break;
                }
            case 3:
                TL_agent.settings settingsVar3 = (TL_agent.settings) obj;
                if (settingsVar3 == null) {
                    qcVar.h();
                    break;
                } else {
                    qcVar.a(settingsVar3);
                    break;
                }
            case 4:
                TL_agent.settings settingsVar4 = (TL_agent.settings) obj;
                if (settingsVar4 != null) {
                    qcVar.a(settingsVar4);
                    break;
                }
                break;
            default:
                TL_agent.settings settingsVar5 = (TL_agent.settings) obj;
                if (settingsVar5 == null) {
                    qcVar.h();
                    break;
                } else {
                    qcVar.a(settingsVar5);
                    break;
                }
        }
    }
}
