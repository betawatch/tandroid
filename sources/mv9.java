// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rv9 b;

    public /* synthetic */ mv9(rv9 rv9Var, byte b) {
        this.a = b;
        this.b = rv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rv9 rv9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = rv9Var.d;
                sc4.I(i).A(arrayList);
                sc4.I(i).S(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    sc4.I(i);
                    if (sc4.P(((n57) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((n57) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    sc4.I(i);
                    if (!sc4.P(((n57) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((n57) arrayList2.get(i3));
                    }
                }
                pm.h3(new qv8(rv9Var, arrayList3, arrayList4, (byte) 22));
                break;
            default:
                e eVar = rv9Var.K;
                eVar.showDialog(new gn8(eVar, 2, false));
                break;
        }
    }
}
