// default package

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hrb extends u94 {
    public final Rect o;
    public final /* synthetic */ jrb p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hrb(jrb jrbVar, jrb jrbVar2) {
        super(jrbVar2);
        this.p = jrbVar;
        this.o = new Rect();
    }

    @Override // u94
    public final int g(float f, float f2) {
        int i;
        jrb jrbVar = this.p;
        int childCount = jrbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            crb e = jrbVar.e(i2);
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

    @Override // u94
    public final void h(ArrayList arrayList) {
        jrb jrbVar = this.p;
        int childCount = jrbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            crb e = jrbVar.e(i);
            if (e.k > 0 && e.l > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
    }

    @Override // u94
    public final void l(int i, v4 v4Var) {
        Rect rect = this.o;
        if (i >= 0) {
            jrb jrbVar = this.p;
            if (i < jrbVar.getChildCount()) {
                crb e = jrbVar.e(i);
                int i2 = e.p;
                int i3 = e.q;
                rect.set(i2, i3, e.k + i2, e.l + i3);
                v4Var.h(rect);
                v4Var.i("android.widget.TextView");
                v4Var.a.setEnabled(true);
                brb brbVar = e.b;
                CharSequence text = brbVar != null ? brbVar.getText() : null;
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
