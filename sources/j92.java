// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j92 implements j62, m32 {
    public final /* synthetic */ s92 a;
    public final /* synthetic */ f32 b;

    public /* synthetic */ j92(s92 s92Var, f32 f32Var) {
        this.a = s92Var;
        this.b = f32Var;
    }

    @Override // j62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        f32 f32Var = this.b;
        if (messageMedia == null || messageMedia.geo == null) {
            f32Var.W(true);
            return;
        }
        TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        pageblockmap.w = 600;
        pageblockmap.h = 400;
        s92 s92Var = this.a;
        s92Var.K.U1(pageblockmap);
        s92Var.r0(true);
        f32Var.W(true);
    }

    @Override // m32
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.K.d2((pa7) arrayList.get(0));
        }
        this.b.W(true);
    }
}
