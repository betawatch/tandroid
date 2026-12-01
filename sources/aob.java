// default package

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class aob extends t84 {
    public final Rect o;
    public final /* synthetic */ cob p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aob(cob cobVar, cob cobVar2) {
        super(cobVar2);
        this.p = cobVar;
        this.o = new Rect();
    }

    @Override // t84
    public final int g(float f, float f2) {
        int i;
        cob cobVar = this.p;
        int childCount = cobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            vnb e = cobVar.e(i2);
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

    @Override // t84
    public final void h(ArrayList arrayList) {
        cob cobVar = this.p;
        int childCount = cobVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            vnb e = cobVar.e(i);
            if (e.k > 0 && e.l > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
    }

    @Override // t84
    public final void l(int i, v4 v4Var) {
        Rect rect = this.o;
        if (i >= 0) {
            cob cobVar = this.p;
            if (i < cobVar.getChildCount()) {
                vnb e = cobVar.e(i);
                int i2 = e.p;
                int i3 = e.q;
                rect.set(i2, i3, e.k + i2, e.l + i3);
                v4Var.h(rect);
                v4Var.i("android.widget.TextView");
                v4Var.a.setEnabled(true);
                unb unbVar = e.b;
                CharSequence text = unbVar != null ? unbVar.getText() : null;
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
