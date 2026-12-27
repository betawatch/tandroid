// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class pv9 {
    public final jw9 a;
    public final bqd b;
    public final ov9 c;
    public boolean d;

    public pv9(Context context, bqd bqdVar, ov9 ov9Var) {
        this.b = bqdVar;
        this.c = ov9Var;
        jw9 jw9Var = new jw9(context, bqdVar);
        this.a = jw9Var;
        jw9Var.setPadding(an.M(2.0f), an.M(4.0f), an.M(2.0f), an.M(2.0f));
        jw9Var.setAllowNewlines(false);
        jw9Var.setInputType(147457);
        jw9Var.setGravity(8388659);
        jw9Var.setTextSize(1, Math.max(8, pwa.S0 - 2));
        jw9Var.setHint(oo6.M0(2131754447, null));
        byte b = 26;
        jw9Var.setListener(new ts4(this, ov9Var, false, b));
        jw9Var.setDelegate(new hk8(this, ov9Var, b));
        a();
    }

    public static void d(TL_iv.PageBlock pageBlock) {
        if (pageBlock != null) {
            c5c c5cVar = pageBlock.caption;
            if (c5cVar == null) {
                c5cVar = new c5c();
                pageBlock.caption = c5cVar;
            }
            if (c5cVar.text == null) {
                c5cVar.text = new TL_iv.textEmpty();
            }
            c5c c5cVar2 = pageBlock.caption;
            if (c5cVar2.credit == null) {
                c5cVar2.credit = new TL_iv.textEmpty();
            }
        }
    }

    public final void a() {
        jw9 jw9Var = this.a;
        jw9Var.updateColors();
        int i = fqd.A6;
        bqd bqdVar = this.b;
        fqd.u0(i, bqdVar);
        hrd.Y(jw9Var, hrd.K(0.5f, i), bqdVar);
        drd K = hrd.K(0.35f, i);
        hrd.n(jw9Var, 1, K.a, -1, 2, K.d, bqdVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        jn0 b1 = this.c.b1();
        if (b1 == null || (pageBlock = b1.b) == null) {
            return;
        }
        d(pageBlock);
        TL_iv.RichText richText = b1.b.caption.text;
        String l = s2a.l(richText);
        jw9 jw9Var = this.a;
        if (String.valueOf(jw9Var.getText()).equals(l)) {
            return;
        }
        jw9Var.setTextSilently(s2a.r(richText, null, true));
        jw9Var.f();
    }

    public final void c(Canvas canvas) {
        ov9 ov9Var = this.c;
        hod E0 = ov9Var.E0();
        if (E0 != null) {
            if (this.a.getLayout() != null) {
                canvas.save();
                canvas.translate(r4.getPaddingLeft() + r4.getLeft(), r4.getPaddingTop() + r4.getTop());
                E0.Y(canvas, ov9Var.X0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        jw9 jw9Var = this.a;
        Layout layout = jw9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new nv9(this, layout, jw9Var.getPaddingLeft() + jw9Var.getLeft(), jw9Var.getPaddingTop() + jw9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        jw9 jw9Var = this.a;
        Layout layout = jw9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (jw9Var.getPaddingLeft() + jw9Var.getLeft());
        int paddingTop = i2 - (jw9Var.getPaddingTop() + jw9Var.getTop());
        if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
            float f = paddingLeft;
            if (f >= layout.getLineLeft(lineForVertical) && f <= layout.getLineRight(lineForVertical)) {
                return true;
            }
        }
        return false;
    }

    public final void g(int i, int i2, int i3, int i4) {
        int M = an.M(16.0f) + i;
        int max = Math.max(M, (i3 - i2) - an.M(16.0f));
        jw9 jw9Var = this.a;
        jw9Var.layout(M, i4, max, jw9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (an.M(16.0f) << 1)), TLObject.FLAG_30);
        jw9 jw9Var = this.a;
        jw9Var.measure(makeMeasureSpec, 0);
        return jw9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        jn0 b1 = this.c.b1();
        if (b1 == null || (pageBlock = b1.b) == null) {
            return;
        }
        d(pageBlock);
        b1.b.caption.text = s2a.f(this.a.getText());
    }
}
