// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class uo9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ dp9 e;

    public uo9(dp9 dp9Var, int i, int i2, int i3, int i4) {
        this.e = dp9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        dp9 dp9Var = this.e;
        ArrayList arrayList = dp9Var.t3;
        int i = this.a;
        kl0 kl0Var = (kl0) arrayList.get(i);
        ArrayList arrayList2 = dp9Var.t3;
        int i2 = this.b;
        kl0 kl0Var2 = (kl0) arrayList2.get(i2);
        TL_iv.PageBlock pageBlock = kl0Var.b;
        TL_iv.PageBlock pageBlock2 = kl0Var2.b;
        int i3 = this.d;
        TL_iv.PageBlock Q4 = dp9Var.Q4(kl0Var, this.c, i == i2 ? i3 : -1);
        TL_iv.PageBlock Q42 = i == i2 ? null : dp9Var.Q4(kl0Var2, 0, i3);
        if (Q4 != null) {
            kl0Var.b = Q4;
        }
        if (Q42 != null) {
            kl0Var2.b = Q42;
        }
        try {
            ArrayList<TL_iv.PageBlock> a3 = dp9Var.a3(i, i2 + 1, 0, false);
            ArrayList<TLRPC.Photo> C2 = dp9Var.C2(i, i2);
            ArrayList<TLRPC.Document> B2 = dp9Var.B2(i, i2);
            kl0Var.b = pageBlock;
            kl0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = a3;
            richMessage.photos = C2;
            richMessage.documents = B2;
            return richMessage;
        } catch (Throwable th) {
            kl0Var.b = pageBlock;
            kl0Var2.b = pageBlock2;
            throw th;
        }
    }
}
