// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class on9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ xn9 e;

    public on9(xn9 xn9Var, int i, int i2, int i3, int i4) {
        this.e = xn9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        xn9 xn9Var = this.e;
        ArrayList arrayList = xn9Var.t3;
        int i = this.a;
        kl0 kl0Var = (kl0) arrayList.get(i);
        ArrayList arrayList2 = xn9Var.t3;
        int i2 = this.b;
        kl0 kl0Var2 = (kl0) arrayList2.get(i2);
        TL_iv.PageBlock pageBlock = kl0Var.b;
        TL_iv.PageBlock pageBlock2 = kl0Var2.b;
        int i3 = this.d;
        TL_iv.PageBlock R4 = xn9Var.R4(kl0Var, this.c, i == i2 ? i3 : -1);
        TL_iv.PageBlock R42 = i == i2 ? null : xn9Var.R4(kl0Var2, 0, i3);
        if (R4 != null) {
            kl0Var.b = R4;
        }
        if (R42 != null) {
            kl0Var2.b = R42;
        }
        try {
            ArrayList<TL_iv.PageBlock> b3 = xn9Var.b3(i, i2 + 1, 0, false);
            ArrayList<TLRPC.Photo> D2 = xn9Var.D2(i, i2);
            ArrayList<TLRPC.Document> C2 = xn9Var.C2(i, i2);
            kl0Var.b = pageBlock;
            kl0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = b3;
            richMessage.photos = D2;
            richMessage.documents = C2;
            return richMessage;
        } catch (Throwable th) {
            kl0Var.b = pageBlock;
            kl0Var2.b = pageBlock2;
            throw th;
        }
    }
}
