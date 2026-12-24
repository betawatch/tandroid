// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ir9 implements a62, b32 {
    public final /* synthetic */ sr9 a;
    public final /* synthetic */ u22 b;

    public /* synthetic */ ir9(sr9 sr9Var, u22 u22Var) {
        this.a = sr9Var;
        this.b = u22Var;
    }

    @Override // a62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        u22 u22Var = this.b;
        if (messageMedia == null || messageMedia.geo == null) {
            u22Var.V(true);
            return;
        }
        TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        pageblockmap.w = 600;
        pageblockmap.h = 400;
        this.a.Q.V1(pageblockmap);
        u22Var.V(true);
    }

    @Override // b32
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.Q.e2((fc7) arrayList.get(0));
        }
        this.b.V(true);
    }
}
