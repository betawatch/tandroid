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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nw implements isb, tm7, nob {
    public SpannableStringBuilder E;
    public int F = -1;
    public int G = -1;
    public int H = -1;
    public km I;
    public ArrayList J;
    public Stack K;
    public AtomicReference L;
    public View M;
    public final rm5 a;
    public View b;
    public boolean c;
    public StaticLayout d;
    public ca6 e;
    public ca6 f;
    public ca6 h;
    public TL_iv.PageBlock n;
    public TL_iv.RichText r;
    public int s;
    public int w;
    public int x;
    public CharSequence y;

    public nw(rm5 rm5Var) {
        this.a = rm5Var;
    }

    @Override // isb
    public final Layout a() {
        return this.d;
    }

    @Override // nob
    public final int b() {
        return 0;
    }

    @Override // isb
    public final Rect c() {
        return null;
    }

    @Override // nob
    public final void d(Canvas canvas, View view) {
        float width;
        Object obj;
        TL_iv.RichText richText;
        this.c = true;
        this.b = view;
        rm5 rm5Var = this.a;
        float f = 0.0f;
        if (rm5Var.F.isEmpty()) {
            this.h = null;
        } else {
            ax axVar = (ax) rm5Var.F.get(rm5Var.H);
            if (axVar.c != this.n || ((obj = axVar.b) != (richText = this.r) && (!(obj instanceof String) || richText != null))) {
                this.h = null;
            } else if (-1 != axVar.a) {
                ca6 ca6Var = new ca6(true);
                this.h = ca6Var;
                ca6Var.n = false;
                ca6Var.d(this.d, axVar.a, 0.0f);
                this.h.o = 0;
                StaticLayout staticLayout = this.d;
                int i = axVar.a;
                staticLayout.getSelectionPath(i, rm5Var.G.length() + i, this.h);
                this.h.n = true;
            }
        }
        ca6 ca6Var2 = this.h;
        if (ca6Var2 != null) {
            canvas.drawPath(ca6Var2, o.A1);
        }
        ca6 ca6Var3 = this.e;
        if (ca6Var3 != null) {
            canvas.drawPath(ca6Var3, o.z1);
        }
        ca6 ca6Var4 = this.f;
        if (ca6Var4 != null) {
            canvas.drawPath(ca6Var4, o.B1);
        }
        if (rm5Var.c.h(canvas, this)) {
            view.invalidate();
        }
        if (rm5Var.d == this && rm5Var.b == null && rm5Var.h) {
            int lineCount = this.d.getLineCount();
            StaticLayout staticLayout2 = this.d;
            if (lineCount == 1) {
                width = staticLayout2.getLineWidth(0);
                f = this.d.getLineLeft(0);
            } else {
                width = staticLayout2.getWidth();
            }
            canvas.drawRect((-ol.M(2.0f)) + f, 0.0f, f + width + ol.M(2.0f), this.d.getHeight(), o.y1);
        }
        ArrayList arrayList = this.J;
        if (arrayList == null || arrayList.isEmpty()) {
            this.d.draw(canvas);
        } else {
            eva.h(view, false, this.d.getPaint().getColor(), 0, this.L, 0, this.d, this.J, canvas, false);
        }
        this.c = false;
    }

    @Override // tm7
    public final boolean e() {
        return false;
    }

    @Override // tm7
    public final View f() {
        View view = this.M;
        return view != null ? view : this.b;
    }

    @Override // tm7
    public final String g() {
        return null;
    }

    @Override // isb
    public final CharSequence getPrefix() {
        return this.y;
    }

    @Override // isb
    public final int getRow() {
        return this.x;
    }

    @Override // isb
    public final CharSequence getText() {
        return this.d.getText();
    }

    @Override // isb
    public final int getX() {
        return this.s;
    }

    @Override // isb
    public final int getY() {
        return this.w;
    }

    @Override // nob
    public final void h(View view) {
        if (view == null) {
            view = this.M;
        }
        om.release(view, this.I);
        this.M = null;
    }

    @Override // nob
    public final void i(int i) {
        this.x = i;
    }

    @Override // nob
    public final void j(int i) {
        this.w = i;
    }

    @Override // nob
    public final void k(View view) {
        this.M = view;
        StaticLayout staticLayout = this.d;
        if (staticLayout != null) {
            this.I = om.update(0, view, false, this.I, staticLayout);
        }
    }

    @Override // nob
    public final void l(int i) {
        this.s = i;
    }

    public final int m() {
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

    public final int n() {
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

    public final int o() {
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
