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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bw implements apb, ck7, glb {
    public SpannableStringBuilder E;
    public int F = -1;
    public int G = -1;
    public int H = -1;
    public cm I;
    public ArrayList J;
    public Stack K;
    public AtomicReference L;
    public View M;
    public final wj5 a;
    public View b;
    public boolean c;
    public StaticLayout d;
    public i76 e;
    public i76 f;
    public i76 h;
    public TL_iv.PageBlock n;
    public TL_iv.RichText r;
    public int s;
    public int w;
    public int x;
    public CharSequence y;

    public bw(wj5 wj5Var) {
        this.a = wj5Var;
    }

    @Override // apb
    public final Layout a() {
        return this.d;
    }

    @Override // glb
    public final int b() {
        return 0;
    }

    @Override // apb
    public final Rect c() {
        return null;
    }

    @Override // glb
    public final void d(Canvas canvas, View view) {
        float width;
        Object obj;
        TL_iv.RichText richText;
        this.c = true;
        this.b = view;
        wj5 wj5Var = this.a;
        float f = 0.0f;
        if (wj5Var.F.isEmpty()) {
            this.h = null;
        } else {
            ow owVar = (ow) wj5Var.F.get(wj5Var.H);
            if (owVar.c != this.n || ((obj = owVar.b) != (richText = this.r) && (!(obj instanceof String) || richText != null))) {
                this.h = null;
            } else if (-1 != owVar.a) {
                i76 i76Var = new i76(true);
                this.h = i76Var;
                i76Var.n = false;
                i76Var.d(this.d, owVar.a, 0.0f);
                this.h.o = 0;
                StaticLayout staticLayout = this.d;
                int i = owVar.a;
                staticLayout.getSelectionPath(i, wj5Var.G.length() + i, this.h);
                this.h.n = true;
            }
        }
        i76 i76Var2 = this.h;
        if (i76Var2 != null) {
            canvas.drawPath(i76Var2, o.A1);
        }
        i76 i76Var3 = this.e;
        if (i76Var3 != null) {
            canvas.drawPath(i76Var3, o.z1);
        }
        i76 i76Var4 = this.f;
        if (i76Var4 != null) {
            canvas.drawPath(i76Var4, o.B1);
        }
        if (wj5Var.c.h(canvas, this)) {
            view.invalidate();
        }
        if (wj5Var.d == this && wj5Var.b == null && wj5Var.h) {
            int lineCount = this.d.getLineCount();
            StaticLayout staticLayout2 = this.d;
            if (lineCount == 1) {
                width = staticLayout2.getLineWidth(0);
                f = this.d.getLineLeft(0);
            } else {
                width = staticLayout2.getWidth();
            }
            canvas.drawRect((-gl.M(2.0f)) + f, 0.0f, f + width + gl.M(2.0f), this.d.getHeight(), o.y1);
        }
        ArrayList arrayList = this.J;
        if (arrayList == null || arrayList.isEmpty()) {
            this.d.draw(canvas);
        } else {
            zra.h(view, false, this.d.getPaint().getColor(), 0, this.L, 0, this.d, this.J, canvas, false);
        }
        this.c = false;
    }

    @Override // ck7
    public final View e() {
        View view = this.M;
        return view != null ? view : this.b;
    }

    @Override // glb
    public final void f(View view) {
        if (view == null) {
            view = this.M;
        }
        gm.release(view, this.I);
        this.M = null;
    }

    @Override // glb
    public final void g(int i) {
        this.x = i;
    }

    @Override // apb
    public final CharSequence getPrefix() {
        return this.y;
    }

    @Override // apb
    public final int getRow() {
        return this.x;
    }

    @Override // apb
    public final CharSequence getText() {
        return this.d.getText();
    }

    @Override // apb
    public final int getX() {
        return this.s;
    }

    @Override // apb
    public final int getY() {
        return this.w;
    }

    @Override // glb
    public final void h(int i) {
        this.w = i;
    }

    @Override // glb
    public final void i(View view) {
        this.M = view;
        StaticLayout staticLayout = this.d;
        if (staticLayout != null) {
            this.I = gm.update(0, view, false, this.I, staticLayout);
        }
    }

    @Override // glb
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
