// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n7a implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p7a b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ n7a(p7a p7aVar, boolean z, byte b) {
        this.a = b;
        this.b = p7aVar;
        this.c = z;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        p7a p7aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = p7aVar.X1;
                if (z) {
                    p7aVar.Y1.addAll(list);
                }
                if (p7aVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    p7aVar.d1(true, true);
                    p7aVar.Z0(true);
                    break;
                }
                break;
            default:
                p7aVar.U0(z, (Pair) obj);
                break;
        }
    }
}
