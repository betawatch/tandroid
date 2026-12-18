// default package

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class h1c extends rd4 {
    public final Rect o;
    public final /* synthetic */ j1c p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1c(j1c j1cVar, j1c j1cVar2) {
        super(j1cVar2);
        this.p = j1cVar;
        this.o = new Rect();
    }

    @Override // rd4
    public final int g(float f, float f2) {
        int i;
        j1c j1cVar = this.p;
        int childCount = j1cVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            c1c e = j1cVar.e(i2);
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

    @Override // rd4
    public final void h(ArrayList arrayList) {
        j1c j1cVar = this.p;
        int childCount = j1cVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            c1c e = j1cVar.e(i);
            if (e.k > 0 && e.l > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
    }

    @Override // rd4
    public final void l(int i, v4 v4Var) {
        Rect rect = this.o;
        if (i >= 0) {
            j1c j1cVar = this.p;
            if (i < j1cVar.getChildCount()) {
                c1c e = j1cVar.e(i);
                int i2 = e.p;
                int i3 = e.q;
                rect.set(i2, i3, e.k + i2, e.l + i3);
                v4Var.h(rect);
                v4Var.i("android.widget.TextView");
                v4Var.a.setEnabled(true);
                b1c b1cVar = e.b;
                CharSequence text = b1cVar != null ? b1cVar.getText() : null;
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
