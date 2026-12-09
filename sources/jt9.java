// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class jt9 extends vm9 implements fwb, oub {
    public final iwb n;
    public final yn9 r;
    public ht9 s;
    public final ArrayList w;
    public boolean x;

    public jt9(Context context, iwb iwbVar) {
        super(context);
        this.w = new ArrayList();
        this.n = iwbVar;
        f(bm.M(16.0f), bm.M(1.0f), bm.M(16.0f), bm.M(8.0f));
        yn9 yn9Var = new yn9(context, iwbVar);
        this.r = yn9Var;
        yn9Var.setPadding(bm.M(2.0f), bm.M(1.0f), bm.M(2.0f), bm.M(1.0f));
        yn9Var.setAllowNewlines(false);
        yn9Var.setInputType(147457);
        yn9Var.setGravity(8388659);
        yn9Var.setTextSize(1, Math.max(8, bna.R0 - 2));
        yn9Var.setTypeface(bm.q1("fonts/rmedium.ttf"));
        yn9Var.setTextColorKey(nwb.Di);
        yn9Var.setAccentHint(true);
        yn9Var.setHint(kh6.M0(2131754005, null));
        yn9Var.setListener(new sm9(this, (byte) 3));
        yn9Var.setDelegate(new qj9(this, (byte) 8));
        addView(yn9Var, k1f.e(-1, -2, 51));
        updateColors();
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.Di));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ht9 ht9Var = this.s;
        pub textSelectionHelper = ht9Var != null ? ((qp9) ht9Var).a.getTextSelectionHelper() : null;
        if (textSelectionHelper != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            j(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                zub zubVar = (zub) arrayList.get(i);
                canvas.save();
                canvas.translate(zubVar.getX(), zubVar.getY());
                textSelectionHelper.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        vl0 vl0Var;
        ht9 ht9Var = this.s;
        if (ht9Var == null || (vl0Var = this.a) == null) {
            return;
        }
        long j = vl0Var.t;
        TL_iv.RichText f = hu9.f(this.r.getText());
        HashMap hashMap = ((qp9) ht9Var).a.v3;
        if (f == null || (f instanceof TL_iv.textEmpty)) {
            hashMap.remove(Long.valueOf(j));
        } else {
            hashMap.put(Long.valueOf(j), f);
        }
    }

    public vl0 getRow() {
        return this.a;
    }

    @Override // oub
    public final void j(ArrayList arrayList) {
        yn9 yn9Var = this.r;
        Layout layout = yn9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new gt9(layout, yn9Var.getPaddingLeft() + yn9Var.getLeft(), yn9Var.getPaddingTop() + yn9Var.getTop(), (byte) 0));
    }

    @Override // fwb
    public final void updateColors() {
        yn9 yn9Var = this.r;
        yn9Var.updateColors();
        int i = nwb.Di;
        iwb iwbVar = this.n;
        yn9Var.setTextColor(nwb.w0(i, iwbVar));
        yn9Var.setHintTextColor(nwb.r1(0.5f, nwb.w0(i, iwbVar)));
    }
}
