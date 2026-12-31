// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class n6a implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q6a b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ n6a(q6a q6aVar, boolean z, byte b) {
        this.a = b;
        this.b = q6aVar;
        this.c = z;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        q6a q6aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = q6aVar.a2;
                if (z) {
                    q6aVar.b2.addAll(list);
                }
                if (q6aVar.l2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    q6aVar.e1(true, true);
                    q6aVar.a1(true);
                    break;
                }
                break;
            default:
                q6aVar.V0(z, (Pair) obj);
                break;
        }
    }
}
