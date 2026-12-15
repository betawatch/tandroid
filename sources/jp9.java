// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jp9 implements g62, i32 {
    public final /* synthetic */ tp9 a;
    public final /* synthetic */ b32 b;

    public /* synthetic */ jp9(tp9 tp9Var, b32 b32Var) {
        this.a = tp9Var;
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
        this.a.Q.U1(pageblockmap);
        b32Var.W(true);
    }

    @Override // i32
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.Q.d2((ab7) arrayList.get(0));
        }
        this.b.W(true);
    }
}
