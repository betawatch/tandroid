// default package

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mlb extends v74 {
    public final Rect o;
    public final /* synthetic */ olb p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mlb(olb olbVar, olb olbVar2) {
        super(olbVar2);
        this.p = olbVar;
        this.o = new Rect();
    }

    @Override // v74
    public final int g(float f, float f2) {
        int i;
        olb olbVar = this.p;
        int childCount = olbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            hlb e = olbVar.e(i2);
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

    @Override // v74
    public final void h(ArrayList arrayList) {
        olb olbVar = this.p;
        int childCount = olbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            hlb e = olbVar.e(i);
            if (e.k > 0 && e.l > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
    }

    @Override // v74
    public final void l(int i, v4 v4Var) {
        Rect rect = this.o;
        if (i >= 0) {
            olb olbVar = this.p;
            if (i < olbVar.getChildCount()) {
                hlb e = olbVar.e(i);
                int i2 = e.p;
                int i3 = e.q;
                rect.set(i2, i3, e.k + i2, e.l + i3);
                v4Var.h(rect);
                v4Var.i("android.widget.TextView");
                v4Var.a.setEnabled(true);
                glb glbVar = e.b;
                CharSequence text = glbVar != null ? glbVar.getText() : null;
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
