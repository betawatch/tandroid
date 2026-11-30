// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mf5 extends LinearLayout implements qrb {
    public final lu3 a;
    public boolean b;
    public int c;
    public vf4 d;
    public String e;
    public final lf5 f;
    public final /* synthetic */ pf5 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf5(pf5 pf5Var, Context context) {
        super(context);
        this.h = pf5Var;
        this.f = new lf5(this);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        vsb.X(textView, xrb.j5, null);
        textView.setText("t.me/addemoji/");
        lu3 lu3Var = new lu3(context, null);
        this.a = lu3Var;
        lu3Var.setLines(1);
        lu3Var.setSingleLine(true);
        lu3Var.setInputType(TLObject.FLAG_14);
        lu3Var.setTextSize(1, 16.0f);
        vsb.X(lu3Var, xrb.Le, null);
        vsb.G(lu3Var, xrb.Yc, null);
        vsb.C(lu3Var, xrb.lg, null);
        int i = xrb.Me;
        vsb.l(lu3Var, 34, i, null);
        vsb.D(lu3Var, i, null);
        vsb.l(lu3Var, 30, xrb.Ne, null);
        vsb.l(lu3Var, 36, xrb.mg, null);
        lu3Var.setBackground(null);
        lu3Var.setHint(xd6.M0(2131754426, null));
        addView(textView, rwe.t(-2, -2, 16, 20, 0, 0, 0));
        addView(lu3Var, rwe.t(-1, -2, 16, -4, 0, 0, 0));
        vsb.h(xrb.d6, null, this);
        setPadding(0, hl.M(5.0f), 0, hl.M(5.0f));
        setWillNotDraw(false);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(hl.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, xrb.j0);
        }
    }

    @Override // qrb
    public final void updateColors() {
        lu3 lu3Var = this.a;
        try {
            lu3Var.setHintColor(xrb.w0(null, xrb.Me, false));
            lu3Var.setCursorColor(xrb.w0(null, xrb.Ne, false));
            lu3Var.setHandlesColor(xrb.w0(null, xrb.mg, false));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
