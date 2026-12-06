// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class u9a implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w9a b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ u9a(w9a w9aVar, boolean z, byte b) {
        this.a = b;
        this.b = w9aVar;
        this.c = z;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        w9a w9aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = w9aVar.X1;
                if (z) {
                    w9aVar.Y1.addAll(list);
                }
                if (w9aVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    w9aVar.d1(true, true);
                    w9aVar.Z0(true);
                    break;
                }
                break;
            default:
                w9aVar.U0(z, (Pair) obj);
                break;
        }
    }
}
