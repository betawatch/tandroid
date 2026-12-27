// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ly9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ uy9 e;

    public ly9(uy9 uy9Var, int i, int i2, int i3, int i4) {
        this.e = uy9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final j6c a() {
        uy9 uy9Var = this.e;
        ArrayList arrayList = uy9Var.w3;
        int i = this.a;
        jn0 jn0Var = (jn0) arrayList.get(i);
        ArrayList arrayList2 = uy9Var.w3;
        int i2 = this.b;
        jn0 jn0Var2 = (jn0) arrayList2.get(i2);
        TL_iv.PageBlock pageBlock = jn0Var.b;
        TL_iv.PageBlock pageBlock2 = jn0Var2.b;
        int i3 = this.d;
        TL_iv.PageBlock T4 = uy9Var.T4(jn0Var, this.c, i == i2 ? i3 : -1);
        TL_iv.PageBlock T42 = i == i2 ? null : uy9Var.T4(jn0Var2, 0, i3);
        if (T4 != null) {
            jn0Var.b = T4;
        }
        if (T42 != null) {
            jn0Var2.b = T42;
        }
        try {
            ArrayList<TL_iv.PageBlock> d3 = uy9Var.d3(i, i2 + 1, 0, false);
            ArrayList<TLRPC.Photo> F2 = uy9Var.F2(i, i2);
            ArrayList<TLRPC.Document> E2 = uy9Var.E2(i, i2);
            jn0Var.b = pageBlock;
            jn0Var2.b = pageBlock2;
            j6c j6cVar = new j6c();
            j6cVar.blocks = d3;
            j6cVar.photos = F2;
            j6cVar.documents = E2;
            return j6cVar;
        } catch (Throwable th) {
            jn0Var.b = pageBlock;
            jn0Var2.b = pageBlock2;
            throw th;
        }
    }
}
