// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class iw extends zn9 {
    public final /* synthetic */ lw c;

    public iw(lw lwVar) {
        this.c = lwVar;
    }

    @Override // zn9
    public final int b() {
        TL_iv.pageBlockCollage pageblockcollage = this.c.s;
        if (pageblockcollage == null) {
            return 0;
        }
        return pageblockcollage.items.size();
    }

    @Override // zn9
    public final int d(int i) {
        ArrayList<TL_iv.PageBlock> arrayList = this.c.s.items;
        return arrayList.get((arrayList.size() - i) - 1) instanceof TL_iv.pageBlockPhoto ? 0 : 1;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        lw lwVar = this.c;
        kw kwVar = lwVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = lwVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 == 0) {
            bx bxVar = (bx) view;
            bxVar.V = (ih7) kwVar.b.get(pageBlock);
            bxVar.a((TL_iv.pageBlockPhoto) pageBlock, lwVar.x.I.cached_page, false, true);
        } else {
            wx wxVar = (wx) view;
            wxVar.a0 = (ih7) kwVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            wxVar.b(pageblockvideo, (xx) lwVar.y.H.f(pageblockvideo.video_id), false, true);
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        lw lwVar = this.c;
        dz dzVar = lwVar.x;
        o oVar = lwVar.y;
        return new en9(i != 0 ? new wx(lwVar.getContext(), oVar, dzVar, 2) : new bx(lwVar.getContext(), oVar, dzVar, 2));
    }
}
