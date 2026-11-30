// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.View;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class d79 {
    public final ImageReceiver a;
    public wl b;
    public k89 e;
    public View f;
    public boolean g;
    public boolean i;
    public int j;
    public PorterDuffColorFilter k;
    public final Rect c = new Rect();
    public final int d = wec.t0;
    public float h = 1.0f;

    public d79(View view) {
        this.f = view;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.A1 = true;
    }

    public final void a(Canvas canvas) {
        wl wlVar = this.b;
        Rect rect = this.c;
        if (wlVar != null) {
            nl nlVar = wlVar.k;
            if (nlVar != null) {
                nlVar.q0((int) (rect.width() * 0.1f));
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
            wl wlVar = this.b;
            if (wlVar != null) {
                wlVar.b(this.f);
                return;
            }
            return;
        }
        imageReceiver.K();
        wl wlVar2 = this.b;
        if (wlVar2 != null) {
            wlVar2.o(this.f);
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

    public final void e(k89 k89Var) {
        if (Objects.equals(this.e, k89Var)) {
            return;
        }
        ImageReceiver imageReceiver = this.a;
        imageReceiver.f();
        wl wlVar = this.b;
        if (wlVar != null) {
            wlVar.o(this.f);
            this.b = null;
        }
        this.e = k89Var;
        boolean z = this.i;
        String str = z ? "60_60_firstframe" : "60_60";
        if (k89Var.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qu6.d0(this.d).r.get(k89Var.f);
            if (tL_availableReaction != null) {
                imageReceiver.Z(mp5.b(tL_availableReaction.select_animation), str, null, null, yp3.f(tL_availableReaction.select_animation, xrb.m6, 0.2f, null), 0L, "tgs", k89Var, 0);
                return;
            }
            return;
        }
        wl wlVar2 = new wl(z ? 13 : 1, wec.t0, k89Var.g);
        this.b = wlVar2;
        if (this.g) {
            wlVar2.b(this.f);
        }
        wl wlVar3 = this.b;
        this.j = -16777216;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
        this.k = porterDuffColorFilter;
        wlVar3.setColorFilter(porterDuffColorFilter);
    }
}
