// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class iw extends zo9 {
    public final /* synthetic */ lw c;

    public iw(lw lwVar) {
        this.c = lwVar;
    }

    @Override // zo9
    public final int b() {
        TL_iv.pageBlockCollage pageblockcollage = this.c.s;
        if (pageblockcollage == null) {
            return 0;
        }
        return pageblockcollage.items.size();
    }

    @Override // zo9
    public final int d(int i) {
        ArrayList<TL_iv.PageBlock> arrayList = this.c.s.items;
        return arrayList.get((arrayList.size() - i) - 1) instanceof TL_iv.pageBlockPhoto ? 0 : 1;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        lw lwVar = this.c;
        kw kwVar = lwVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = lwVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 == 0) {
            bx bxVar = (bx) view;
            bxVar.V = (xh7) kwVar.b.get(pageBlock);
            bxVar.a((TL_iv.pageBlockPhoto) pageBlock, lwVar.x.I.cached_page, false, true);
        } else {
            wx wxVar = (wx) view;
            wxVar.a0 = (xh7) kwVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            wxVar.b(pageblockvideo, (xx) lwVar.y.H.f(pageblockvideo.video_id), false, true);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        lw lwVar = this.c;
        dz dzVar = lwVar.x;
        o oVar = lwVar.y;
        return new eo9(i != 0 ? new wx(lwVar.getContext(), oVar, dzVar, 2) : new bx(lwVar.getContext(), oVar, dzVar, 2));
    }
}
