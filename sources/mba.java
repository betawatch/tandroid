// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mba implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oba b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ mba(oba obaVar, boolean z, byte b) {
        this.a = b;
        this.b = obaVar;
        this.c = z;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        oba obaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = obaVar.X1;
                if (z) {
                    obaVar.Y1.addAll(list);
                }
                if (obaVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    obaVar.d1(true, true);
                    obaVar.Z0(true);
                    break;
                }
                break;
            default:
                obaVar.U0(z, (Pair) obj);
                break;
        }
    }
}
