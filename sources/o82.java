// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o82 implements s52, v22 {
    public final /* synthetic */ y82 a;
    public final /* synthetic */ o22 b;

    public /* synthetic */ o82(y82 y82Var, o22 o22Var) {
        this.a = y82Var;
        this.b = o22Var;
    }

    @Override // s52
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        o22 o22Var = this.b;
        if (messageMedia == null || messageMedia.geo == null) {
            o22Var.a(true);
            return;
        }
        TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        pageblockmap.w = 600;
        pageblockmap.h = 400;
        y82 y82Var = this.a;
        y82Var.r.P1(pageblockmap);
        y82Var.Z(true);
        o22Var.a(true);
    }

    @Override // v22
    public final void g(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.r.Y1((s67) arrayList.get(0));
        }
        this.b.a(true);
    }
}
