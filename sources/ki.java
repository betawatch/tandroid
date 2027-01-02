// default package

import android.content.Context;
import android.content.DialogInterface;
import java.util.ArrayList;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ki implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ki(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                e53 e53Var = (e53) obj2;
                ji jiVar = (ji) obj;
                int i2 = ((int[]) obj4)[i];
                if (i2 != 100) {
                    jiVar.a(Integer.valueOf(i2), "");
                    break;
                } else {
                    new ik(context, i2, e53Var, jiVar).show();
                    break;
                }
            default:
                m mVar = (m) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                cu3 cu3Var = new cu3(mVar, (Runnable) obj3, (byte) 26);
                xlc xlcVar = mVar.C0;
                int i3 = (xlcVar == null && mVar.B0 == null) ? 0 : 1;
                if ((xlcVar == null && mVar.B0 == null) || i != 0) {
                    if (i >= i3 && i < arrayList.size() + i3) {
                        xlc xlcVar2 = (xlc) arrayList.get(i - i3);
                        mVar.C0 = xlcVar2;
                        cu3Var.A(null, xlcVar2.title, true, null, xlcVar2);
                        break;
                    } else if (i >= arrayList2.size() - 1) {
                        if (i == arrayList2.size() - 1) {
                            m mVar2 = new m(mVar.f1, mVar.G0, mVar.R0, mVar.S0, 2, mVar.I0, mVar.K0, mVar.L0, null, mVar.B0, mVar.M0, mVar.Y0, null, mVar.v0, mVar.a1);
                            mVar2.g1 = mVar.g1;
                            mVar2.h1 = mVar.h1;
                            mVar2.X = cu3Var;
                            mVar.presentFragment(mVar2);
                            break;
                        }
                    } else {
                        vlc vlcVar = mVar.G0.additional_methods.get((i - arrayList.size()) - i3);
                        m mVar3 = new m(mVar.f1, mVar.G0, mVar.R0, mVar.S0, 2, mVar.I0, mVar.K0, mVar.L0, null, mVar.B0, mVar.M0, mVar.Y0, null, mVar.v0, mVar.a1);
                        mVar3.g1 = mVar.g1;
                        mVar3.h1 = mVar.h1;
                        mVar3.J0 = vlcVar;
                        mVar3.X = cu3Var;
                        mVar.presentFragment(mVar3);
                        break;
                    }
                }
                break;
        }
    }
}
