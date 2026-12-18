// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eed implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jed b;
    public final /* synthetic */ k21 c;
    public final /* synthetic */ c d;

    public /* synthetic */ eed(jed jedVar, k21 k21Var, c cVar, byte b) {
        this.a = b;
        this.b = jedVar;
        this.c = k21Var;
        this.d = cVar;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        k21 k21Var = this.c;
        jed jedVar = this.b;
        switch (b) {
            case 0:
                pd5 pd5Var = (pd5) obj;
                String str = (String) obj2;
                k21Var.c(false);
                if (pd5Var != null) {
                    red redVar = new red();
                    redVar.h = true;
                    ArrayList arrayList = redVar.a;
                    arrayList.clear();
                    if (!pd5Var.d()) {
                        arrayList.addAll(pd5Var.h());
                    }
                    redVar.h0();
                    redVar.f = new mad(jedVar, cVar, (byte) 12);
                    jedVar.presentFragment(redVar);
                    break;
                } else {
                    d51.b0(jedVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                md5 md5Var = (md5) obj;
                String str2 = (String) obj2;
                k21Var.c(false);
                if (md5Var != null) {
                    if (!jedVar.f) {
                        jedVar.e.add(md5Var);
                        red redVar2 = new red();
                        pd5 pd5Var2 = md5Var.b;
                        ArrayList arrayList2 = redVar2.a;
                        arrayList2.clear();
                        if (!pd5Var2.d()) {
                            arrayList2.addAll(pd5Var2.h());
                        }
                        redVar2.h0();
                        redVar2.f = new i4d(jedVar, cVar, md5Var, (byte) 14);
                        jedVar.presentFragment(redVar2);
                        break;
                    } else {
                        md5Var.close();
                        break;
                    }
                } else {
                    d51.b0(jedVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
