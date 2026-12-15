// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sba implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uba b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ sba(uba ubaVar, boolean z, byte b) {
        this.a = b;
        this.b = ubaVar;
        this.c = z;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        uba ubaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = ubaVar.X1;
                if (z) {
                    ubaVar.Y1.addAll(list);
                }
                if (ubaVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    ubaVar.d1(true, true);
                    ubaVar.Z0(true);
                    break;
                }
                break;
            default:
                ubaVar.U0(z, (Pair) obj);
                break;
        }
    }
}
