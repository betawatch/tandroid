// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zca b;

    public /* synthetic */ sca(zca zcaVar, byte b) {
        this.a = b;
        this.b = zcaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zca zcaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = zcaVar.d;
                gk4.I(i).A(arrayList);
                gk4.I(i).S(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    gk4.I(i);
                    if (gk4.P(((hh7) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((hh7) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    gk4.I(i);
                    if (!gk4.P(((hh7) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((hh7) arrayList2.get(i3));
                    }
                }
                an.h3(new dg9((Object) zcaVar, arrayList3, (Object) arrayList4, (byte) 20));
                break;
            default:
                e eVar = zcaVar.K;
                eVar.showDialog(new w09(eVar, 2, false));
                break;
        }
    }
}
