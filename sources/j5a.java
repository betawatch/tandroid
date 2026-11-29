// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j5a implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l5a b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ j5a(l5a l5aVar, boolean z, byte b) {
        this.a = b;
        this.b = l5aVar;
        this.c = z;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        l5a l5aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = l5aVar.b2;
                if (z) {
                    l5aVar.c2.addAll(list);
                }
                if (l5aVar.m2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    l5aVar.j1(true, true);
                    l5aVar.f1(true);
                    break;
                }
                break;
            default:
                l5aVar.a1(z, (Pair) obj);
                break;
        }
    }
}
