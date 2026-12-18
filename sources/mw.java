// default package

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mw extends x98 {
    public final /* synthetic */ ow c;

    public mw(ow owVar) {
        this.c = owVar;
    }

    @Override // x98
    public final int b() {
        TL_iv.pageBlockSlideshow pageblockslideshow = this.c.e;
        if (pageblockslideshow == null) {
            return 0;
        }
        return pageblockslideshow.items.size();
    }

    @Override // x98
    public final int c(Object obj) {
        return this.c.e.items.contains(((lw) obj).a) ? -1 : -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // x98
    public final Object e(z2d z2dVar, int i) {
        ww wwVar;
        ow owVar = this.c;
        dy dyVar = owVar.y;
        o oVar = owVar.H;
        TL_iv.PageBlock pageBlock = owVar.e.items.get(i);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            bw bwVar = new bw(owVar.getContext(), oVar, dyVar, 1);
            bwVar.a((TL_iv.pageBlockPhoto) pageBlock, dyVar.I.cached_page, false, true);
            wwVar = bwVar;
        } else {
            ww wwVar2 = new ww(owVar.getContext(), oVar, dyVar, 1);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            wwVar2.b(pageblockvideo, (xw) oVar.H.f(pageblockvideo.video_id), false, true);
            wwVar = wwVar2;
        }
        z2dVar.addView(wwVar);
        lw lwVar = new lw();
        lwVar.b = wwVar;
        lwVar.a = pageBlock;
        return lwVar;
    }
}
