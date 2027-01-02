// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class f56 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u56 b;

    public /* synthetic */ f56(u56 u56Var, byte b) {
        this.a = b;
        this.b = u56Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        u56 u56Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new y06(u56Var, tLObject, (byte) 11));
                break;
            case 1:
                if (dja.b(xfb.b, tLObject)) {
                    pm.h3(u56Var.B2);
                    break;
                }
                break;
            default:
                if (bvbVar == null) {
                    pnd pndVar = (pnd) tLObject;
                    ArrayList arrayList = new ArrayList();
                    int min = Math.min(pndVar.chats.size(), pndVar.dates.size());
                    int i = 0;
                    while (true) {
                        u56 u56Var2 = this.b;
                        if (i >= min) {
                            pm.h3(new g56((Object) u56Var2, (Object) arrayList, min, (Object) pndVar, (byte) 0));
                            break;
                        } else {
                            jlb jlbVar = pndVar.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(u56Var2.a).getCurrentTime() - pndVar.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? md6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? md6.G(currentTime / 30, "Months", new Object[0]) : md6.G(currentTime / 365, "Years", new Object[0]);
                            if (lc2.n0(jlbVar)) {
                                arrayList.add(md6.a0("InactiveChatSignature", null, 2131748853, md6.G(jlbVar.participants_count, "Members", new Object[0]), G));
                            } else if (lc2.T(jlbVar)) {
                                arrayList.add(md6.a0("InactiveChannelSignature", null, 2131748854, G));
                            } else {
                                arrayList.add(md6.a0("InactiveChatSignature", null, 2131748853, md6.G(jlbVar.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
