// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class jzc implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nzc b;
    public final /* synthetic */ j11 c;
    public final /* synthetic */ c d;

    public /* synthetic */ jzc(nzc nzcVar, j11 j11Var, c cVar, byte b) {
        this.a = b;
        this.b = nzcVar;
        this.c = j11Var;
        this.d = cVar;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        j11 j11Var = this.c;
        nzc nzcVar = this.b;
        switch (b) {
            case 0:
                m65 m65Var = (m65) obj;
                String str = (String) obj2;
                j11Var.c(false);
                if (m65Var != null) {
                    vzc vzcVar = new vzc();
                    vzcVar.h = true;
                    ArrayList arrayList = vzcVar.a;
                    arrayList.clear();
                    if (!m65Var.d()) {
                        arrayList.addAll(m65Var.f());
                    }
                    vzcVar.a0();
                    vzcVar.f = new jmc(nzcVar, cVar, (byte) 29);
                    nzcVar.presentFragment(vzcVar);
                    break;
                } else {
                    b41.b0(nzcVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                j65 j65Var = (j65) obj;
                String str2 = (String) obj2;
                j11Var.c(false);
                if (j65Var != null) {
                    if (!nzcVar.f) {
                        nzcVar.e.add(j65Var);
                        vzc vzcVar2 = new vzc();
                        m65 m65Var2 = j65Var.b;
                        ArrayList arrayList2 = vzcVar2.a;
                        arrayList2.clear();
                        if (!m65Var2.d()) {
                            arrayList2.addAll(m65Var2.f());
                        }
                        vzcVar2.a0();
                        vzcVar2.f = new lyc(nzcVar, cVar, j65Var, (byte) 4);
                        nzcVar.presentFragment(vzcVar2);
                        break;
                    } else {
                        j65Var.close();
                        break;
                    }
                } else {
                    b41.b0(nzcVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
