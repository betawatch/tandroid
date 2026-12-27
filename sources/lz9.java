// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class lz9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ uz9 e;

    public lz9(uz9 uz9Var, int i, int i2, int i3, int i4) {
        this.e = uz9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final r7c a() {
        uz9 uz9Var = this.e;
        ArrayList arrayList = uz9Var.w3;
        int i = this.a;
        jn0 jn0Var = (jn0) arrayList.get(i);
        ArrayList arrayList2 = uz9Var.w3;
        int i2 = this.b;
        jn0 jn0Var2 = (jn0) arrayList2.get(i2);
        TL_iv.PageBlock pageBlock = jn0Var.b;
        TL_iv.PageBlock pageBlock2 = jn0Var2.b;
        int i3 = this.d;
        TL_iv.PageBlock T4 = uz9Var.T4(jn0Var, this.c, i == i2 ? i3 : -1);
        TL_iv.PageBlock T42 = i == i2 ? null : uz9Var.T4(jn0Var2, 0, i3);
        if (T4 != null) {
            jn0Var.b = T4;
        }
        if (T42 != null) {
            jn0Var2.b = T42;
        }
        try {
            ArrayList<TL_iv.PageBlock> d3 = uz9Var.d3(i, i2 + 1, 0, false);
            ArrayList<TLRPC.Photo> F2 = uz9Var.F2(i, i2);
            ArrayList<TLRPC.Document> E2 = uz9Var.E2(i, i2);
            jn0Var.b = pageBlock;
            jn0Var2.b = pageBlock2;
            r7c r7cVar = new r7c();
            r7cVar.blocks = d3;
            r7cVar.photos = F2;
            r7cVar.documents = E2;
            return r7cVar;
        } catch (Throwable th) {
            jn0Var.b = pageBlock;
            jn0Var2.b = pageBlock2;
            throw th;
        }
    }
}
