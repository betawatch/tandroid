// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class gv extends gi9 {
    public final /* synthetic */ jv c;

    public gv(jv jvVar) {
        this.c = jvVar;
    }

    @Override // gi9
    public final int b() {
        TL_iv.pageBlockCollage pageblockcollage = this.c.s;
        if (pageblockcollage == null) {
            return 0;
        }
        return pageblockcollage.items.size();
    }

    @Override // gi9
    public final int d(int i) {
        ArrayList<TL_iv.PageBlock> arrayList = this.c.s.items;
        return arrayList.get((arrayList.size() - i) - 1) instanceof TL_iv.pageBlockPhoto ? 0 : 1;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        jv jvVar = this.c;
        iv ivVar = jvVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = jvVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 == 0) {
            zv zvVar = (zv) view;
            zvVar.S = (xb7) ivVar.b.get(pageBlock);
            zvVar.a((TL_iv.pageBlockPhoto) pageBlock, jvVar.x.F.cached_page, false, true);
        } else {
            uw uwVar = (uw) view;
            uwVar.U = (xb7) ivVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            uwVar.b(pageblockvideo, (vw) jvVar.y.E.f(pageblockvideo.video_id), false, true);
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        jv jvVar = this.c;
        ay ayVar = jvVar.x;
        o oVar = jvVar.y;
        return new lh9(i != 0 ? new uw(jvVar.getContext(), oVar, ayVar, 2) : new zv(jvVar.getContext(), oVar, ayVar, 2));
    }
}
