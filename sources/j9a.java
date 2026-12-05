// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j9a implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l9a b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ j9a(l9a l9aVar, boolean z, byte b) {
        this.a = b;
        this.b = l9aVar;
        this.c = z;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        l9a l9aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = l9aVar.X1;
                if (z) {
                    l9aVar.Y1.addAll(list);
                }
                if (l9aVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    l9aVar.d1(true, true);
                    l9aVar.Z0(true);
                    break;
                }
                break;
            default:
                l9aVar.U0(z, (Pair) obj);
                break;
        }
    }
}
