// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fv extends df9 {
    public final /* synthetic */ iv c;

    public fv(iv ivVar) {
        this.c = ivVar;
    }

    @Override // df9
    public final int b() {
        TL_iv.pageBlockCollage pageblockcollage = this.c.s;
        if (pageblockcollage == null) {
            return 0;
        }
        return pageblockcollage.items.size();
    }

    @Override // df9
    public final int d(int i) {
        ArrayList<TL_iv.PageBlock> arrayList = this.c.s.items;
        return arrayList.get((arrayList.size() - i) - 1) instanceof TL_iv.pageBlockPhoto ? 0 : 1;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        iv ivVar = this.c;
        hv hvVar = ivVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = ivVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 == 0) {
            yv yvVar = (yv) view;
            yvVar.S = (u97) hvVar.b.get(pageBlock);
            yvVar.a((TL_iv.pageBlockPhoto) pageBlock, ivVar.x.F.cached_page, false, true);
        } else {
            tw twVar = (tw) view;
            twVar.U = (u97) hvVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            twVar.b(pageblockvideo, (uw) ivVar.y.E.f(pageblockvideo.video_id), false, true);
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        iv ivVar = this.c;
        zx zxVar = ivVar.x;
        o oVar = ivVar.y;
        return new ie9(i != 0 ? new tw(ivVar.getContext(), oVar, zxVar, 2) : new yv(ivVar.getContext(), oVar, zxVar, 2));
    }
}
