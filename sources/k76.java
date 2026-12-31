// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class k76 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z76 b;

    public /* synthetic */ k76(z76 z76Var, byte b) {
        this.a = b;
        this.b = z76Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        z76 z76Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new b36(z76Var, tLObject, (byte) 11));
                break;
            case 1:
                if (loa.d(flb.b, tLObject)) {
                    pm.h3(z76Var.B2);
                    break;
                }
                break;
            default:
                if (jxbVar == null) {
                    knd kndVar = (knd) tLObject;
                    ArrayList arrayList = new ArrayList();
                    int min = Math.min(kndVar.chats.size(), kndVar.dates.size());
                    int i = 0;
                    while (true) {
                        z76 z76Var2 = this.b;
                        if (i >= min) {
                            pm.h3(new l76((Object) z76Var2, (Object) arrayList, min, (Object) kndVar, (byte) 0));
                            break;
                        } else {
                            iqb iqbVar = kndVar.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(z76Var2.a).getCurrentTime() - kndVar.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? rf6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? rf6.G(currentTime / 30, "Months", new Object[0]) : rf6.G(currentTime / 365, "Years", new Object[0]);
                            if (gd2.n0(iqbVar)) {
                                arrayList.add(rf6.a0("InactiveChatSignature", null, 2131748853, rf6.G(iqbVar.participants_count, "Members", new Object[0]), G));
                            } else if (gd2.T(iqbVar)) {
                                arrayList.add(rf6.a0("InactiveChannelSignature", null, 2131748854, G));
                            } else {
                                arrayList.add(rf6.a0("InactiveChatSignature", null, 2131748853, rf6.G(iqbVar.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
