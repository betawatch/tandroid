// default package

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fw extends h18 {
    public final /* synthetic */ hw c;

    public fw(hw hwVar) {
        this.c = hwVar;
    }

    @Override // h18
    public final int b() {
        TL_iv.pageBlockSlideshow pageblockslideshow = this.c.e;
        if (pageblockslideshow == null) {
            return 0;
        }
        return pageblockslideshow.items.size();
    }

    @Override // h18
    public final int c(Object obj) {
        return this.c.e.items.contains(((ew) obj).a) ? -1 : -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h18
    public final Object e(cqc cqcVar, int i) {
        pw pwVar;
        hw hwVar = this.c;
        vx vxVar = hwVar.y;
        o oVar = hwVar.E;
        TL_iv.PageBlock pageBlock = hwVar.e.items.get(i);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            uv uvVar = new uv(hwVar.getContext(), oVar, vxVar, 1);
            uvVar.a((TL_iv.pageBlockPhoto) pageBlock, vxVar.F.cached_page, false, true);
            pwVar = uvVar;
        } else {
            pw pwVar2 = new pw(hwVar.getContext(), oVar, vxVar, 1);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            pwVar2.b(pageblockvideo, (qw) oVar.E.f(pageblockvideo.video_id), false, true);
            pwVar = pwVar2;
        }
        cqcVar.addView(pwVar);
        ew ewVar = new ew();
        ewVar.b = pwVar;
        ewVar.a = pageBlock;
        return ewVar;
    }
}
