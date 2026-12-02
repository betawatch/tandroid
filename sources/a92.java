// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a92 implements a62, d32 {
    public final /* synthetic */ j92 a;
    public final /* synthetic */ w22 b;

    public /* synthetic */ a92(j92 j92Var, w22 w22Var) {
        this.a = j92Var;
        this.b = w22Var;
    }

    @Override // a62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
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
        j92 j92Var = this.a;
        j92Var.K.U1(pageblockmap);
        j92Var.r0(true);
        w22Var.W(true);
    }

    @Override // d32
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.K.d2((t87) arrayList.get(0));
        }
        this.b.W(true);
    }
}
