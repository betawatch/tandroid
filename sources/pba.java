// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pba implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rba b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ pba(rba rbaVar, boolean z, byte b) {
        this.a = b;
        this.b = rbaVar;
        this.c = z;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        rba rbaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = rbaVar.X1;
                if (z) {
                    rbaVar.Y1.addAll(list);
                }
                if (rbaVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    rbaVar.d1(true, true);
                    rbaVar.Z0(true);
                    break;
                }
                break;
            default:
                rbaVar.U0(z, (Pair) obj);
                break;
        }
    }
}
