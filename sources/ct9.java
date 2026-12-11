// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ct9 extends mm9 implements bwb, kub {
    public final ewb n;
    public final pn9 r;
    public at9 s;
    public final ArrayList w;
    public boolean x;

    public ct9(Context context, ewb ewbVar) {
        super(context);
        this.w = new ArrayList();
        this.n = ewbVar;
        f(am.M(16.0f), am.M(1.0f), am.M(16.0f), am.M(8.0f));
        pn9 pn9Var = new pn9(context, ewbVar);
        this.r = pn9Var;
        pn9Var.setPadding(am.M(2.0f), am.M(1.0f), am.M(2.0f), am.M(1.0f));
        pn9Var.setAllowNewlines(false);
        pn9Var.setInputType(147457);
        pn9Var.setGravity(8388659);
        pn9Var.setTextSize(1, Math.max(8, uma.R0 - 2));
        pn9Var.setTypeface(am.q1("fonts/rmedium.ttf"));
        pn9Var.setTextColorKey(jwb.Di);
        pn9Var.setAccentHint(true);
        pn9Var.setHint(jh6.M0(2131754005, null));
        pn9Var.setListener(new q79(this, (byte) 7));
        pn9Var.setDelegate(new hj9(this, (byte) 8));
        addView(pn9Var, b1f.e(-1, -2, 51));
        updateColors();
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.Di));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        at9 at9Var = this.s;
        lub textSelectionHelper = at9Var != null ? ((ip9) at9Var).a.getTextSelectionHelper() : null;
        if (textSelectionHelper != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            j(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                vub vubVar = (vub) arrayList.get(i);
                canvas.save();
                canvas.translate(vubVar.getX(), vubVar.getY());
                textSelectionHelper.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        wl0 wl0Var;
        at9 at9Var = this.s;
        if (at9Var == null || (wl0Var = this.a) == null) {
            return;
        }
        long j = wl0Var.t;
        TL_iv.RichText f = zt9.f(this.r.getText());
        HashMap hashMap = ((ip9) at9Var).a.v3;
        if (f == null || (f instanceof TL_iv.textEmpty)) {
            hashMap.remove(Long.valueOf(j));
        } else {
            hashMap.put(Long.valueOf(j), f);
        }
    }

    public wl0 getRow() {
        return this.a;
    }

    @Override // kub
    public final void j(ArrayList arrayList) {
        pn9 pn9Var = this.r;
        Layout layout = pn9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new zs9(layout, pn9Var.getPaddingLeft() + pn9Var.getLeft(), pn9Var.getPaddingTop() + pn9Var.getTop(), (byte) 0));
    }

    @Override // bwb
    public final void updateColors() {
        pn9 pn9Var = this.r;
        pn9Var.updateColors();
        int i = jwb.Di;
        ewb ewbVar = this.n;
        pn9Var.setTextColor(jwb.w0(i, ewbVar));
        pn9Var.setHintTextColor(jwb.r1(0.5f, jwb.w0(i, ewbVar)));
    }
}
