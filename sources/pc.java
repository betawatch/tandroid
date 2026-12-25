// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_agent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pc implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qc b;

    public /* synthetic */ pc(qc qcVar, byte b) {
        this.a = b;
        this.b = qcVar;
    }

    @Override // vwc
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
                TL_agent.Providers providers = (TL_agent.Providers) obj;
                ArrayList arrayList = qcVar.b;
                qcVar.f = -1;
                if (!(providers instanceof TL_agent.TL_providers)) {
                    if (providers instanceof TL_agent.TL_providersNotModified) {
                        qcVar.g = System.currentTimeMillis();
                        break;
                    }
                } else {
                    qcVar.g = System.currentTimeMillis();
                    TL_agent.TL_providers tL_providers = (TL_agent.TL_providers) providers;
                    qcVar.c = tL_providers.hash;
                    arrayList.clear();
                    arrayList.addAll(tL_providers.providers);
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
                if (settingsVar3 != null) {
                    qcVar.a(settingsVar3);
                    break;
                }
                break;
            case 4:
                TL_agent.settings settingsVar4 = (TL_agent.settings) obj;
                if (settingsVar4 == null) {
                    qcVar.h();
                    break;
                } else {
                    qcVar.a(settingsVar4);
                    break;
                }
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
