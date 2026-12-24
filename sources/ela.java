// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ela implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gla b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ ela(gla glaVar, boolean z, byte b) {
        this.a = b;
        this.b = glaVar;
        this.c = z;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        gla glaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = glaVar.a2;
                if (z) {
                    glaVar.b2.addAll(list);
                }
                if (glaVar.l2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    glaVar.e1(true, true);
                    glaVar.a1(true);
                    break;
                }
                break;
            default:
                glaVar.V0(z, (Pair) obj);
                break;
        }
    }
}
