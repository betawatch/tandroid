// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.view.View;
import java.util.ArrayList;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bx implements mpb, xk7, rlb {
    public SpannableStringBuilder E;
    public int F = -1;
    public int G = -1;
    public int H = -1;
    public dn I;
    public ArrayList J;
    public Stack K;
    public AtomicReference L;
    public View M;
    public final rk5 a;
    public View b;
    public boolean c;
    public StaticLayout d;
    public d86 e;
    public d86 f;
    public d86 h;
    public TL_iv.PageBlock n;
    public TL_iv.RichText r;
    public int s;
    public int w;
    public int x;
    public CharSequence y;

    public bx(rk5 rk5Var) {
        this.a = rk5Var;
    }

    @Override // mpb, xk7
    public final Layout a() {
        return this.d;
    }

    @Override // rlb
    public final int b() {
        return 0;
    }

    @Override // mpb
    public final Rect c() {
        return null;
    }

    @Override // rlb
    public final void d(Canvas canvas, View view) {
        float width;
        Object obj;
        TL_iv.RichText richText;
        this.c = true;
        this.b = view;
        rk5 rk5Var = this.a;
        float f = 0.0f;
        if (rk5Var.F.isEmpty()) {
            this.h = null;
        } else {
            ox oxVar = (ox) rk5Var.F.get(rk5Var.H);
            if (oxVar.c != this.n || ((obj = oxVar.b) != (richText = this.r) && (!(obj instanceof String) || richText != null))) {
                this.h = null;
            } else if (-1 != oxVar.a) {
                d86 d86Var = new d86(true);
                this.h = d86Var;
                d86Var.n = false;
                d86Var.d(this.d, oxVar.a, 0.0f);
                this.h.o = 0;
                StaticLayout staticLayout = this.d;
                int i = oxVar.a;
                staticLayout.getSelectionPath(i, rk5Var.G.length() + i, this.h);
                this.h.n = true;
            }
        }
        d86 d86Var2 = this.h;
        if (d86Var2 != null) {
            canvas.drawPath(d86Var2, o.A1);
        }
        d86 d86Var3 = this.e;
        if (d86Var3 != null) {
            canvas.drawPath(d86Var3, o.z1);
        }
        d86 d86Var4 = this.f;
        if (d86Var4 != null) {
            canvas.drawPath(d86Var4, o.B1);
        }
        if (rk5Var.c.h(canvas, this)) {
            view.invalidate();
        }
        if (rk5Var.d == this && rk5Var.b == null && rk5Var.h) {
            int lineCount = this.d.getLineCount();
            StaticLayout staticLayout2 = this.d;
            if (lineCount == 1) {
                width = staticLayout2.getLineWidth(0);
                f = this.d.getLineLeft(0);
            } else {
                width = staticLayout2.getWidth();
            }
            canvas.drawRect((-hm.L(2.0f)) + f, 0.0f, f + width + hm.L(2.0f), this.d.getHeight(), o.y1);
        }
        ArrayList arrayList = this.J;
        if (arrayList == null || arrayList.isEmpty()) {
            this.d.draw(canvas);
        } else {
            isa.g(view, false, this.d.getPaint().getColor(), 0, this.L, 0, this.d, this.J, canvas, false);
        }
        this.c = false;
    }

    @Override // xk7
    public final View e() {
        View view = this.M;
        return view != null ? view : this.b;
    }

    @Override // rlb
    public final void f(View view) {
        if (view == null) {
            view = this.M;
        }
        hn.release(view, this.I);
        this.M = null;
    }

    @Override // rlb
    public final void g(int i) {
        this.x = i;
    }

    @Override // mpb
    public final CharSequence getPrefix() {
        return this.y;
    }

    @Override // mpb
    public final int getRow() {
        return this.x;
    }

    @Override // mpb
    public final CharSequence getText() {
        return this.d.getText();
    }

    @Override // mpb
    public final int getX() {
        return this.s;
    }

    @Override // mpb
    public final int getY() {
        return this.w;
    }

    @Override // rlb
    public final void h(int i) {
        this.w = i;
    }

    @Override // rlb
    public final void i(View view) {
        this.M = view;
        StaticLayout staticLayout = this.d;
        if (staticLayout != null) {
            this.I = hn.update(0, view, false, this.I, staticLayout);
        }
    }

    @Override // rlb
    public final void j(int i) {
        this.s = i;
    }

    public final int k() {
        int i = this.F;
        if (i != -1) {
            return i;
        }
        this.F = this.d.getWidth();
        int i2 = 0;
        while (true) {
            int lineCount = this.d.getLineCount();
            int i3 = this.F;
            if (i2 >= lineCount) {
                return i3;
            }
            this.F = Math.min(i3, (int) this.d.getLineLeft(i2));
            i2++;
        }
    }

    public final int l() {
        int i = this.G;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        this.G = 0;
        while (true) {
            int lineCount = this.d.getLineCount();
            int i3 = this.G;
            if (i2 >= lineCount) {
                return i3;
            }
            this.G = Math.max(i3, (int) this.d.getLineRight(i2));
            i2++;
        }
    }

    public final int m() {
        int i = this.H;
        if (i != -1) {
            return i;
        }
        this.H = 0;
        if (this.d.getLineCount() > 0) {
            this.H = Math.max(this.H, (int) this.d.getLineRight(r1.getLineCount() - 1));
        }
        return this.H;
    }
}
