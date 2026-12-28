// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class taa implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ waa b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ taa(waa waaVar, boolean z, byte b) {
        this.a = b;
        this.b = waaVar;
        this.c = z;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        waa waaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = waaVar.a2;
                if (z) {
                    waaVar.b2.addAll(list);
                }
                if (waaVar.l2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    waaVar.e1(true, true);
                    waaVar.a1(true);
                    break;
                }
                break;
            default:
                waaVar.V0(z, (Pair) obj);
                break;
        }
    }
}
