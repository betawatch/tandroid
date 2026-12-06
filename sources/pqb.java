// default package

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pqb extends r94 {
    public final Rect o;
    public final /* synthetic */ rqb p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pqb(rqb rqbVar, rqb rqbVar2) {
        super(rqbVar2);
        this.p = rqbVar;
        this.o = new Rect();
    }

    @Override // r94
    public final int g(float f, float f2) {
        int i;
        rqb rqbVar = this.p;
        int childCount = rqbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            kqb e = rqbVar.e(i2);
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

    @Override // r94
    public final void h(ArrayList arrayList) {
        rqb rqbVar = this.p;
        int childCount = rqbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            kqb e = rqbVar.e(i);
            if (e.k > 0 && e.l > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
    }

    @Override // r94
    public final void l(int i, v4 v4Var) {
        Rect rect = this.o;
        if (i >= 0) {
            rqb rqbVar = this.p;
            if (i < rqbVar.getChildCount()) {
                kqb e = rqbVar.e(i);
                int i2 = e.p;
                int i3 = e.q;
                rect.set(i2, i3, e.k + i2, e.l + i3);
                v4Var.h(rect);
                v4Var.i("android.widget.TextView");
                v4Var.a.setEnabled(true);
                jqb jqbVar = e.b;
                CharSequence text = jqbVar != null ? jqbVar.getText() : null;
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
