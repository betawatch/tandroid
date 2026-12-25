// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class dka implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fka b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ dka(fka fkaVar, boolean z, byte b) {
        this.a = b;
        this.b = fkaVar;
        this.c = z;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        fka fkaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = fkaVar.a2;
                if (z) {
                    fkaVar.b2.addAll(list);
                }
                if (fkaVar.l2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    fkaVar.e1(true, true);
                    fkaVar.a1(true);
                    break;
                }
                break;
            default:
                fkaVar.V0(z, (Pair) obj);
                break;
        }
    }
}
