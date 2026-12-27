// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ab2 implements y72, a52 {
    public final /* synthetic */ ib2 a;
    public final /* synthetic */ t42 b;

    public /* synthetic */ ab2(ib2 ib2Var, t42 t42Var) {
        this.a = ib2Var;
        this.b = t42Var;
    }

    @Override // y72
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        t42 t42Var = this.b;
        if (messageMedia == null || messageMedia.geo == null) {
            t42Var.V(true);
            return;
        }
        TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        pageblockmap.w = 600;
        pageblockmap.h = 400;
        ib2 ib2Var = this.a;
        ib2Var.N.W1(pageblockmap);
        ib2Var.s0(true);
        t42Var.V(true);
    }

    @Override // a52
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.N.f2((vh7) arrayList.get(0));
        }
        this.b.V(true);
    }
}
