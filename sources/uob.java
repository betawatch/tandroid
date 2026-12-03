// default package

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class uob extends n94 {
    public final Rect o;
    public final /* synthetic */ wob p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uob(wob wobVar, wob wobVar2) {
        super(wobVar2);
        this.p = wobVar;
        this.o = new Rect();
    }

    @Override // n94
    public final int g(float f, float f2) {
        int i;
        wob wobVar = this.p;
        int childCount = wobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            pob e = wobVar.e(i2);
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

    @Override // n94
    public final void h(ArrayList arrayList) {
        wob wobVar = this.p;
        int childCount = wobVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            pob e = wobVar.e(i);
            if (e.k > 0 && e.l > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
    }

    @Override // n94
    public final void l(int i, v4 v4Var) {
        Rect rect = this.o;
        if (i >= 0) {
            wob wobVar = this.p;
            if (i < wobVar.getChildCount()) {
                pob e = wobVar.e(i);
                int i2 = e.p;
                int i3 = e.q;
                rect.set(i2, i3, e.k + i2, e.l + i3);
                v4Var.h(rect);
                v4Var.i("android.widget.TextView");
                v4Var.a.setEnabled(true);
                oob oobVar = e.b;
                CharSequence text = oobVar != null ? oobVar.getText() : null;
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
