// default package

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class umb extends x74 {
    public final Rect o;
    public final /* synthetic */ wmb p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public umb(wmb wmbVar, wmb wmbVar2) {
        super(wmbVar2);
        this.p = wmbVar;
        this.o = new Rect();
    }

    @Override // x74
    public final int g(float f, float f2) {
        int i;
        wmb wmbVar = this.p;
        int childCount = wmbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            pmb e = wmbVar.e(i2);
            if (e.k > 0 && (i = e.l) > 0) {
                if (f >= e.p && f < r5 + r3) {
                    if (f2 >= e.q && f2 < r2 + i) {
                        return i2;
                    }
                }
            }
        }
        return TLObject.FLAG_31;
    }

    @Override // x74
    public final void h(ArrayList arrayList) {
        wmb wmbVar = this.p;
        int childCount = wmbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            pmb e = wmbVar.e(i);
            if (e.k > 0 && e.l > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
    }

    @Override // x74
    public final void l(int i, v4 v4Var) {
        Rect rect = this.o;
        if (i >= 0) {
            wmb wmbVar = this.p;
            if (i < wmbVar.getChildCount()) {
                pmb e = wmbVar.e(i);
                int i2 = e.p;
                int i3 = e.q;
                rect.set(i2, i3, e.k + i2, e.l + i3);
                v4Var.h(rect);
                v4Var.i("android.widget.TextView");
                v4Var.a.setEnabled(true);
                omb ombVar = e.b;
                CharSequence text = ombVar != null ? ombVar.getText() : null;
                if (text == null || text.length() == 0) {
                    text = " ";
                }
                v4Var.o(text);
                TL_iv.pageTableCell pagetablecell = e.c;
                if (pagetablecell == null || !pagetablecell.header) {
                    return;
                }
                v4Var.k(true);
                return;
            }
        }
        rect.set(0, 0, 1, 1);
        v4Var.h(rect);
        v4Var.p(false);
        v4Var.j("");
    }
}
