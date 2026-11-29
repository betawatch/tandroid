// default package

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nw extends bx7 {
    public final /* synthetic */ pw c;

    public nw(pw pwVar) {
        this.c = pwVar;
    }

    @Override // bx7
    public final int b() {
        TL_iv.pageBlockSlideshow pageblockslideshow = this.c.e;
        if (pageblockslideshow == null) {
            return 0;
        }
        return pageblockslideshow.items.size();
    }

    @Override // bx7
    public final int c(Object obj) {
        return this.c.e.items.contains(((mw) obj).a) ? -1 : -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bx7
    public final Object e(hlc hlcVar, int i) {
        xw xwVar;
        pw pwVar = this.c;
        ey eyVar = pwVar.y;
        o oVar = pwVar.E;
        TL_iv.PageBlock pageBlock = pwVar.e.items.get(i);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            cw cwVar = new cw(pwVar.getContext(), oVar, eyVar, 1);
            cwVar.a((TL_iv.pageBlockPhoto) pageBlock, eyVar.F.cached_page, false, true);
            xwVar = cwVar;
        } else {
            xw xwVar2 = new xw(pwVar.getContext(), oVar, eyVar, 1);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            xwVar2.b(pageblockvideo, (yw) oVar.E.f(pageblockvideo.video_id), false, true);
            xwVar = xwVar2;
        }
        hlcVar.addView(xwVar);
        mw mwVar = new mw();
        mwVar.b = xwVar;
        mwVar.a = pageBlock;
        return mwVar;
    }
}
