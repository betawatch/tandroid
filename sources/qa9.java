// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.View;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class qa9 {
    public final ImageReceiver a;
    public jm b;
    public wb9 e;
    public View f;
    public boolean g;
    public boolean i;
    public int j;
    public PorterDuffColorFilter k;
    public final Rect c = new Rect();
    public final int d = uic.t0;
    public float h = 1.0f;

    public qa9(View view) {
        this.f = view;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.A1 = true;
    }

    public final void a(Canvas canvas) {
        jm jmVar = this.b;
        Rect rect = this.c;
        if (jmVar != null) {
            am amVar = jmVar.k;
            if (amVar != null) {
                amVar.q0((int) (rect.width() * 0.1f));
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
        imageReceiver.i0(f, f2, width, height);
        imageReceiver.setAlpha(this.h);
        imageReceiver.h(canvas, null);
    }

    public final void b(boolean z) {
        this.g = z;
        ImageReceiver imageReceiver = this.a;
        if (z) {
            imageReceiver.I();
            jm jmVar = this.b;
            if (jmVar != null) {
                jmVar.b(this.f);
                return;
            }
            return;
        }
        imageReceiver.K();
        jm jmVar2 = this.b;
        if (jmVar2 != null) {
            jmVar2.o(this.f);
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

    public final void e(wb9 wb9Var) {
        if (Objects.equals(this.e, wb9Var)) {
            return;
        }
        ImageReceiver imageReceiver = this.a;
        imageReceiver.f();
        jm jmVar = this.b;
        if (jmVar != null) {
            jmVar.o(this.f);
            this.b = null;
        }
        this.e = wb9Var;
        boolean z = this.i;
        String str = z ? "60_60_firstframe" : "60_60";
        if (wb9Var.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(this.d).r.get(wb9Var.f);
            if (tL_availableReaction != null) {
                imageReceiver.Z(sr5.b(tL_availableReaction.select_animation), str, null, null, sr3.f(tL_availableReaction.select_animation, svb.m6, 0.2f, null), 0L, "tgs", wb9Var, 0);
                return;
            }
            return;
        }
        jm jmVar2 = new jm(z ? 13 : 1, uic.t0, wb9Var.g);
        this.b = jmVar2;
        if (this.g) {
            jmVar2.b(this.f);
        }
        jm jmVar3 = this.b;
        this.j = -16777216;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
        this.k = porterDuffColorFilter;
        jmVar3.setColorFilter(porterDuffColorFilter);
    }
}
