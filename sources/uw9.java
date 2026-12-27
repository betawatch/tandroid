// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uw9 implements x72, z42 {
    public final /* synthetic */ fx9 a;
    public final /* synthetic */ s42 b;

    public /* synthetic */ uw9(fx9 fx9Var, s42 s42Var) {
        this.a = fx9Var;
        this.b = s42Var;
    }

    @Override // x72
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        s42 s42Var = this.b;
        if (messageMedia == null || messageMedia.geo == null) {
            s42Var.V(true);
            return;
        }
        TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        pageblockmap.w = 600;
        pageblockmap.h = 400;
        this.a.T.W1(pageblockmap);
        s42Var.V(true);
    }

    @Override // z42
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.T.f2((hh7) arrayList.get(0));
        }
        this.b.V(true);
    }
}
