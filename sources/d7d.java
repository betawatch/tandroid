// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d7d implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h7d b;
    public final /* synthetic */ r11 c;
    public final /* synthetic */ c d;

    public /* synthetic */ d7d(h7d h7dVar, r11 r11Var, c cVar, byte b) {
        this.a = b;
        this.b = h7dVar;
        this.c = r11Var;
        this.d = cVar;
    }

    @Override // vpc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        r11 r11Var = this.c;
        h7d h7dVar = this.b;
        switch (b) {
            case 0:
                j95 j95Var = (j95) obj;
                String str = (String) obj2;
                r11Var.c(false);
                if (j95Var != null) {
                    o7d o7dVar = new o7d();
                    o7dVar.h = true;
                    ArrayList arrayList = o7dVar.a;
                    arrayList.clear();
                    if (!j95Var.e()) {
                        arrayList.addAll(j95Var.g());
                    }
                    o7dVar.a0();
                    o7dVar.f = new c5d(h7dVar, cVar, (byte) 7);
                    h7dVar.presentFragment(o7dVar);
                    break;
                } else {
                    j41.b0(h7dVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                g95 g95Var = (g95) obj;
                String str2 = (String) obj2;
                r11Var.c(false);
                if (g95Var != null) {
                    if (!h7dVar.f) {
                        h7dVar.e.add(g95Var);
                        o7d o7dVar2 = new o7d();
                        j95 j95Var2 = g95Var.b;
                        ArrayList arrayList2 = o7dVar2.a;
                        arrayList2.clear();
                        if (!j95Var2.e()) {
                            arrayList2.addAll(j95Var2.g());
                        }
                        o7dVar2.a0();
                        o7dVar2.f = new ptc(h7dVar, cVar, g95Var, (byte) 19);
                        h7dVar.presentFragment(o7dVar2);
                        break;
                    } else {
                        g95Var.close();
                        break;
                    }
                } else {
                    j41.b0(h7dVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
