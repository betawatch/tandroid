// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class sz9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ b0a e;

    public sz9(b0a b0aVar, int i, int i2, int i3, int i4) {
        this.e = b0aVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        b0a b0aVar = this.e;
        ArrayList arrayList = b0aVar.w3;
        int i = this.a;
        nn0 nn0Var = (nn0) arrayList.get(i);
        ArrayList arrayList2 = b0aVar.w3;
        int i2 = this.b;
        nn0 nn0Var2 = (nn0) arrayList2.get(i2);
        TL_iv.PageBlock pageBlock = nn0Var.b;
        TL_iv.PageBlock pageBlock2 = nn0Var2.b;
        int i3 = this.d;
        TL_iv.PageBlock S4 = b0aVar.S4(nn0Var, this.c, i == i2 ? i3 : -1);
        TL_iv.PageBlock S42 = i == i2 ? null : b0aVar.S4(nn0Var2, 0, i3);
        if (S4 != null) {
            nn0Var.b = S4;
        }
        if (S42 != null) {
            nn0Var2.b = S42;
        }
        try {
            ArrayList<TL_iv.PageBlock> c3 = b0aVar.c3(i, i2 + 1, 0, false);
            ArrayList<TLRPC.Photo> E2 = b0aVar.E2(i, i2);
            ArrayList<TLRPC.Document> D2 = b0aVar.D2(i, i2);
            nn0Var.b = pageBlock;
            nn0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = c3;
            richMessage.photos = E2;
            richMessage.documents = D2;
            return richMessage;
        } catch (Throwable th) {
            nn0Var.b = pageBlock;
            nn0Var2.b = pageBlock2;
            throw th;
        }
    }
}
