// default package

import android.content.Context;
import android.content.DialogInterface;
import java.util.ArrayList;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ji implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ji(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                j63 j63Var = (j63) obj2;
                ii iiVar = (ii) obj;
                int i2 = ((int[]) obj4)[i];
                if (i2 != 100) {
                    iiVar.a(Integer.valueOf(i2), "");
                    break;
                } else {
                    new ik(context, i2, j63Var, iiVar).show();
                    break;
                }
            default:
                m mVar = (m) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                oj3 oj3Var = new oj3(mVar, (Runnable) obj3, (byte) 25);
                anc ancVar = mVar.C0;
                int i3 = (ancVar == null && mVar.B0 == null) ? 0 : 1;
                if ((ancVar == null && mVar.B0 == null) || i != 0) {
                    if (i >= i3 && i < arrayList.size() + i3) {
                        anc ancVar2 = (anc) arrayList.get(i - i3);
                        mVar.C0 = ancVar2;
                        oj3Var.R(null, ancVar2.title, true, null, ancVar2);
                        break;
                    } else if (i >= arrayList2.size() - 1) {
                        if (i == arrayList2.size() - 1) {
                            m mVar2 = new m(mVar.f1, mVar.G0, mVar.R0, mVar.S0, 2, mVar.I0, mVar.K0, mVar.L0, null, mVar.B0, mVar.M0, mVar.Y0, null, mVar.v0, mVar.a1);
                            mVar2.g1 = mVar.g1;
                            mVar2.h1 = mVar.h1;
                            mVar2.X = oj3Var;
                            mVar.presentFragment(mVar2);
                            break;
                        }
                    } else {
                        ymc ymcVar = mVar.G0.additional_methods.get((i - arrayList.size()) - i3);
                        m mVar3 = new m(mVar.f1, mVar.G0, mVar.R0, mVar.S0, 2, mVar.I0, mVar.K0, mVar.L0, null, mVar.B0, mVar.M0, mVar.Y0, null, mVar.v0, mVar.a1);
                        mVar3.g1 = mVar.g1;
                        mVar3.h1 = mVar.h1;
                        mVar3.J0 = ymcVar;
                        mVar3.X = oj3Var;
                        mVar.presentFragment(mVar3);
                        break;
                    }
                }
                break;
        }
    }
}
