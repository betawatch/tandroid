// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c5a implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e5a b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ c5a(e5a e5aVar, boolean z, byte b) {
        this.a = b;
        this.b = e5aVar;
        this.c = z;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        e5a e5aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = e5aVar.b2;
                if (z) {
                    e5aVar.c2.addAll(list);
                }
                if (e5aVar.m2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    e5aVar.j1(true, true);
                    e5aVar.f1(true);
                    break;
                }
                break;
            default:
                e5aVar.a1(z, (Pair) obj);
                break;
        }
    }
}
