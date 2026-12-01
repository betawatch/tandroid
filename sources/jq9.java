// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class jq9 extends uj9 implements xsb, frb {
    public final atb n;
    public final xk9 r;
    public hq9 s;
    public final ArrayList w;
    public boolean x;

    public jq9(Context context, atb atbVar) {
        super(context);
        this.w = new ArrayList();
        this.n = atbVar;
        f(gl.M(16.0f), gl.M(1.0f), gl.M(16.0f), gl.M(8.0f));
        xk9 xk9Var = new xk9(context, atbVar);
        this.r = xk9Var;
        xk9Var.setPadding(gl.M(2.0f), gl.M(1.0f), gl.M(2.0f), gl.M(1.0f));
        xk9Var.setAllowNewlines(false);
        xk9Var.setInputType(147457);
        xk9Var.setGravity(8388659);
        xk9Var.setTextSize(1, Math.max(8, wja.S0 - 2));
        xk9Var.setTypeface(gl.o1("fonts/rmedium.ttf"));
        xk9Var.setTextColorKey(etb.Fi);
        xk9Var.setAccentHint(true);
        xk9Var.setHint(ue6.M0(2131754005, null));
        xk9Var.setListener(new jc9(this, (byte) 5));
        xk9Var.setDelegate(new tj9(this, (byte) 7));
        addView(xk9Var, vxe.e(-1, -2, 51));
        updateColors();
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.Fi));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hq9 hq9Var = this.s;
        grb textSelectionHelper = hq9Var != null ? ((pm9) hq9Var).a.getTextSelectionHelper() : null;
        if (textSelectionHelper != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            k(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                qrb qrbVar = (qrb) arrayList.get(i);
                canvas.save();
                canvas.translate(qrbVar.getX(), qrbVar.getY());
                textSelectionHelper.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        xk0 xk0Var;
        hq9 hq9Var = this.s;
        if (hq9Var == null || (xk0Var = this.a) == null) {
            return;
        }
        long j = xk0Var.t;
        TL_iv.RichText f = gr9.f(this.r.getText());
        HashMap hashMap = ((pm9) hq9Var).a.u3;
        if (f == null || (f instanceof TL_iv.textEmpty)) {
            hashMap.remove(Long.valueOf(j));
        } else {
            hashMap.put(Long.valueOf(j), f);
        }
    }

    public xk0 getRow() {
        return this.a;
    }

    @Override // frb
    public final void k(ArrayList arrayList) {
        xk9 xk9Var = this.r;
        Layout layout = xk9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new gq9(layout, xk9Var.getPaddingLeft() + xk9Var.getLeft(), xk9Var.getPaddingTop() + xk9Var.getTop(), (byte) 0));
    }

    @Override // xsb
    public final void updateColors() {
        xk9 xk9Var = this.r;
        xk9Var.updateColors();
        int i = etb.Fi;
        atb atbVar = this.n;
        xk9Var.setTextColor(etb.v0(i, atbVar));
        xk9Var.setHintTextColor(etb.p1(0.5f, etb.v0(i, atbVar)));
    }
}
