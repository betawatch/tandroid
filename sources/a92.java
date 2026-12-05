// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        j92Var.K.T1(pageblockmap);
        j92Var.r0(true);
        w22Var.W(true);
    }

    @Override // d32
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.K.c2((e97) arrayList.get(0));
        }
        this.b.W(true);
    }
}
