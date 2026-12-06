// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class f92 implements f62, i32 {
    public final /* synthetic */ o92 a;
    public final /* synthetic */ b32 b;

    public /* synthetic */ f92(o92 o92Var, b32 b32Var) {
        this.a = o92Var;
        this.b = b32Var;
    }

    @Override // f62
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
        o92 o92Var = this.a;
        o92Var.K.U1(pageblockmap);
        o92Var.r0(true);
        b32Var.W(true);
    }

    @Override // i32
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.K.d2((k97) arrayList.get(0));
        }
        this.b.W(true);
    }
}
