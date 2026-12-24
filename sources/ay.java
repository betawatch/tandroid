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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ay implements w6c, nw7, c3c {
    public SpannableStringBuilder H;
    public int I = -1;
    public int J = -1;
    public int K = -1;
    public yn L;
    public ArrayList M;
    public Stack N;
    public AtomicReference O;
    public View P;
    public final iv5 a;
    public View b;
    public boolean c;
    public StaticLayout d;
    public lj6 e;
    public lj6 f;
    public lj6 h;
    public TL_iv.PageBlock n;
    public TL_iv.RichText r;
    public int s;
    public int w;
    public int x;
    public CharSequence y;

    public ay(iv5 iv5Var) {
        this.a = iv5Var;
    }

    @Override // w6c, nw7
    public final Layout a() {
        return this.d;
    }

    @Override // c3c
    public final int b() {
        return 0;
    }

    @Override // w6c
    public final Rect c() {
        return null;
    }

    @Override // c3c
    public final void d(Canvas canvas, View view) {
        float width;
        Object obj;
        TL_iv.RichText richText;
        this.c = true;
        this.b = view;
        iv5 iv5Var = this.a;
        float f = 0.0f;
        if (iv5Var.I.isEmpty()) {
            this.h = null;
        } else {
            oy oyVar = (oy) iv5Var.I.get(iv5Var.K);
            if (oyVar.c != this.n || ((obj = oyVar.b) != (richText = this.r) && (!(obj instanceof String) || richText != null))) {
                this.h = null;
            } else if (-1 != oyVar.a) {
                lj6 lj6Var = new lj6(true);
                this.h = lj6Var;
                lj6Var.n = false;
                lj6Var.d(this.d, oyVar.a, 0.0f);
                this.h.o = 0;
                StaticLayout staticLayout = this.d;
                int i = oyVar.a;
                staticLayout.getSelectionPath(i, iv5Var.J.length() + i, this.h);
                this.h.n = true;
            }
        }
        lj6 lj6Var2 = this.h;
        if (lj6Var2 != null) {
            canvas.drawPath(lj6Var2, o.D1);
        }
        lj6 lj6Var3 = this.e;
        if (lj6Var3 != null) {
            canvas.drawPath(lj6Var3, o.C1);
        }
        lj6 lj6Var4 = this.f;
        if (lj6Var4 != null) {
            canvas.drawPath(lj6Var4, o.E1);
        }
        if (iv5Var.c.h(canvas, this)) {
            view.invalidate();
        }
        if (iv5Var.d == this && iv5Var.b == null && iv5Var.h) {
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
            y8b.g(view, false, this.d.getPaint().getColor(), 0, this.O, 0, this.d, this.M, canvas, false);
        }
        this.c = false;
    }

    @Override // nw7
    public final boolean e() {
        return false;
    }

    @Override // nw7
    public final View f() {
        View view = this.P;
        return view != null ? view : this.b;
    }

    @Override // nw7
    public final String g() {
        return null;
    }

    @Override // w6c
    public final CharSequence getPrefix() {
        return this.y;
    }

    @Override // w6c
    public final int getRow() {
        return this.x;
    }

    @Override // w6c
    public final CharSequence getText() {
        return this.d.getText();
    }

    @Override // w6c
    public final int getX() {
        return this.s;
    }

    @Override // w6c
    public final int getY() {
        return this.w;
    }

    @Override // c3c
    public final void h(View view) {
        if (view == null) {
            view = this.P;
        }
        co.release(view, this.L);
        this.P = null;
    }

    @Override // c3c
    public final void i(int i) {
        this.x = i;
    }

    @Override // c3c
    public final void j(int i) {
        this.w = i;
    }

    @Override // c3c
    public final void k(View view) {
        this.P = view;
        StaticLayout staticLayout = this.d;
        if (staticLayout != null) {
            this.L = co.update(0, view, false, this.L, staticLayout);
        }
    }

    @Override // c3c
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
