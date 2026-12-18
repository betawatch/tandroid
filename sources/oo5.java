// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class oo5 extends LinearLayout implements c6c {
    public final lz3 a;
    public boolean b;
    public int c;
    public dg5 d;
    public String e;
    public final no5 f;
    public final /* synthetic */ ro5 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo5(ro5 ro5Var, Context context) {
        super(context);
        this.h = ro5Var;
        this.f = new no5(this);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        m7c.X(textView, j6c.d5, null);
        textView.setText("t.me/addemoji/");
        lz3 lz3Var = new lz3(context, null);
        this.a = lz3Var;
        lz3Var.setLines(1);
        lz3Var.setSingleLine(true);
        lz3Var.setInputType(TLObject.FLAG_14);
        lz3Var.setTextSize(1, 16.0f);
        m7c.X(lz3Var, j6c.Fe, null);
        m7c.G(lz3Var, j6c.Sc, null);
        m7c.C(lz3Var, j6c.fg, null);
        int i = j6c.Ge;
        m7c.l(lz3Var, 34, i, null);
        m7c.D(lz3Var, i, null);
        m7c.l(lz3Var, 30, j6c.He, null);
        m7c.l(lz3Var, 36, j6c.gg, null);
        lz3Var.setBackground(null);
        lz3Var.setHint(on6.M0(2131754426, null));
        addView(textView, zdf.t(-2, -2, 16, 20, 0, 0, 0));
        addView(lz3Var, zdf.t(-1, -2, 16, -4, 0, 0, 0));
        m7c.h(j6c.X5, null, this);
        setPadding(0, cm.M(5.0f), 0, cm.M(5.0f));
        setWillNotDraw(false);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(cm.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, j6c.h0);
        }
    }

    @Override // c6c
    public final void updateColors() {
        lz3 lz3Var = this.a;
        try {
            lz3Var.setHintColor(j6c.v0(null, j6c.Ge, false));
            lz3Var.setCursorColor(j6c.v0(null, j6c.He, false));
            lz3Var.setHandlesColor(j6c.v0(null, j6c.gg, false));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
