// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ka2 implements i72, k42 {
    public final /* synthetic */ ta2 a;
    public final /* synthetic */ d42 b;

    public /* synthetic */ ka2(ta2 ta2Var, d42 d42Var) {
        this.a = ta2Var;
        this.b = d42Var;
    }

    @Override // i72
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        d42 d42Var = this.b;
        if (messageMedia == null || messageMedia.geo == null) {
            d42Var.V(true);
            return;
        }
        TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        pageblockmap.w = 600;
        pageblockmap.h = 400;
        ta2 ta2Var = this.a;
        ta2Var.N.U1(pageblockmap);
        ta2Var.r0(true);
        d42Var.V(true);
    }

    @Override // k42
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.N.d2((ug7) arrayList.get(0));
        }
        this.b.V(true);
    }
}
