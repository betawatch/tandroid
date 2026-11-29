// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_agent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mc implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nc b;

    public /* synthetic */ mc(nc ncVar, byte b) {
        this.a = b;
        this.b = ncVar;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        nc ncVar = this.b;
        switch (b) {
            case 0:
                TL_agent.settings settingsVar = (TL_agent.settings) obj;
                ncVar.h = -1;
                if (settingsVar != null) {
                    ncVar.e = true;
                    ncVar.a(settingsVar);
                    break;
                }
                break;
            case 1:
                TL_agent.Providers providers = (TL_agent.Providers) obj;
                ArrayList arrayList = ncVar.b;
                ncVar.f = -1;
                if (!(providers instanceof TL_agent.TL_providers)) {
                    if (providers instanceof TL_agent.TL_providersNotModified) {
                        ncVar.g = System.currentTimeMillis();
                        break;
                    }
                } else {
                    ncVar.g = System.currentTimeMillis();
                    TL_agent.TL_providers tL_providers = (TL_agent.TL_providers) providers;
                    ncVar.c = tL_providers.hash;
                    arrayList.clear();
                    arrayList.addAll(tL_providers.providers);
                    ncVar.i();
                    break;
                }
                break;
            case 2:
                TL_agent.settings settingsVar2 = (TL_agent.settings) obj;
                if (settingsVar2 == null) {
                    ncVar.h();
                    break;
                } else {
                    ncVar.a(settingsVar2);
                    break;
                }
            case 3:
                TL_agent.settings settingsVar3 = (TL_agent.settings) obj;
                if (settingsVar3 != null) {
                    ncVar.a(settingsVar3);
                    break;
                }
                break;
            case 4:
                TL_agent.settings settingsVar4 = (TL_agent.settings) obj;
                if (settingsVar4 == null) {
                    ncVar.h();
                    break;
                } else {
                    ncVar.a(settingsVar4);
                    break;
                }
            default:
                TL_agent.settings settingsVar5 = (TL_agent.settings) obj;
                if (settingsVar5 == null) {
                    ncVar.h();
                    break;
                } else {
                    ncVar.a(settingsVar5);
                    break;
                }
        }
    }
}
