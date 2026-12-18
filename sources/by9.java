// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class by9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ ky9 e;

    public by9(ky9 ky9Var, int i, int i2, int i3, int i4) {
        this.e = ky9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        ky9 ky9Var = this.e;
        ArrayList arrayList = ky9Var.x3;
        int i = this.a;
        mm0 mm0Var = (mm0) arrayList.get(i);
        ArrayList arrayList2 = ky9Var.x3;
        int i2 = this.b;
        mm0 mm0Var2 = (mm0) arrayList2.get(i2);
        TL_iv.PageBlock pageBlock = mm0Var.b;
        TL_iv.PageBlock pageBlock2 = mm0Var2.b;
        int i3 = this.d;
        TL_iv.PageBlock R4 = ky9Var.R4(mm0Var, this.c, i == i2 ? i3 : -1);
        TL_iv.PageBlock R42 = i == i2 ? null : ky9Var.R4(mm0Var2, 0, i3);
        if (R4 != null) {
            mm0Var.b = R4;
        }
        if (R42 != null) {
            mm0Var2.b = R42;
        }
        try {
            ArrayList<TL_iv.PageBlock> b3 = ky9Var.b3(i, i2 + 1, 0, false);
            ArrayList<TLRPC.Photo> D2 = ky9Var.D2(i, i2);
            ArrayList<TLRPC.Document> C2 = ky9Var.C2(i, i2);
            mm0Var.b = pageBlock;
            mm0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = b3;
            richMessage.photos = D2;
            richMessage.documents = C2;
            return richMessage;
        } catch (Throwable th) {
            mm0Var.b = pageBlock;
            mm0Var2.b = pageBlock2;
            throw th;
        }
    }
}
