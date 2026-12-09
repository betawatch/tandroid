// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class aq9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ jq9 e;

    public aq9(jq9 jq9Var, int i, int i2, int i3, int i4) {
        this.e = jq9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        jq9 jq9Var = this.e;
        ArrayList arrayList = jq9Var.u3;
        int i = this.a;
        vl0 vl0Var = (vl0) arrayList.get(i);
        ArrayList arrayList2 = jq9Var.u3;
        int i2 = this.b;
        vl0 vl0Var2 = (vl0) arrayList2.get(i2);
        TL_iv.PageBlock pageBlock = vl0Var.b;
        TL_iv.PageBlock pageBlock2 = vl0Var2.b;
        int i3 = this.d;
        TL_iv.PageBlock R4 = jq9Var.R4(vl0Var, this.c, i == i2 ? i3 : -1);
        TL_iv.PageBlock R42 = i == i2 ? null : jq9Var.R4(vl0Var2, 0, i3);
        if (R4 != null) {
            vl0Var.b = R4;
        }
        if (R42 != null) {
            vl0Var2.b = R42;
        }
        try {
            ArrayList<TL_iv.PageBlock> b3 = jq9Var.b3(i, i2 + 1, 0, false);
            ArrayList<TLRPC.Photo> D2 = jq9Var.D2(i, i2);
            ArrayList<TLRPC.Document> C2 = jq9Var.C2(i, i2);
            vl0Var.b = pageBlock;
            vl0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = b3;
            richMessage.photos = D2;
            richMessage.documents = C2;
            return richMessage;
        } catch (Throwable th) {
            vl0Var.b = pageBlock;
            vl0Var2.b = pageBlock2;
            throw th;
        }
    }
}
