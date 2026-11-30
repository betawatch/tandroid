// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r72 implements w42, z12 {
    public final /* synthetic */ b82 a;
    public final /* synthetic */ s12 b;

    public /* synthetic */ r72(b82 b82Var, s12 s12Var) {
        this.a = b82Var;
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
        b82 b82Var = this.a;
        b82Var.r.Q1(pageblockmap);
        b82Var.Y(true);
        s12Var.a(true);
    }

    @Override // z12
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.r.Z1((y57) arrayList.get(0));
        }
        this.b.a(true);
    }
}
