// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class kfd implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pfd b;
    public final /* synthetic */ j31 c;
    public final /* synthetic */ c d;

    public /* synthetic */ kfd(pfd pfdVar, j31 j31Var, c cVar, byte b) {
        this.a = b;
        this.b = pfdVar;
        this.c = j31Var;
        this.d = cVar;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        j31 j31Var = this.c;
        pfd pfdVar = this.b;
        switch (b) {
            case 0:
                ue5 ue5Var = (ue5) obj;
                String str = (String) obj2;
                j31Var.c(false);
                if (ue5Var != null) {
                    wfd wfdVar = new wfd();
                    wfdVar.h = true;
                    ArrayList arrayList = wfdVar.a;
                    arrayList.clear();
                    if (!ue5Var.e()) {
                        arrayList.addAll(ue5Var.i());
                    }
                    wfdVar.h0();
                    wfdVar.f = new l9d(pfdVar, cVar, (byte) 21);
                    pfdVar.presentFragment(wfdVar);
                    break;
                } else {
                    b61.b0(pfdVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                re5 re5Var = (re5) obj;
                String str2 = (String) obj2;
                j31Var.c(false);
                if (re5Var != null) {
                    if (!pfdVar.f) {
                        pfdVar.e.add(re5Var);
                        wfd wfdVar2 = new wfd();
                        ue5 ue5Var2 = re5Var.b;
                        ArrayList arrayList2 = wfdVar2.a;
                        arrayList2.clear();
                        if (!ue5Var2.e()) {
                            arrayList2.addAll(ue5Var2.i());
                        }
                        wfdVar2.h0();
                        wfdVar2.f = new l1d(pfdVar, cVar, re5Var, (byte) 19);
                        pfdVar.presentFragment(wfdVar2);
                        break;
                    } else {
                        re5Var.close();
                        break;
                    }
                } else {
                    b61.b0(pfdVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
