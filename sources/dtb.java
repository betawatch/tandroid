// default package

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dtb extends la4 {
    public final Rect o;
    public final /* synthetic */ ftb p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dtb(ftb ftbVar, ftb ftbVar2) {
        super(ftbVar2);
        this.p = ftbVar;
        this.o = new Rect();
    }

    @Override // la4
    public final int g(float f, float f2) {
        int i;
        ftb ftbVar = this.p;
        int childCount = ftbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ysb e = ftbVar.e(i2);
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

    @Override // la4
    public final void h(ArrayList arrayList) {
        ftb ftbVar = this.p;
        int childCount = ftbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ysb e = ftbVar.e(i);
            if (e.k > 0 && e.l > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
    }

    @Override // la4
    public final void l(int i, v4 v4Var) {
        Rect rect = this.o;
        if (i >= 0) {
            ftb ftbVar = this.p;
            if (i < ftbVar.getChildCount()) {
                ysb e = ftbVar.e(i);
                int i2 = e.p;
                int i3 = e.q;
                rect.set(i2, i3, e.k + i2, e.l + i3);
                v4Var.h(rect);
                v4Var.i("android.widget.TextView");
                v4Var.a.setEnabled(true);
                xsb xsbVar = e.b;
                CharSequence text = xsbVar != null ? xsbVar.getText() : null;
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
