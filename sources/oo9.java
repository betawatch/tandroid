// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oo9 implements y52, c32 {
    public final /* synthetic */ xo9 a;
    public final /* synthetic */ v22 b;

    public /* synthetic */ oo9(xo9 xo9Var, v22 v22Var) {
        this.a = xo9Var;
        this.b = v22Var;
    }

    @Override // y52
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        v22 v22Var = this.b;
        if (messageMedia == null || messageMedia.geo == null) {
            v22Var.V(true);
            return;
        }
        TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        pageblockmap.w = 600;
        pageblockmap.h = 400;
        this.a.T.W1(pageblockmap);
        v22Var.V(true);
    }

    @Override // c32
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.T.f2((xa7) arrayList.get(0));
        }
        this.b.V(true);
    }
}
