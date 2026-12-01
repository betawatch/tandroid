// default package

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class mv extends dz7 {
    public final /* synthetic */ ov c;

    public mv(ov ovVar) {
        this.c = ovVar;
    }

    @Override // dz7
    public final int b() {
        TL_iv.pageBlockSlideshow pageblockslideshow = this.c.e;
        if (pageblockslideshow == null) {
            return 0;
        }
        return pageblockslideshow.items.size();
    }

    @Override // dz7
    public final int c(Object obj) {
        return this.c.e.items.contains(((lv) obj).a) ? -1 : -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dz7
    public final Object e(lnc lncVar, int i) {
        wv wvVar;
        ov ovVar = this.c;
        cx cxVar = ovVar.y;
        o oVar = ovVar.E;
        TL_iv.PageBlock pageBlock = ovVar.e.items.get(i);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            bv bvVar = new bv(ovVar.getContext(), oVar, cxVar, 1);
            bvVar.a((TL_iv.pageBlockPhoto) pageBlock, cxVar.F.cached_page, false, true);
            wvVar = bvVar;
        } else {
            wv wvVar2 = new wv(ovVar.getContext(), oVar, cxVar, 1);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            wvVar2.b(pageblockvideo, (xv) oVar.E.f(pageblockvideo.video_id), false, true);
            wvVar = wvVar2;
        }
        lncVar.addView(wvVar);
        lv lvVar = new lv();
        lvVar.b = wvVar;
        lvVar.a = pageBlock;
        return lvVar;
    }
}
