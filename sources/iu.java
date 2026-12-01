// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class iu extends cc9 {
    public final /* synthetic */ lu c;

    public iu(lu luVar) {
        this.c = luVar;
    }

    @Override // cc9
    public final int b() {
        TL_iv.pageBlockCollage pageblockcollage = this.c.s;
        if (pageblockcollage == null) {
            return 0;
        }
        return pageblockcollage.items.size();
    }

    @Override // cc9
    public final int d(int i) {
        ArrayList<TL_iv.PageBlock> arrayList = this.c.s.items;
        return arrayList.get((arrayList.size() - i) - 1) instanceof TL_iv.pageBlockPhoto ? 0 : 1;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        lu luVar = this.c;
        ku kuVar = luVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = luVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 == 0) {
            bv bvVar = (bv) view;
            bvVar.S = (r77) kuVar.b.get(pageBlock);
            bvVar.a((TL_iv.pageBlockPhoto) pageBlock, luVar.x.F.cached_page, false, true);
        } else {
            wv wvVar = (wv) view;
            wvVar.U = (r77) kuVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            wvVar.b(pageblockvideo, (xv) luVar.y.E.f(pageblockvideo.video_id), false, true);
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        lu luVar = this.c;
        cx cxVar = luVar.x;
        o oVar = luVar.y;
        return new eb9(i != 0 ? new wv(luVar.getContext(), oVar, cxVar, 2) : new bv(luVar.getContext(), oVar, cxVar, 2));
    }
}
