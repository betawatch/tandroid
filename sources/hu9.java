// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class hu9 extends rn9 implements oxb, xvb {
    public final rxb n;
    public final vo9 r;
    public fu9 s;
    public final ArrayList w;
    public boolean x;

    public hu9(Context context, rxb rxbVar) {
        super(context);
        this.w = new ArrayList();
        this.n = rxbVar;
        f(bm.M(16.0f), bm.M(1.0f), bm.M(16.0f), bm.M(8.0f));
        vo9 vo9Var = new vo9(context, rxbVar);
        this.r = vo9Var;
        vo9Var.setPadding(bm.M(2.0f), bm.M(1.0f), bm.M(2.0f), bm.M(1.0f));
        vo9Var.setAllowNewlines(false);
        vo9Var.setInputType(147457);
        vo9Var.setGravity(8388659);
        vo9Var.setTextSize(1, Math.max(8, doa.S0 - 2));
        vo9Var.setTypeface(bm.q1("fonts/rmedium.ttf"));
        vo9Var.setTextColorKey(vxb.xi);
        vo9Var.setAccentHint(true);
        vo9Var.setHint(fi6.M0(2131754005, null));
        vo9Var.setListener(new fv8(this, (byte) 9));
        vo9Var.setDelegate(new qn9(this, (byte) 7));
        addView(vo9Var, x2f.e(-1, -2, 51));
        updateColors();
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.xi));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        fu9 fu9Var = this.s;
        yvb textSelectionHelper = fu9Var != null ? ((nq9) fu9Var).a.getTextSelectionHelper() : null;
        if (textSelectionHelper != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            j(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                iwb iwbVar = (iwb) arrayList.get(i);
                canvas.save();
                canvas.translate(iwbVar.getX(), iwbVar.getY());
                textSelectionHelper.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        wl0 wl0Var;
        fu9 fu9Var = this.s;
        if (fu9Var == null || (wl0Var = this.a) == null) {
            return;
        }
        long j = wl0Var.t;
        TL_iv.RichText f = ev9.f(this.r.getText());
        HashMap hashMap = ((nq9) fu9Var).a.v3;
        if (f == null || (f instanceof TL_iv.textEmpty)) {
            hashMap.remove(Long.valueOf(j));
        } else {
            hashMap.put(Long.valueOf(j), f);
        }
    }

    public wl0 getRow() {
        return this.a;
    }

    @Override // xvb
    public final void j(ArrayList arrayList) {
        vo9 vo9Var = this.r;
        Layout layout = vo9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new eu9(layout, vo9Var.getPaddingLeft() + vo9Var.getLeft(), vo9Var.getPaddingTop() + vo9Var.getTop(), (byte) 0));
    }

    @Override // oxb
    public final void updateColors() {
        vo9 vo9Var = this.r;
        vo9Var.updateColors();
        int i = vxb.xi;
        rxb rxbVar = this.n;
        vo9Var.setTextColor(vxb.u0(i, rxbVar));
        vo9Var.setHintTextColor(vxb.p1(0.5f, vxb.u0(i, rxbVar)));
    }
}
