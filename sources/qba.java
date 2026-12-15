// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qba implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sba b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ qba(sba sbaVar, boolean z, byte b) {
        this.a = b;
        this.b = sbaVar;
        this.c = z;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        sba sbaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = sbaVar.X1;
                if (z) {
                    sbaVar.Y1.addAll(list);
                }
                if (sbaVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    sbaVar.d1(true, true);
                    sbaVar.Z0(true);
                    break;
                }
                break;
            default:
                sbaVar.U0(z, (Pair) obj);
                break;
        }
    }
}
