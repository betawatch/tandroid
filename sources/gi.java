// default package

import android.content.Context;
import android.content.DialogInterface;
import java.util.ArrayList;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gi(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                y73 y73Var = (y73) obj2;
                fi fiVar = (fi) obj;
                int i2 = ((int[]) obj4)[i];
                if (i2 != 100) {
                    fiVar.a(Integer.valueOf(i2), "");
                    break;
                } else {
                    new gk(context, i2, y73Var, fiVar).show();
                    break;
                }
            default:
                m mVar = (m) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                ey3 ey3Var = new ey3(mVar, (Runnable) obj3, false, (byte) 23);
                tkc tkcVar = mVar.C0;
                int i3 = (tkcVar == null && mVar.B0 == null) ? 0 : 1;
                if ((tkcVar == null && mVar.B0 == null) || i != 0) {
                    if (i >= i3 && i < arrayList.size() + i3) {
                        tkc tkcVar2 = (tkc) arrayList.get(i - i3);
                        mVar.C0 = tkcVar2;
                        ey3Var.v(null, tkcVar2.title, true, null, tkcVar2);
                        break;
                    } else if (i >= arrayList2.size() - 1) {
                        if (i == arrayList2.size() - 1) {
                            m mVar2 = new m(mVar.f1, mVar.G0, mVar.R0, mVar.S0, 2, mVar.I0, mVar.K0, mVar.L0, null, mVar.B0, mVar.M0, mVar.Y0, null, mVar.v0, mVar.a1);
                            mVar2.g1 = mVar.g1;
                            mVar2.h1 = mVar.h1;
                            mVar2.X = ey3Var;
                            mVar.presentFragment(mVar2);
                            break;
                        }
                    } else {
                        rkc rkcVar = mVar.G0.additional_methods.get((i - arrayList.size()) - i3);
                        m mVar3 = new m(mVar.f1, mVar.G0, mVar.R0, mVar.S0, 2, mVar.I0, mVar.K0, mVar.L0, null, mVar.B0, mVar.M0, mVar.Y0, null, mVar.v0, mVar.a1);
                        mVar3.g1 = mVar.g1;
                        mVar3.h1 = mVar.h1;
                        mVar3.J0 = rkcVar;
                        mVar3.X = ey3Var;
                        mVar.presentFragment(mVar3);
                        break;
                    }
                }
                break;
        }
    }
}
