// default package

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kw extends h38 {
    public final /* synthetic */ mw c;

    public kw(mw mwVar) {
        this.c = mwVar;
    }

    @Override // h38
    public final int b() {
        TL_iv.pageBlockSlideshow pageblockslideshow = this.c.e;
        if (pageblockslideshow == null) {
            return 0;
        }
        return pageblockslideshow.items.size();
    }

    @Override // h38
    public final int c(Object obj) {
        return this.c.e.items.contains(((jw) obj).a) ? -1 : -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h38
    public final Object e(psc pscVar, int i) {
        uw uwVar;
        mw mwVar = this.c;
        ay ayVar = mwVar.y;
        o oVar = mwVar.E;
        TL_iv.PageBlock pageBlock = mwVar.e.items.get(i);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            zv zvVar = new zv(mwVar.getContext(), oVar, ayVar, 1);
            zvVar.a((TL_iv.pageBlockPhoto) pageBlock, ayVar.F.cached_page, false, true);
            uwVar = zvVar;
        } else {
            uw uwVar2 = new uw(mwVar.getContext(), oVar, ayVar, 1);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            uwVar2.b(pageblockvideo, (vw) oVar.E.f(pageblockvideo.video_id), false, true);
            uwVar = uwVar2;
        }
        pscVar.addView(uwVar);
        jw jwVar = new jw();
        jwVar.b = uwVar;
        jwVar.a = pageBlock;
        return jwVar;
    }
}
