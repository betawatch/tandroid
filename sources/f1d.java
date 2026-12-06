// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class f1d implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j1d b;
    public final /* synthetic */ p11 c;
    public final /* synthetic */ c d;

    public /* synthetic */ f1d(j1d j1dVar, p11 p11Var, c cVar, byte b) {
        this.a = b;
        this.b = j1dVar;
        this.c = p11Var;
        this.d = cVar;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        p11 p11Var = this.c;
        j1d j1dVar = this.b;
        switch (b) {
            case 0:
                b75 b75Var = (b75) obj;
                String str = (String) obj2;
                p11Var.c(false);
                if (b75Var != null) {
                    q1d q1dVar = new q1d();
                    q1dVar.h = true;
                    ArrayList arrayList = q1dVar.a;
                    arrayList.clear();
                    if (!b75Var.d()) {
                        arrayList.addAll(b75Var.f());
                    }
                    q1dVar.a0();
                    q1dVar.f = new pxc(j1dVar, cVar, (byte) 10);
                    j1dVar.presentFragment(q1dVar);
                    break;
                } else {
                    h41.b0(j1dVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                y65 y65Var = (y65) obj;
                String str2 = (String) obj2;
                p11Var.c(false);
                if (y65Var != null) {
                    if (!j1dVar.f) {
                        j1dVar.e.add(y65Var);
                        q1d q1dVar2 = new q1d();
                        b75 b75Var2 = y65Var.b;
                        ArrayList arrayList2 = q1dVar2.a;
                        arrayList2.clear();
                        if (!b75Var2.d()) {
                            arrayList2.addAll(b75Var2.f());
                        }
                        q1dVar2.a0();
                        q1dVar2.f = new azc(j1dVar, cVar, y65Var, (byte) 6);
                        j1dVar.presentFragment(q1dVar2);
                        break;
                    } else {
                        y65Var.close();
                        break;
                    }
                } else {
                    h41.b0(j1dVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
