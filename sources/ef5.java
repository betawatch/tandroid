// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ef5 extends LinearLayout implements xue {
    public final ou3 a;
    public boolean b;
    public int c;
    public f65 d;
    public String e;
    public final jx4 f;
    public final /* synthetic */ gf5 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef5(gf5 gf5Var, Context context) {
        super(context);
        this.h = gf5Var;
        this.f = new jx4(this, (byte) 6);
        TextView k = s98.k(context, 1, 16.0f);
        fwe.X(k, eve.d5, null);
        k.setText("t.me/addemoji/");
        ou3 ou3Var = new ou3(context, null);
        this.a = ou3Var;
        ou3Var.setLines(1);
        ou3Var.setSingleLine(true);
        ou3Var.setInputType(TLObject.FLAG_14);
        ou3Var.setTextSize(1, 16.0f);
        fwe.X(ou3Var, eve.Fe, null);
        fwe.G(ou3Var, eve.Sc, null);
        fwe.C(ou3Var, eve.fg, null);
        int i = eve.Ge;
        fwe.l(ou3Var, 34, i, null);
        fwe.D(ou3Var, i, null);
        fwe.l(ou3Var, 30, eve.He, null);
        fwe.l(ou3Var, 36, eve.gg, null);
        ou3Var.setBackground(null);
        ou3Var.setHint(md6.M0(2131754426, null));
        addView(k, f2i.t(-2, -2, 16, 20, 0, 0, 0));
        addView(ou3Var, f2i.t(-1, -2, 16, -4, 0, 0, 0));
        fwe.h(eve.X5, null, this);
        setPadding(0, pm.M(5.0f), 0, pm.M(5.0f));
        setWillNotDraw(false);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(pm.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, eve.h0);
        }
    }

    @Override // xue
    public final void updateColors() {
        ou3 ou3Var = this.a;
        try {
            ou3Var.setHintColor(eve.v0(null, eve.Ge, false));
            ou3Var.setCursorColor(eve.v0(null, eve.He, false));
            ou3Var.setHandlesColor(eve.v0(null, eve.gg, false));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
