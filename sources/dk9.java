// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dk9 implements w42, z12 {
    public final /* synthetic */ nk9 a;
    public final /* synthetic */ s12 b;

    public /* synthetic */ dk9(nk9 nk9Var, s12 s12Var) {
        this.a = nk9Var;
        this.b = s12Var;
    }

    @Override // w42
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        s12 s12Var = this.b;
        if (messageMedia == null || messageMedia.geo == null) {
            s12Var.a(true);
            return;
        }
        TL_iv.pageBlockMap pageblockmap = new TL_iv.pageBlockMap();
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        pageblockmap.w = 600;
        pageblockmap.h = 400;
        this.a.Q.Q1(pageblockmap);
        s12Var.a(true);
    }

    @Override // z12
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.Q.Z1((a77) arrayList.get(0));
        }
        this.b.a(true);
    }
}
