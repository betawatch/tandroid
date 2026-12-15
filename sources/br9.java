// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class br9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ kr9 e;

    public br9(kr9 kr9Var, int i, int i2, int i3, int i4) {
        this.e = kr9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        kr9 kr9Var = this.e;
        ArrayList arrayList = kr9Var.u3;
        int i = this.a;
        wl0 wl0Var = (wl0) arrayList.get(i);
        ArrayList arrayList2 = kr9Var.u3;
        int i2 = this.b;
        wl0 wl0Var2 = (wl0) arrayList2.get(i2);
        TL_iv.PageBlock pageBlock = wl0Var.b;
        TL_iv.PageBlock pageBlock2 = wl0Var2.b;
        int i3 = this.d;
        TL_iv.PageBlock R4 = kr9Var.R4(wl0Var, this.c, i == i2 ? i3 : -1);
        TL_iv.PageBlock R42 = i == i2 ? null : kr9Var.R4(wl0Var2, 0, i3);
        if (R4 != null) {
            wl0Var.b = R4;
        }
        if (R42 != null) {
            wl0Var2.b = R42;
        }
        try {
            ArrayList<TL_iv.PageBlock> b3 = kr9Var.b3(i, i2 + 1, 0, false);
            ArrayList<TLRPC.Photo> D2 = kr9Var.D2(i, i2);
            ArrayList<TLRPC.Document> C2 = kr9Var.C2(i, i2);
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
