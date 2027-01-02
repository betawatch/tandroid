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
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gx implements ote, pj7, dqe {
    public SpannableStringBuilder H;
    public int I = -1;
    public int J = -1;
    public int K = -1;
    public ln L;
    public ArrayList M;
    public Stack N;
    public AtomicReference O;
    public View P;
    public final ik5 a;
    public View b;
    public boolean c;
    public StaticLayout d;
    public n76 e;
    public n76 f;
    public n76 h;
    public oic n;
    public qrc r;
    public int s;
    public int w;
    public int x;
    public CharSequence y;

    public gx(ik5 ik5Var) {
        this.a = ik5Var;
    }

    @Override // ote
    public final Layout a() {
        return this.d;
    }

    @Override // dqe
    public final int b() {
        return 0;
    }

    @Override // ote
    public final Rect c() {
        return null;
    }

    @Override // dqe
    public final void d(Canvas canvas, View view) {
        float width;
        Object obj;
        qrc qrcVar;
        this.c = true;
        this.b = view;
        ik5 ik5Var = this.a;
        float f = 0.0f;
        if (ik5Var.I.isEmpty()) {
            this.h = null;
        } else {
            sx sxVar = (sx) ik5Var.I.get(ik5Var.K);
            if (sxVar.c != this.n || ((obj = sxVar.b) != (qrcVar = this.r) && (!(obj instanceof String) || qrcVar != null))) {
                this.h = null;
            } else if (-1 != sxVar.a) {
                n76 n76Var = new n76(true);
                this.h = n76Var;
                n76Var.n = false;
                n76Var.d(this.d, sxVar.a, 0.0f);
                this.h.o = 0;
                StaticLayout staticLayout = this.d;
                int i = sxVar.a;
                staticLayout.getSelectionPath(i, ik5Var.J.length() + i, this.h);
                this.h.n = true;
            }
        }
        n76 n76Var2 = this.h;
        if (n76Var2 != null) {
            canvas.drawPath(n76Var2, l.D1);
        }
        n76 n76Var3 = this.e;
        if (n76Var3 != null) {
            canvas.drawPath(n76Var3, l.C1);
        }
        n76 n76Var4 = this.f;
        if (n76Var4 != null) {
            canvas.drawPath(n76Var4, l.E1);
        }
        if (ik5Var.c.i(canvas, this)) {
            view.invalidate();
        }
        if (ik5Var.d == this && ik5Var.b == null && ik5Var.h) {
            int lineCount = this.d.getLineCount();
            StaticLayout staticLayout2 = this.d;
            if (lineCount == 1) {
                width = staticLayout2.getLineWidth(0);
                f = this.d.getLineLeft(0);
            } else {
                width = staticLayout2.getWidth();
            }
            canvas.drawRect((-pm.M(2.0f)) + f, 0.0f, f + width + pm.M(2.0f), this.d.getHeight(), l.B1);
        }
        ArrayList arrayList = this.M;
        if (arrayList == null || arrayList.isEmpty()) {
            this.d.draw(canvas);
        } else {
            wna.g(view, false, this.d.getPaint().getColor(), 0, this.O, 0, this.d, this.M, canvas, false);
        }
        this.c = false;
    }

    @Override // pj7
    public final boolean e() {
        return false;
    }

    @Override // dqe
    public final void f(View view) {
        if (view == null) {
            view = this.P;
        }
        pn.release(view, this.L);
        this.P = null;
    }

    @Override // pj7
    public final View g() {
        View view = this.P;
        return view != null ? view : this.b;
    }

    @Override // ote
    public final CharSequence getPrefix() {
        return this.y;
    }

    @Override // ote
    public final int getRow() {
        return this.x;
    }

    @Override // ote
    public final CharSequence getText() {
        return this.d.getText();
    }

    @Override // ote
    public final int getX() {
        return this.s;
    }

    @Override // ote
    public final int getY() {
        return this.w;
    }

    @Override // pj7
    public final String h() {
        return null;
    }

    @Override // dqe
    public final void i(int i) {
        this.x = i;
    }

    @Override // dqe
    public final void j(int i) {
        this.w = i;
    }

    @Override // dqe
    public final void k(View view) {
        this.P = view;
        StaticLayout staticLayout = this.d;
        if (staticLayout != null) {
            this.L = pn.update(0, view, false, this.L, staticLayout);
        }
    }

    @Override // dqe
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
