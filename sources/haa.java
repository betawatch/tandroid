// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class haa implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jaa b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ haa(jaa jaaVar, boolean z, byte b) {
        this.a = b;
        this.b = jaaVar;
        this.c = z;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = jaaVar.X1;
                if (z) {
                    jaaVar.Y1.addAll(list);
                }
                if (jaaVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    jaaVar.d1(true, true);
                    jaaVar.Z0(true);
                    break;
                }
                break;
            default:
                jaaVar.U0(z, (Pair) obj);
                break;
        }
    }
}
