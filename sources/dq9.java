// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class dq9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ mq9 e;

    public dq9(mq9 mq9Var, int i, int i2, int i3, int i4) {
        this.e = mq9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final ylc a() {
        mq9 mq9Var = this.e;
        ArrayList arrayList = mq9Var.w3;
        int i = this.a;
        nm0 nm0Var = (nm0) arrayList.get(i);
        ArrayList arrayList2 = mq9Var.w3;
        int i2 = this.b;
        nm0 nm0Var2 = (nm0) arrayList2.get(i2);
        TL_iv.PageBlock pageBlock = nm0Var.b;
        TL_iv.PageBlock pageBlock2 = nm0Var2.b;
        int i3 = this.d;
        TL_iv.PageBlock T4 = mq9Var.T4(nm0Var, this.c, i == i2 ? i3 : -1);
        TL_iv.PageBlock T42 = i == i2 ? null : mq9Var.T4(nm0Var2, 0, i3);
        if (T4 != null) {
            nm0Var.b = T4;
        }
        if (T42 != null) {
            nm0Var2.b = T42;
        }
        try {
            ArrayList<TL_iv.PageBlock> d3 = mq9Var.d3(i, i2 + 1, 0, false);
            ArrayList<TLRPC.Photo> F2 = mq9Var.F2(i, i2);
            ArrayList<TLRPC.Document> E2 = mq9Var.E2(i, i2);
            nm0Var.b = pageBlock;
            nm0Var2.b = pageBlock2;
            ylc ylcVar = new ylc();
            ylcVar.blocks = d3;
            ylcVar.photos = F2;
            ylcVar.documents = E2;
            return ylcVar;
        } catch (Throwable th) {
            nm0Var.b = pageBlock;
            nm0Var2.b = pageBlock2;
            throw th;
        }
    }
}
