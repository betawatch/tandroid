// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class pn9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ yn9 e;

    public pn9(yn9 yn9Var, int i, int i2, int i3, int i4) {
        this.e = yn9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        yn9 yn9Var = this.e;
        ArrayList arrayList = yn9Var.t3;
        int i = this.a;
        jl0 jl0Var = (jl0) arrayList.get(i);
        ArrayList arrayList2 = yn9Var.t3;
        int i2 = this.b;
        jl0 jl0Var2 = (jl0) arrayList2.get(i2);
        TL_iv.PageBlock pageBlock = jl0Var.b;
        TL_iv.PageBlock pageBlock2 = jl0Var2.b;
        int i3 = this.d;
        TL_iv.PageBlock R4 = yn9Var.R4(jl0Var, this.c, i == i2 ? i3 : -1);
        TL_iv.PageBlock R42 = i == i2 ? null : yn9Var.R4(jl0Var2, 0, i3);
        if (R4 != null) {
            jl0Var.b = R4;
        }
        if (R42 != null) {
            jl0Var2.b = R42;
        }
        try {
            ArrayList<TL_iv.PageBlock> b3 = yn9Var.b3(i, i2 + 1, 0, false);
            ArrayList<TLRPC.Photo> D2 = yn9Var.D2(i, i2);
            ArrayList<TLRPC.Document> C2 = yn9Var.C2(i, i2);
            jl0Var.b = pageBlock;
            jl0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = b3;
            richMessage.photos = D2;
            richMessage.documents = C2;
            return richMessage;
        } catch (Throwable th) {
            jl0Var.b = pageBlock;
            jl0Var2.b = pageBlock2;
            throw th;
        }
    }
}
