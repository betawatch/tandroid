// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class dr9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ mr9 e;

    public dr9(mr9 mr9Var, int i, int i2, int i3, int i4) {
        this.e = mr9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        mr9 mr9Var = this.e;
        ArrayList arrayList = mr9Var.u3;
        int i = this.a;
        wl0 wl0Var = (wl0) arrayList.get(i);
        ArrayList arrayList2 = mr9Var.u3;
        int i2 = this.b;
        wl0 wl0Var2 = (wl0) arrayList2.get(i2);
        TL_iv.PageBlock pageBlock = wl0Var.b;
        TL_iv.PageBlock pageBlock2 = wl0Var2.b;
        int i3 = this.d;
        TL_iv.PageBlock R4 = mr9Var.R4(wl0Var, this.c, i == i2 ? i3 : -1);
        TL_iv.PageBlock R42 = i == i2 ? null : mr9Var.R4(wl0Var2, 0, i3);
        if (R4 != null) {
            wl0Var.b = R4;
        }
        if (R42 != null) {
            wl0Var2.b = R42;
        }
        try {
            ArrayList<TL_iv.PageBlock> b3 = mr9Var.b3(i, i2 + 1, 0, false);
            ArrayList<TLRPC.Photo> D2 = mr9Var.D2(i, i2);
            ArrayList<TLRPC.Document> C2 = mr9Var.C2(i, i2);
            wl0Var.b = pageBlock;
            wl0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = b3;
            richMessage.photos = D2;
            richMessage.documents = C2;
            return richMessage;
        } catch (Throwable th) {
            wl0Var.b = pageBlock;
            wl0Var2.b = pageBlock2;
            throw th;
        }
    }
}
