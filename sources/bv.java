// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bv extends ie9 {
    public final /* synthetic */ ev c;

    public bv(ev evVar) {
        this.c = evVar;
    }

    @Override // ie9
    public final int b() {
        TL_iv.pageBlockCollage pageblockcollage = this.c.s;
        if (pageblockcollage == null) {
            return 0;
        }
        return pageblockcollage.items.size();
    }

    @Override // ie9
    public final int d(int i) {
        ArrayList<TL_iv.PageBlock> arrayList = this.c.s.items;
        return arrayList.get((arrayList.size() - i) - 1) instanceof TL_iv.pageBlockPhoto ? 0 : 1;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        ev evVar = this.c;
        dv dvVar = evVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = evVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 == 0) {
            uv uvVar = (uv) view;
            uvVar.S = (c97) dvVar.b.get(pageBlock);
            uvVar.a((TL_iv.pageBlockPhoto) pageBlock, evVar.x.F.cached_page, false, true);
        } else {
            pw pwVar = (pw) view;
            pwVar.U = (c97) dvVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            pwVar.b(pageblockvideo, (qw) evVar.y.E.f(pageblockvideo.video_id), false, true);
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        ev evVar = this.c;
        vx vxVar = evVar.x;
        o oVar = evVar.y;
        return new md9(i != 0 ? new pw(evVar.getContext(), oVar, vxVar, 2) : new uv(evVar.getContext(), oVar, vxVar, 2));
    }
}
