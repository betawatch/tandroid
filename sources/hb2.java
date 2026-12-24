// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hb2 implements f82, h52 {
    public final /* synthetic */ qb2 a;
    public final /* synthetic */ a52 b;

    public /* synthetic */ hb2(qb2 qb2Var, a52 a52Var) {
        this.a = qb2Var;
        this.b = a52Var;
    }

    @Override // f82
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        a52 a52Var = this.b;
        if (messageMedia == null || messageMedia.geo == null) {
            a52Var.V(true);
            return;
        }
        TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        pageblockmap.w = 600;
        pageblockmap.h = 400;
        qb2 qb2Var = this.a;
        qb2Var.N.V1(pageblockmap);
        qb2Var.r0(true);
        a52Var.V(true);
    }

    @Override // h52
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.N.e2((fi7) arrayList.get(0));
        }
        this.b.V(true);
    }
}
