// default package

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class bob extends s84 {
    public final Rect o;
    public final /* synthetic */ dob p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bob(dob dobVar, dob dobVar2) {
        super(dobVar2);
        this.p = dobVar;
        this.o = new Rect();
    }

    @Override // s84
    public final int g(float f, float f2) {
        int i;
        dob dobVar = this.p;
        int childCount = dobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            wnb e = dobVar.e(i2);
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

    @Override // s84
    public final void h(ArrayList arrayList) {
        dob dobVar = this.p;
        int childCount = dobVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            wnb e = dobVar.e(i);
            if (e.k > 0 && e.l > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
    }

    @Override // s84
    public final void l(int i, v4 v4Var) {
        Rect rect = this.o;
        if (i >= 0) {
            dob dobVar = this.p;
            if (i < dobVar.getChildCount()) {
                wnb e = dobVar.e(i);
                int i2 = e.p;
                int i3 = e.q;
                rect.set(i2, i3, e.k + i2, e.l + i3);
                v4Var.h(rect);
                v4Var.i("android.widget.TextView");
                v4Var.a.setEnabled(true);
                vnb vnbVar = e.b;
                CharSequence text = vnbVar != null ? vnbVar.getText() : null;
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
