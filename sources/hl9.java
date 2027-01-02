// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class hl9 extends lf9 implements xue, ete {
    public final ave n;
    public final kg9 r;
    public xh9 s;
    public final ArrayList w;
    public boolean x;

    public hl9(Context context, ave aveVar) {
        super(context);
        this.w = new ArrayList();
        this.n = aveVar;
        g(pm.M(16.0f), pm.M(1.0f), pm.M(16.0f), pm.M(8.0f));
        kg9 kg9Var = new kg9(context, aveVar);
        this.r = kg9Var;
        kg9Var.setPadding(pm.M(2.0f), pm.M(1.0f), pm.M(2.0f), pm.M(1.0f));
        kg9Var.setAllowNewlines(false);
        kg9Var.setInputType(147457);
        kg9Var.setGravity(8388659);
        kg9Var.setTextSize(1, Math.max(8, yda.S0 - 2));
        kg9Var.setTypeface(pm.r1("fonts/rmedium.ttf"));
        kg9Var.setTextColorKey(eve.xi);
        kg9Var.setAccentHint(true);
        kg9Var.setHint(md6.M0(2131753973, null));
        kg9Var.setListener(new i88(this, (byte) 18));
        kg9Var.setDelegate(new jx8((Object) this, (byte) 17));
        addView(kg9Var, f2i.e(-1, -2, 51));
        updateColors();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.xi));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xh9 xh9Var = this.s;
        fte textSelectionHelper = xh9Var != null ? xh9Var.a.getTextSelectionHelper() : null;
        if (textSelectionHelper != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            i(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                ote oteVar = (ote) arrayList.get(i);
                canvas.save();
                canvas.translate(oteVar.getX(), oteVar.getY());
                textSelectionHelper.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public em0 getRow() {
        return this.a;
    }

    public final void h() {
        em0 em0Var;
        xh9 xh9Var = this.s;
        if (xh9Var == null || (em0Var = this.a) == null) {
            return;
        }
        long j = em0Var.t;
        qrc f = gqg.f(this.r.getText());
        HashMap hashMap = xh9Var.a.x3;
        if (f == null || (f instanceof fsc)) {
            hashMap.remove(Long.valueOf(j));
        } else {
            hashMap.put(Long.valueOf(j), f);
        }
    }

    @Override // ete
    public final void i(ArrayList arrayList) {
        kg9 kg9Var = this.r;
        Layout layout = kg9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new fl9(layout, kg9Var.getPaddingLeft() + kg9Var.getLeft(), kg9Var.getPaddingTop() + kg9Var.getTop(), (byte) 0));
    }

    @Override // xue
    public final void updateColors() {
        kg9 kg9Var = this.r;
        kg9Var.updateColors();
        int i = eve.xi;
        ave aveVar = this.n;
        kg9Var.setTextColor(eve.u0(i, aveVar));
        kg9Var.setHintTextColor(eve.q1(0.5f, eve.u0(i, aveVar)));
    }
}
