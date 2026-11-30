// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j6a implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l6a b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ j6a(l6a l6aVar, boolean z, byte b) {
        this.a = b;
        this.b = l6aVar;
        this.c = z;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        l6a l6aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = l6aVar.b2;
                if (z) {
                    l6aVar.c2.addAll(list);
                }
                if (l6aVar.m2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    l6aVar.j1(true, true);
                    l6aVar.f1(true);
                    break;
                }
                break;
            default:
                l6aVar.a1(z, (Pair) obj);
                break;
        }
    }
}
