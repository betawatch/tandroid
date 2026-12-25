// default package

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class c2c extends te4 {
    public final Rect o;
    public final /* synthetic */ e2c p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2c(e2c e2cVar, e2c e2cVar2) {
        super(e2cVar2);
        this.p = e2cVar;
        this.o = new Rect();
    }

    @Override // te4
    public final int g(float f, float f2) {
        int i;
        e2c e2cVar = this.p;
        int childCount = e2cVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            x1c e = e2cVar.e(i2);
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

    @Override // te4
    public final void h(ArrayList arrayList) {
        e2c e2cVar = this.p;
        int childCount = e2cVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            x1c e = e2cVar.e(i);
            if (e.k > 0 && e.l > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
    }

    @Override // te4
    public final void l(int i, v4 v4Var) {
        Rect rect = this.o;
        if (i >= 0) {
            e2c e2cVar = this.p;
            if (i < e2cVar.getChildCount()) {
                x1c e = e2cVar.e(i);
                int i2 = e.p;
                int i3 = e.q;
                rect.set(i2, i3, e.k + i2, e.l + i3);
                v4Var.h(rect);
                v4Var.i("android.widget.TextView");
                v4Var.a.setEnabled(true);
                w1c w1cVar = e.b;
                CharSequence text = w1cVar != null ? w1cVar.getText() : null;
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
