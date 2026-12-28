// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class jn9 {
    public final do9 a;
    public final wie b;
    public final in9 c;
    public boolean d;

    public jn9(Context context, wie wieVar, in9 in9Var) {
        this.b = wieVar;
        this.c = in9Var;
        do9 do9Var = new do9(context, wieVar);
        this.a = do9Var;
        do9Var.setPadding(nm.M(2.0f), nm.M(4.0f), nm.M(2.0f), nm.M(2.0f));
        do9Var.setAllowNewlines(false);
        do9Var.setInputType(147457);
        do9Var.setGravity(8388659);
        do9Var.setTextSize(1, Math.max(8, fna.S0 - 2));
        do9Var.setHint(ki6.M0(2131754447, null));
        do9Var.setListener(new cj9(this, in9Var, (byte) 1));
        do9Var.setDelegate(new ed8((Object) this, (Object) in9Var, (byte) 26));
        a();
    }

    public static void d(TL_iv.PageBlock pageBlock) {
        if (pageBlock != null) {
            ghc ghcVar = pageBlock.caption;
            if (ghcVar == null) {
                ghcVar = new ghc();
                pageBlock.caption = ghcVar;
            }
            if (ghcVar.text == null) {
                ghcVar.text = new TL_iv.textEmpty();
            }
            ghc ghcVar2 = pageBlock.caption;
            if (ghcVar2.credit == null) {
                ghcVar2.credit = new TL_iv.textEmpty();
            }
        }
    }

    public final void a() {
        do9 do9Var = this.a;
        do9Var.updateColors();
        int i = aje.A6;
        wie wieVar = this.b;
        aje.u0(i, wieVar);
        cke.Y(do9Var, cke.K(0.5f, i), wieVar);
        yje K = cke.K(0.35f, i);
        cke.n(do9Var, 1, K.a, -1, 2, K.d, wieVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        nm0 J0 = this.c.J0();
        if (J0 == null || (pageBlock = J0.b) == null) {
            return;
        }
        d(pageBlock);
        TL_iv.RichText richText = J0.b.caption.text;
        String l = ju9.l(richText);
        do9 do9Var = this.a;
        if (String.valueOf(do9Var.getText()).equals(l)) {
            return;
        }
        do9Var.setTextSilently(ju9.r(richText, null, true));
        do9Var.f();
    }

    public final void c(Canvas canvas) {
        in9 in9Var = this.c;
        che u0 = in9Var.u0();
        if (u0 != null) {
            if (this.a.getLayout() != null) {
                canvas.save();
                canvas.translate(r4.getPaddingLeft() + r4.getLeft(), r4.getPaddingTop() + r4.getTop());
                u0.Y(canvas, in9Var.A0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        do9 do9Var = this.a;
        Layout layout = do9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new hn9(this, layout, do9Var.getPaddingLeft() + do9Var.getLeft(), do9Var.getPaddingTop() + do9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        do9 do9Var = this.a;
        Layout layout = do9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (do9Var.getPaddingLeft() + do9Var.getLeft());
        int paddingTop = i2 - (do9Var.getPaddingTop() + do9Var.getTop());
        if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
            float f = paddingLeft;
            if (f >= layout.getLineLeft(lineForVertical) && f <= layout.getLineRight(lineForVertical)) {
                return true;
            }
        }
        return false;
    }

    public final void g(int i, int i2, int i3, int i4) {
        int M = nm.M(16.0f) + i;
        int max = Math.max(M, (i3 - i2) - nm.M(16.0f));
        do9 do9Var = this.a;
        do9Var.layout(M, i4, max, do9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (nm.M(16.0f) << 1)), TLObject.FLAG_30);
        do9 do9Var = this.a;
        do9Var.measure(makeMeasureSpec, 0);
        return do9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        nm0 J0 = this.c.J0();
        if (J0 == null || (pageBlock = J0.b) == null) {
            return;
        }
        d(pageBlock);
        J0.b.caption.text = ju9.f(this.a.getText());
    }
}
