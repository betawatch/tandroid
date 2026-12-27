// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kp5 extends LinearLayout implements ypd {
    public final n04 a;
    public boolean b;
    public int c;
    public xe5 d;
    public String e;
    public final jp5 f;
    public final /* synthetic */ np5 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp5(np5 np5Var, Context context) {
        super(context);
        this.h = np5Var;
        this.f = new jp5(this);
        TextView k = dd9.k(context, 1, 16.0f);
        hrd.X(k, fqd.d5, null);
        k.setText("t.me/addemoji/");
        n04 n04Var = new n04(context, null);
        this.a = n04Var;
        n04Var.setLines(1);
        n04Var.setSingleLine(true);
        n04Var.setInputType(TLObject.FLAG_14);
        n04Var.setTextSize(1, 16.0f);
        hrd.X(n04Var, fqd.Fe, null);
        hrd.G(n04Var, fqd.Sc, null);
        hrd.C(n04Var, fqd.fg, null);
        int i = fqd.Ge;
        hrd.l(n04Var, 34, i, null);
        hrd.D(n04Var, i, null);
        hrd.l(n04Var, 30, fqd.He, null);
        hrd.l(n04Var, 36, fqd.gg, null);
        n04Var.setBackground(null);
        n04Var.setHint(oo6.M0(2131754426, null));
        addView(k, hyg.t(-2, -2, 16, 20, 0, 0, 0));
        addView(n04Var, hyg.t(-1, -2, 16, -4, 0, 0, 0));
        hrd.h(fqd.X5, null, this);
        setPadding(0, an.M(5.0f), 0, an.M(5.0f));
        setWillNotDraw(false);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(an.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, fqd.h0);
        }
    }

    @Override // ypd
    public final void updateColors() {
        n04 n04Var = this.a;
        try {
            n04Var.setHintColor(fqd.v0(null, fqd.Ge, false));
            n04Var.setCursorColor(fqd.v0(null, fqd.He, false));
            n04Var.setHandlesColor(fqd.v0(null, fqd.gg, false));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
