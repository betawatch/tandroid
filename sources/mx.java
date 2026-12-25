// default package

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mx extends na8 {
    public final /* synthetic */ ox c;

    public mx(ox oxVar) {
        this.c = oxVar;
    }

    @Override // na8
    public final int b() {
        TL_iv.pageBlockSlideshow pageblockslideshow = this.c.e;
        if (pageblockslideshow == null) {
            return 0;
        }
        return pageblockslideshow.items.size();
    }

    @Override // na8
    public final int c(Object obj) {
        return this.c.e.items.contains(((lx) obj).a) ? -1 : -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // na8
    public final Object e(y3d y3dVar, int i) {
        wx wxVar;
        ox oxVar = this.c;
        dz dzVar = oxVar.y;
        o oVar = oxVar.H;
        TL_iv.PageBlock pageBlock = oxVar.e.items.get(i);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            bx bxVar = new bx(oxVar.getContext(), oVar, dzVar, 1);
            bxVar.a((TL_iv.pageBlockPhoto) pageBlock, dzVar.I.cached_page, false, true);
            wxVar = bxVar;
        } else {
            wx wxVar2 = new wx(oxVar.getContext(), oVar, dzVar, 1);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            wxVar2.b(pageblockvideo, (xx) oVar.H.f(pageblockvideo.video_id), false, true);
            wxVar = wxVar2;
        }
        y3dVar.addView(wxVar);
        lx lxVar = new lx();
        lxVar.b = wxVar;
        lxVar.a = pageBlock;
        return lxVar;
    }
}
