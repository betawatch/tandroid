// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class iv extends gn9 {
    public final /* synthetic */ lv c;

    public iv(lv lvVar) {
        this.c = lvVar;
    }

    @Override // gn9
    public final int b() {
        TL_iv.pageBlockCollage pageblockcollage = this.c.s;
        if (pageblockcollage == null) {
            return 0;
        }
        return pageblockcollage.items.size();
    }

    @Override // gn9
    public final int d(int i) {
        ArrayList<TL_iv.PageBlock> arrayList = this.c.s.items;
        return arrayList.get((arrayList.size() - i) - 1) instanceof TL_iv.pageBlockPhoto ? 0 : 1;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        lv lvVar = this.c;
        kv kvVar = lvVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = lvVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 == 0) {
            bw bwVar = (bw) view;
            bwVar.V = (mg7) kvVar.b.get(pageBlock);
            bwVar.a((TL_iv.pageBlockPhoto) pageBlock, lvVar.x.I.cached_page, false, true);
        } else {
            ww wwVar = (ww) view;
            wwVar.a0 = (mg7) kvVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            wwVar.b(pageblockvideo, (xw) lvVar.y.H.f(pageblockvideo.video_id), false, true);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        lv lvVar = this.c;
        dy dyVar = lvVar.x;
        o oVar = lvVar.y;
        return new lm9(i != 0 ? new ww(lvVar.getContext(), oVar, dyVar, 2) : new bw(lvVar.getContext(), oVar, dyVar, 2));
    }
}
