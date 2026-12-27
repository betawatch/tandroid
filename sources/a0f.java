// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a0f implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f0f b;
    public final /* synthetic */ f31 c;
    public final /* synthetic */ c d;

    public /* synthetic */ a0f(f0f f0fVar, f31 f31Var, c cVar, byte b) {
        this.a = b;
        this.b = f0fVar;
        this.c = f31Var;
        this.d = cVar;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        f31 f31Var = this.c;
        f0f f0fVar = this.b;
        switch (b) {
            case 0:
                re5 re5Var = (re5) obj;
                String str = (String) obj2;
                f31Var.c(false);
                if (re5Var != null) {
                    m0f m0fVar = new m0f();
                    m0fVar.h = true;
                    ArrayList arrayList = m0fVar.a;
                    arrayList.clear();
                    if (!re5Var.e()) {
                        arrayList.addAll(re5Var.i());
                    }
                    m0fVar.i0();
                    m0fVar.f = new lse(f0fVar, cVar, (byte) 23);
                    f0fVar.presentFragment(m0fVar);
                    break;
                } else {
                    x51.b0(f0fVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                oe5 oe5Var = (oe5) obj;
                String str2 = (String) obj2;
                f31Var.c(false);
                if (oe5Var != null) {
                    if (!f0fVar.f) {
                        f0fVar.e.add(oe5Var);
                        m0f m0fVar2 = new m0f();
                        re5 re5Var2 = oe5Var.b;
                        ArrayList arrayList2 = m0fVar2.a;
                        arrayList2.clear();
                        if (!re5Var2.e()) {
                            arrayList2.addAll(re5Var2.i());
                        }
                        m0fVar2.i0();
                        m0fVar2.f = new yle(f0fVar, cVar, oe5Var, (byte) 20);
                        f0fVar.presentFragment(m0fVar2);
                        break;
                    } else {
                        oe5Var.close();
                        break;
                    }
                } else {
                    x51.b0(f0fVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
