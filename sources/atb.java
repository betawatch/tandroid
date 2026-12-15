// default package

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class atb extends ka4 {
    public final Rect o;
    public final /* synthetic */ ctb p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public atb(ctb ctbVar, ctb ctbVar2) {
        super(ctbVar2);
        this.p = ctbVar;
        this.o = new Rect();
    }

    @Override // ka4
    public final int g(float f, float f2) {
        int i;
        ctb ctbVar = this.p;
        int childCount = ctbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            vsb e = ctbVar.e(i2);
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

    @Override // ka4
    public final void h(ArrayList arrayList) {
        ctb ctbVar = this.p;
        int childCount = ctbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            vsb e = ctbVar.e(i);
            if (e.k > 0 && e.l > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
    }

    @Override // ka4
    public final void l(int i, v4 v4Var) {
        Rect rect = this.o;
        if (i >= 0) {
            ctb ctbVar = this.p;
            if (i < ctbVar.getChildCount()) {
                vsb e = ctbVar.e(i);
                int i2 = e.p;
                int i3 = e.q;
                rect.set(i2, i3, e.k + i2, e.l + i3);
                v4Var.h(rect);
                v4Var.i("android.widget.TextView");
                v4Var.a.setEnabled(true);
                usb usbVar = e.b;
                CharSequence text = usbVar != null ? usbVar.getText() : null;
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
