// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m7a implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o7a b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ m7a(o7a o7aVar, boolean z, byte b) {
        this.a = b;
        this.b = o7aVar;
        this.c = z;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        o7a o7aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = o7aVar.X1;
                if (z) {
                    o7aVar.Y1.addAll(list);
                }
                if (o7aVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    o7aVar.d1(true, true);
                    o7aVar.Z0(true);
                    break;
                }
                break;
            default:
                o7aVar.U0(z, (Pair) obj);
                break;
        }
    }
}
