// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h92 implements g62, i32 {
    public final /* synthetic */ q92 a;
    public final /* synthetic */ b32 b;

    public /* synthetic */ h92(q92 q92Var, b32 b32Var) {
        this.a = q92Var;
        this.b = b32Var;
    }

    @Override // g62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        b32 b32Var = this.b;
        if (messageMedia == null || messageMedia.geo == null) {
            b32Var.W(true);
            return;
        }
        TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        pageblockmap.w = 600;
        pageblockmap.h = 400;
        q92 q92Var = this.a;
        q92Var.K.U1(pageblockmap);
        q92Var.s0(true);
        b32Var.W(true);
    }

    @Override // i32
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.K.d2((db7) arrayList.get(0));
        }
        this.b.W(true);
    }
}
