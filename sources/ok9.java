// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ok9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ xk9 e;

    public ok9(xk9 xk9Var, int i, int i2, int i3, int i4) {
        this.e = xk9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        xk9 xk9Var = this.e;
        ArrayList arrayList = xk9Var.t3;
        int i = this.a;
        mk0 mk0Var = (mk0) arrayList.get(i);
        ArrayList arrayList2 = xk9Var.t3;
        int i2 = this.b;
        mk0 mk0Var2 = (mk0) arrayList2.get(i2);
        TL_iv.PageBlock pageBlock = mk0Var.b;
        TL_iv.PageBlock pageBlock2 = mk0Var2.b;
        int i3 = this.d;
        TL_iv.PageBlock N4 = xk9Var.N4(mk0Var, this.c, i == i2 ? i3 : -1);
        TL_iv.PageBlock N42 = i == i2 ? null : xk9Var.N4(mk0Var2, 0, i3);
        if (N4 != null) {
            mk0Var.b = N4;
        }
        if (N42 != null) {
            mk0Var2.b = N42;
        }
        try {
            ArrayList<TL_iv.PageBlock> X2 = xk9Var.X2(i, i2 + 1, 0, false);
            ArrayList<TLRPC.Photo> z2 = xk9Var.z2(i, i2);
            ArrayList<TLRPC.Document> y2 = xk9Var.y2(i, i2);
            mk0Var.b = pageBlock;
            mk0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = X2;
            richMessage.photos = z2;
            richMessage.documents = y2;
            return richMessage;
        } catch (Throwable th) {
            mk0Var.b = pageBlock;
            mk0Var2.b = pageBlock2;
            throw th;
        }
    }
}
