// default package

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kx extends ia8 {
    public final /* synthetic */ mx c;

    public kx(mx mxVar) {
        this.c = mxVar;
    }

    @Override // ia8
    public final int b() {
        TL_iv.pageBlockSlideshow pageblockslideshow = this.c.e;
        if (pageblockslideshow == null) {
            return 0;
        }
        return pageblockslideshow.items.size();
    }

    @Override // ia8
    public final int c(Object obj) {
        return this.c.e.items.contains(((jx) obj).a) ? -1 : -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ia8
    public final Object e(ane aneVar, int i) {
        ux uxVar;
        mx mxVar = this.c;
        bz bzVar = mxVar.y;
        o oVar = mxVar.H;
        TL_iv.PageBlock pageBlock = mxVar.e.items.get(i);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            zw zwVar = new zw(mxVar.getContext(), oVar, bzVar, 1);
            zwVar.a((TL_iv.pageBlockPhoto) pageBlock, bzVar.I.cached_page, false, true);
            uxVar = zwVar;
        } else {
            ux uxVar2 = new ux(mxVar.getContext(), oVar, bzVar, 1);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            uxVar2.b(pageblockvideo, (vx) oVar.H.f(pageblockvideo.video_id), false, true);
            uxVar = uxVar2;
        }
        aneVar.addView(uxVar);
        jx jxVar = new jx();
        jxVar.b = uxVar;
        jxVar.a = pageBlock;
        return jxVar;
    }
}
