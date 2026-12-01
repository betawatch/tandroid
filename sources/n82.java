// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n82 implements n52, q22 {
    public final /* synthetic */ w82 a;
    public final /* synthetic */ j22 b;

    public /* synthetic */ n82(w82 w82Var, j22 j22Var) {
        this.a = w82Var;
        this.b = j22Var;
    }

    @Override // n52
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        j22 j22Var = this.b;
        if (messageMedia == null || messageMedia.geo == null) {
            j22Var.W(true);
            return;
        }
        TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        pageblockmap.w = 600;
        pageblockmap.h = 400;
        w82 w82Var = this.a;
        w82Var.K.T1(pageblockmap);
        w82Var.r0(true);
        j22Var.W(true);
    }

    @Override // q22
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.K.c2((a87) arrayList.get(0));
        }
        this.b.W(true);
    }
}
