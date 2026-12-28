// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nqf implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sqf b;
    public final /* synthetic */ d21 c;
    public final /* synthetic */ c d;

    public /* synthetic */ nqf(sqf sqfVar, d21 d21Var, c cVar, byte b) {
        this.a = b;
        this.b = sqfVar;
        this.c = d21Var;
        this.d = cVar;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        d21 d21Var = this.c;
        sqf sqfVar = this.b;
        switch (b) {
            case 0:
                oa5 oa5Var = (oa5) obj;
                String str = (String) obj2;
                d21Var.c(false);
                if (oa5Var != null) {
                    zqf zqfVar = new zqf();
                    zqfVar.h = true;
                    ArrayList arrayList = zqfVar.a;
                    arrayList.clear();
                    if (!oa5Var.e()) {
                        arrayList.addAll(oa5Var.i());
                    }
                    zqfVar.i0();
                    zqfVar.f = new qkf(sqfVar, cVar, (byte) 20);
                    sqfVar.presentFragment(zqfVar);
                    break;
                } else {
                    u41.b0(sqfVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                la5 la5Var = (la5) obj;
                String str2 = (String) obj2;
                d21Var.c(false);
                if (la5Var != null) {
                    if (!sqfVar.f) {
                        sqfVar.e.add(la5Var);
                        zqf zqfVar2 = new zqf();
                        oa5 oa5Var2 = la5Var.b;
                        ArrayList arrayList2 = zqfVar2.a;
                        arrayList2.clear();
                        if (!oa5Var2.e()) {
                            arrayList2.addAll(oa5Var2.i());
                        }
                        zqfVar2.i0();
                        zqfVar2.f = new ocf(sqfVar, cVar, la5Var, (byte) 19);
                        sqfVar.presentFragment(zqfVar2);
                        break;
                    } else {
                        la5Var.close();
                        break;
                    }
                } else {
                    u41.b0(sqfVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
