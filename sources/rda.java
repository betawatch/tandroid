// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yda b;

    public /* synthetic */ rda(yda ydaVar, byte b) {
        this.a = b;
        this.b = ydaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yda ydaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = ydaVar.d;
                hk4.I(i).A(arrayList);
                hk4.I(i).S(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    hk4.I(i);
                    if (hk4.P(((vh7) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((vh7) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    hk4.I(i);
                    if (!hk4.P(((vh7) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((vh7) arrayList2.get(i3));
                    }
                }
                an.h3(new zc9(ydaVar, arrayList3, arrayList4, (byte) 21));
                break;
            default:
                e eVar = ydaVar.K;
                eVar.showDialog(new w19(eVar, 2, false));
                break;
        }
    }
}
