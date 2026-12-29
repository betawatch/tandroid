// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class b92 implements z52, d32 {
    public final /* synthetic */ i92 a;
    public final /* synthetic */ w22 b;

    public /* synthetic */ b92(i92 i92Var, w22 w22Var) {
        this.a = i92Var;
        this.b = w22Var;
    }

    @Override // z52
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        w22 w22Var = this.b;
        if (messageMedia == null || messageMedia.geo == null) {
            w22Var.W(true);
            return;
        }
        TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        pageblockmap.w = 600;
        pageblockmap.h = 400;
        i92 i92Var = this.a;
        i92Var.N.W1(pageblockmap);
        i92Var.s0(true);
        w22Var.W(true);
    }

    @Override // d32
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.N.f2((dc7) arrayList.get(0));
        }
        this.b.W(true);
    }
}
