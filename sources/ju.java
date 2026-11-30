// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ju extends xa9 {
    public final /* synthetic */ mu c;

    public ju(mu muVar) {
        this.c = muVar;
    }

    @Override // xa9
    public final int b() {
        TL_iv.pageBlockCollage pageblockcollage = this.c.s;
        if (pageblockcollage == null) {
            return 0;
        }
        return pageblockcollage.items.size();
    }

    @Override // xa9
    public final int d(int i) {
        ArrayList<TL_iv.PageBlock> arrayList = this.c.s.items;
        return arrayList.get((arrayList.size() - i) - 1) instanceof TL_iv.pageBlockPhoto ? 0 : 1;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        mu muVar = this.c;
        lu luVar = muVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = muVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 == 0) {
            cv cvVar = (cv) view;
            cvVar.S = (s67) luVar.b.get(pageBlock);
            cvVar.a((TL_iv.pageBlockPhoto) pageBlock, muVar.x.F.cached_page, false, true);
        } else {
            xv xvVar = (xv) view;
            xvVar.U = (s67) luVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            xvVar.b(pageblockvideo, (yv) muVar.y.E.f(pageblockvideo.video_id), false, true);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        mu muVar = this.c;
        dx dxVar = muVar.x;
        o oVar = muVar.y;
        return new ba9(i != 0 ? new xv(muVar.getContext(), oVar, dxVar, 2) : new cv(muVar.getContext(), oVar, dxVar, 2));
    }
}
