// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sv extends gh9 {
    public final /* synthetic */ vv c;

    public sv(vv vvVar) {
        this.c = vvVar;
    }

    @Override // gh9
    public final int b() {
        TL_iv.pageBlockCollage pageblockcollage = this.c.s;
        if (pageblockcollage == null) {
            return 0;
        }
        return pageblockcollage.items.size();
    }

    @Override // gh9
    public final int d(int i) {
        ArrayList<TL_iv.PageBlock> arrayList = this.c.s.items;
        return arrayList.get((arrayList.size() - i) - 1) instanceof TL_iv.pageBlockPhoto ? 0 : 1;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        vv vvVar = this.c;
        uv uvVar = vvVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = vvVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 == 0) {
            lw lwVar = (lw) view;
            lwVar.V = (ub7) uvVar.b.get(pageBlock);
            lwVar.a((TL_iv.pageBlockPhoto) pageBlock, vvVar.x.I.cached_page, false, true);
        } else {
            gx gxVar = (gx) view;
            gxVar.a0 = (ub7) uvVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            gxVar.b(pageblockvideo, (hx) vvVar.y.H.f(pageblockvideo.video_id), false, true);
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        vv vvVar = this.c;
        my myVar = vvVar.x;
        l lVar = vvVar.y;
        return new mg9(i != 0 ? new gx(vvVar.getContext(), lVar, myVar, 2) : new lw(vvVar.getContext(), lVar, myVar, 2));
    }
}
