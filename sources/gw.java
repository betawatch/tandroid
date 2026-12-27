// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gw extends to9 {
    public final /* synthetic */ jw c;

    public gw(jw jwVar) {
        this.c = jwVar;
    }

    @Override // to9
    public final int b() {
        TL_iv.pageBlockCollage pageblockcollage = this.c.s;
        if (pageblockcollage == null) {
            return 0;
        }
        return pageblockcollage.items.size();
    }

    @Override // to9
    public final int d(int i) {
        ArrayList<TL_iv.PageBlock> arrayList = this.c.s.items;
        return arrayList.get((arrayList.size() - i) - 1) instanceof TL_iv.pageBlockPhoto ? 0 : 1;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        jw jwVar = this.c;
        iw iwVar = jwVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = jwVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 == 0) {
            zw zwVar = (zw) view;
            zwVar.V = (nh7) iwVar.b.get(pageBlock);
            zwVar.a((TL_iv.pageBlockPhoto) pageBlock, jwVar.x.I.cached_page, false, true);
        } else {
            ux uxVar = (ux) view;
            uxVar.a0 = (nh7) iwVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            uxVar.b(pageblockvideo, (vx) jwVar.y.H.f(pageblockvideo.video_id), false, true);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        jw jwVar = this.c;
        bz bzVar = jwVar.x;
        o oVar = jwVar.y;
        return new yn9(i != 0 ? new ux(jwVar.getContext(), oVar, bzVar, 2) : new zw(jwVar.getContext(), oVar, bzVar, 2));
    }
}
