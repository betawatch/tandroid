// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class fm9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ om9 e;

    public fm9(om9 om9Var, int i, int i2, int i3, int i4) {
        this.e = om9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final trc a() {
        om9 om9Var = this.e;
        ArrayList arrayList = om9Var.w3;
        int i = this.a;
        hm0 hm0Var = (hm0) arrayList.get(i);
        ArrayList arrayList2 = om9Var.w3;
        int i2 = this.b;
        hm0 hm0Var2 = (hm0) arrayList2.get(i2);
        wjc wjcVar = hm0Var.b;
        wjc wjcVar2 = hm0Var2.b;
        int i3 = this.d;
        wjc T4 = om9Var.T4(hm0Var, this.c, i == i2 ? i3 : -1);
        wjc T42 = i == i2 ? null : om9Var.T4(hm0Var2, 0, i3);
        if (T4 != null) {
            hm0Var.b = T4;
        }
        if (T42 != null) {
            hm0Var2.b = T42;
        }
        try {
            ArrayList<wjc> d3 = om9Var.d3(i, i2 + 1, 0, false);
            ArrayList<TLRPC.Photo> F2 = om9Var.F2(i, i2);
            ArrayList<TLRPC.Document> E2 = om9Var.E2(i, i2);
            hm0Var.b = wjcVar;
            hm0Var2.b = wjcVar2;
            trc trcVar = new trc();
            trcVar.blocks = d3;
            trcVar.photos = F2;
            trcVar.documents = E2;
            return trcVar;
        } catch (Throwable th) {
            hm0Var.b = wjcVar;
            hm0Var2.b = wjcVar2;
            throw th;
        }
    }
}
