// default package

import android.content.Context;
import android.content.DialogInterface;
import java.util.ArrayList;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ii(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                Context context = (Context) obj3;
                ua3 ua3Var = (ua3) obj2;
                hi hiVar = (hi) obj;
                int i2 = ((int[]) obj4)[i];
                if (i2 != 100) {
                    hiVar.a(Integer.valueOf(i2), "");
                    break;
                } else {
                    new rk(context, i2, ua3Var, hiVar).show();
                    break;
                }
            default:
                p pVar = (p) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                ij8 ij8Var = new ij8(pVar, (Runnable) obj3);
                s6c s6cVar = pVar.C0;
                int i3 = (s6cVar == null && pVar.B0 == null) ? 0 : 1;
                if ((s6cVar == null && pVar.B0 == null) || i != 0) {
                    if (i >= i3 && i < arrayList.size() + i3) {
                        s6c s6cVar2 = (s6c) arrayList.get(i - i3);
                        pVar.C0 = s6cVar2;
                        ij8Var.d(null, s6cVar2.title, true, null, s6cVar2);
                        break;
                    } else if (i >= arrayList2.size() - 1) {
                        if (i == arrayList2.size() - 1) {
                            p pVar2 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 2, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                            pVar2.g1 = pVar.g1;
                            pVar2.h1 = pVar.h1;
                            pVar2.X = ij8Var;
                            pVar.presentFragment(pVar2);
                            break;
                        }
                    } else {
                        r6c r6cVar = pVar.G0.additional_methods.get((i - arrayList.size()) - i3);
                        p pVar3 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 2, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                        pVar3.g1 = pVar.g1;
                        pVar3.h1 = pVar.h1;
                        pVar3.J0 = r6cVar;
                        pVar3.X = ij8Var;
                        pVar.presentFragment(pVar3);
                        break;
                    }
                }
                break;
        }
    }
}
