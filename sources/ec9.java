// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.View;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ec9 {
    public final ImageReceiver a;
    public cn b;
    public id9 e;
    public View f;
    public boolean g;
    public boolean i;
    public int j;
    public PorterDuffColorFilter k;
    public final Rect c = new Rect();
    public final int d = b6f.w0;
    public float h = 1.0f;

    public ec9(View view) {
        this.f = view;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.C1 = true;
    }

    public final void a(Canvas canvas) {
        cn cnVar = this.b;
        Rect rect = this.c;
        if (cnVar != null) {
            tm tmVar = cnVar.k;
            if (tmVar != null) {
                tmVar.o0((int) (rect.width() * 0.1f));
            }
            this.b.setColorFilter(this.k);
            this.b.setBounds(rect);
            this.b.setAlpha((int) (this.h * 255.0f));
            this.b.draw(canvas);
            return;
        }
        float f = rect.left;
        float f2 = rect.top;
        float width = rect.width();
        float height = rect.height();
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(f, f2, width, height);
        imageReceiver.setAlpha(this.h);
        imageReceiver.g(canvas);
    }

    public final void b(boolean z) {
        this.g = z;
        ImageReceiver imageReceiver = this.a;
        if (z) {
            imageReceiver.H();
            cn cnVar = this.b;
            if (cnVar != null) {
                cnVar.b(this.f);
                return;
            }
            return;
        }
        imageReceiver.J();
        cn cnVar2 = this.b;
        if (cnVar2 != null) {
            cnVar2.o(this.f);
        }
    }

    public final void c(Rect rect) {
        this.c.set(rect);
    }

    public final void d(int i) {
        if (this.j != i) {
            this.j = i;
            this.k = new PorterDuffColorFilter(this.j, PorterDuff.Mode.SRC_ATOP);
            View view = this.f;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public final void e(id9 id9Var) {
        if (Objects.equals(this.e, id9Var)) {
            return;
        }
        ImageReceiver imageReceiver = this.a;
        imageReceiver.f();
        cn cnVar = this.b;
        if (cnVar != null) {
            cnVar.o(this.f);
            this.b = null;
        }
        this.e = id9Var;
        boolean z = this.i;
        String str = z ? "60_60_firstframe" : "60_60";
        if (id9Var.f != null) {
            dqb dqbVar = (dqb) sy6.e0(this.d).r.get(id9Var.f);
            if (dqbVar != null) {
                imageReceiver.X(yt5.b(dqbVar.select_animation), str, null, null, at3.f(dqbVar.select_animation, aje.g6, 0.2f, null), 0L, "tgs", id9Var, 0);
                return;
            }
            return;
        }
        cn cnVar2 = new cn(z ? 13 : 1, b6f.w0, id9Var.g);
        this.b = cnVar2;
        if (this.g) {
            cnVar2.b(this.f);
        }
        cn cnVar3 = this.b;
        this.j = -16777216;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
        this.k = porterDuffColorFilter;
        cnVar3.setColorFilter(porterDuffColorFilter);
    }
}
