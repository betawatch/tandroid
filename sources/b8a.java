// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b8a implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d8a b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ b8a(d8a d8aVar, boolean z, byte b) {
        this.a = b;
        this.b = d8aVar;
        this.c = z;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        d8a d8aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = d8aVar.X1;
                if (z) {
                    d8aVar.Y1.addAll(list);
                }
                if (d8aVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    d8aVar.d1(true, true);
                    d8aVar.Z0(true);
                    break;
                }
                break;
            default:
                d8aVar.U0(z, (Pair) obj);
                break;
        }
    }
}
