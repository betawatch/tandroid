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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ay implements p5c, zv7, w1c {
    public SpannableStringBuilder H;
    public int I = -1;
    public int J = -1;
    public int K = -1;
    public yn L;
    public ArrayList M;
    public Stack N;
    public AtomicReference O;
    public View P;
    public final ev5 a;
    public View b;
    public boolean c;
    public StaticLayout d;
    public jj6 e;
    public jj6 f;
    public jj6 h;
    public TL_iv.PageBlock n;
    public TL_iv.RichText r;
    public int s;
    public int w;
    public int x;
    public CharSequence y;

    public ay(ev5 ev5Var) {
        this.a = ev5Var;
    }

    @Override // p5c, zv7
    public final Layout a() {
        return this.d;
    }

    @Override // w1c
    public final int b() {
        return 0;
    }

    @Override // p5c
    public final Rect c() {
        return null;
    }

    @Override // w1c
    public final void d(Canvas canvas, View view) {
        float width;
        Object obj;
        TL_iv.RichText richText;
        this.c = true;
        this.b = view;
        ev5 ev5Var = this.a;
        float f = 0.0f;
        if (ev5Var.I.isEmpty()) {
            this.h = null;
        } else {
            oy oyVar = (oy) ev5Var.I.get(ev5Var.K);
            if (oyVar.c != this.n || ((obj = oyVar.b) != (richText = this.r) && (!(obj instanceof String) || richText != null))) {
                this.h = null;
            } else if (-1 != oyVar.a) {
                jj6 jj6Var = new jj6(true);
                this.h = jj6Var;
                jj6Var.n = false;
                jj6Var.d(this.d, oyVar.a, 0.0f);
                this.h.o = 0;
                StaticLayout staticLayout = this.d;
                int i = oyVar.a;
                staticLayout.getSelectionPath(i, ev5Var.J.length() + i, this.h);
                this.h.n = true;
            }
        }
        jj6 jj6Var2 = this.h;
        if (jj6Var2 != null) {
            canvas.drawPath(jj6Var2, o.D1);
        }
        jj6 jj6Var3 = this.e;
        if (jj6Var3 != null) {
            canvas.drawPath(jj6Var3, o.C1);
        }
        jj6 jj6Var4 = this.f;
        if (jj6Var4 != null) {
            canvas.drawPath(jj6Var4, o.E1);
        }
        if (ev5Var.c.h(canvas, this)) {
            view.invalidate();
        }
        if (ev5Var.d == this && ev5Var.b == null && ev5Var.h) {
            int lineCount = this.d.getLineCount();
            StaticLayout staticLayout2 = this.d;
            if (lineCount == 1) {
                width = staticLayout2.getLineWidth(0);
                f = this.d.getLineLeft(0);
            } else {
                width = staticLayout2.getWidth();
            }
            canvas.drawRect((-cn.M(2.0f)) + f, 0.0f, f + width + cn.M(2.0f), this.d.getHeight(), o.B1);
        }
        ArrayList arrayList = this.M;
        if (arrayList == null || arrayList.isEmpty()) {
            this.d.draw(canvas);
        } else {
            z7b.g(view, false, this.d.getPaint().getColor(), 0, this.O, 0, this.d, this.M, canvas, false);
        }
        this.c = false;
    }

    @Override // zv7
    public final boolean e() {
        return false;
    }

    @Override // zv7
    public final View f() {
        View view = this.P;
        return view != null ? view : this.b;
    }

    @Override // zv7
    public final String g() {
        return null;
    }

    @Override // p5c
    public final CharSequence getPrefix() {
        return this.y;
    }

    @Override // p5c
    public final int getRow() {
        return this.x;
    }

    @Override // p5c
    public final CharSequence getText() {
        return this.d.getText();
    }

    @Override // p5c
    public final int getX() {
        return this.s;
    }

    @Override // p5c
    public final int getY() {
        return this.w;
    }

    @Override // w1c
    public final void h(View view) {
        if (view == null) {
            view = this.P;
        }
        co.release(view, this.L);
        this.P = null;
    }

    @Override // w1c
    public final void i(int i) {
        this.x = i;
    }

    @Override // w1c
    public final void j(int i) {
        this.w = i;
    }

    @Override // w1c
    public final void k(View view) {
        this.P = view;
        StaticLayout staticLayout = this.d;
        if (staticLayout != null) {
            this.L = co.update(0, view, false, this.L, staticLayout);
        }
    }

    @Override // w1c
    public final void l(int i) {
        this.s = i;
    }

    public final int m() {
        int i = this.I;
        if (i != -1) {
            return i;
        }
        this.I = this.d.getWidth();
        int i2 = 0;
        while (true) {
            int lineCount = this.d.getLineCount();
            int i3 = this.I;
            if (i2 >= lineCount) {
                return i3;
            }
            this.I = Math.min(i3, (int) this.d.getLineLeft(i2));
            i2++;
        }
    }

    public final int n() {
        int i = this.J;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        this.J = 0;
        while (true) {
            int lineCount = this.d.getLineCount();
            int i3 = this.J;
            if (i2 >= lineCount) {
                return i3;
            }
            this.J = Math.max(i3, (int) this.d.getLineRight(i2));
            i2++;
        }
    }

    public final int o() {
        int i = this.K;
        if (i != -1) {
            return i;
        }
        this.K = 0;
        if (this.d.getLineCount() > 0) {
            this.K = Math.max(this.K, (int) this.d.getLineRight(r1.getLineCount() - 1));
        }
        return this.K;
    }
}
