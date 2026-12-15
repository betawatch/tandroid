// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class gv extends jg9 {
    public final /* synthetic */ jv c;

    public gv(jv jvVar) {
        this.c = jvVar;
    }

    @Override // jg9
    public final int b() {
        TL_iv.pageBlockCollage pageblockcollage = this.c.s;
        if (pageblockcollage == null) {
            return 0;
        }
        return pageblockcollage.items.size();
    }

    @Override // jg9
    public final int d(int i) {
        ArrayList<TL_iv.PageBlock> arrayList = this.c.s.items;
        return arrayList.get((arrayList.size() - i) - 1) instanceof TL_iv.pageBlockPhoto ? 0 : 1;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        jv jvVar = this.c;
        iv ivVar = jvVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = jvVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 == 0) {
            zv zvVar = (zv) view;
            zvVar.S = (ta7) ivVar.b.get(pageBlock);
            zvVar.a((TL_iv.pageBlockPhoto) pageBlock, jvVar.x.F.cached_page, false, true);
        } else {
            uw uwVar = (uw) view;
            uwVar.U = (ta7) ivVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            uwVar.b(pageblockvideo, (vw) jvVar.y.E.f(pageblockvideo.video_id), false, true);
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        jv jvVar = this.c;
        ay ayVar = jvVar.x;
        o oVar = jvVar.y;
        return new of9(i != 0 ? new uw(jvVar.getContext(), oVar, ayVar, 2) : new zv(jvVar.getContext(), oVar, ayVar, 2));
    }
}
