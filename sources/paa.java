// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class paa implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ raa b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ paa(raa raaVar, boolean z, byte b) {
        this.a = b;
        this.b = raaVar;
        this.c = z;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        raa raaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = raaVar.X1;
                if (z) {
                    raaVar.Y1.addAll(list);
                }
                if (raaVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    raaVar.d1(true, true);
                    raaVar.Z0(true);
                    break;
                }
                break;
            default:
                raaVar.U0(z, (Pair) obj);
                break;
        }
    }
}
