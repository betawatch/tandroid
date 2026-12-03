// default package

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class aw extends tz7 {
    public final /* synthetic */ cw c;

    public aw(cw cwVar) {
        this.c = cwVar;
    }

    @Override // tz7
    public final int b() {
        TL_iv.pageBlockSlideshow pageblockslideshow = this.c.e;
        if (pageblockslideshow == null) {
            return 0;
        }
        return pageblockslideshow.items.size();
    }

    @Override // tz7
    public final int c(Object obj) {
        return this.c.e.items.contains(((zv) obj).a) ? -1 : -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tz7
    public final Object e(goc gocVar, int i) {
        kw kwVar;
        cw cwVar = this.c;
        qx qxVar = cwVar.y;
        o oVar = cwVar.E;
        TL_iv.PageBlock pageBlock = cwVar.e.items.get(i);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            pv pvVar = new pv(cwVar.getContext(), oVar, qxVar, 1);
            pvVar.a((TL_iv.pageBlockPhoto) pageBlock, qxVar.F.cached_page, false, true);
            kwVar = pvVar;
        } else {
            kw kwVar2 = new kw(cwVar.getContext(), oVar, qxVar, 1);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            kwVar2.b(pageblockvideo, (lw) oVar.E.f(pageblockvideo.video_id), false, true);
            kwVar = kwVar2;
        }
        gocVar.addView(kwVar);
        zv zvVar = new zv();
        zvVar.b = kwVar;
        zvVar.a = pageBlock;
        return zvVar;
    }
}
