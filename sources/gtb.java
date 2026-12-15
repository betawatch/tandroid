// default package

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class gtb extends la4 {
    public final Rect o;
    public final /* synthetic */ itb p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gtb(itb itbVar, itb itbVar2) {
        super(itbVar2);
        this.p = itbVar;
        this.o = new Rect();
    }

    @Override // la4
    public final int g(float f, float f2) {
        int i;
        itb itbVar = this.p;
        int childCount = itbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            btb e = itbVar.e(i2);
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
        itb itbVar = this.p;
        int childCount = itbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            btb e = itbVar.e(i);
            if (e.k > 0 && e.l > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
    }

    @Override // la4
    public final void l(int i, v4 v4Var) {
        Rect rect = this.o;
        if (i >= 0) {
            itb itbVar = this.p;
            if (i < itbVar.getChildCount()) {
                btb e = itbVar.e(i);
                int i2 = e.p;
                int i3 = e.q;
                rect.set(i2, i3, e.k + i2, e.l + i3);
                v4Var.h(rect);
                v4Var.i("android.widget.TextView");
                v4Var.a.setEnabled(true);
                atb atbVar = e.b;
                CharSequence text = atbVar != null ? atbVar.getText() : null;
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
