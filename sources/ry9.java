// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ry9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ az9 e;

    public ry9(az9 az9Var, int i, int i2, int i3, int i4) {
        this.e = az9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        az9 az9Var = this.e;
        ArrayList arrayList = az9Var.w3;
        int i = this.a;
        mn0 mn0Var = (mn0) arrayList.get(i);
        ArrayList arrayList2 = az9Var.w3;
        int i2 = this.b;
        mn0 mn0Var2 = (mn0) arrayList2.get(i2);
        TL_iv.PageBlock pageBlock = mn0Var.b;
        TL_iv.PageBlock pageBlock2 = mn0Var2.b;
        int i3 = this.d;
        TL_iv.PageBlock T4 = az9Var.T4(mn0Var, this.c, i == i2 ? i3 : -1);
        TL_iv.PageBlock T42 = i == i2 ? null : az9Var.T4(mn0Var2, 0, i3);
        if (T4 != null) {
            mn0Var.b = T4;
        }
        if (T42 != null) {
            mn0Var2.b = T42;
        }
        try {
            ArrayList<TL_iv.PageBlock> d3 = az9Var.d3(i, i2 + 1, 0, false);
            ArrayList<TLRPC.Photo> F2 = az9Var.F2(i, i2);
            ArrayList<TLRPC.Document> E2 = az9Var.E2(i, i2);
            mn0Var.b = pageBlock;
            mn0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = d3;
            richMessage.photos = F2;
            richMessage.documents = E2;
            return richMessage;
        } catch (Throwable th) {
            mn0Var.b = pageBlock;
            mn0Var2.b = pageBlock2;
            throw th;
        }
    }
}
