// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.View;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ha9 {
    public final ImageReceiver a;
    public em b;
    public nb9 e;
    public View f;
    public boolean g;
    public boolean i;
    public int j;
    public PorterDuffColorFilter k;
    public final Rect c = new Rect();
    public final int d = nic.t0;
    public float h = 1.0f;

    public ha9(View view) {
        this.f = view;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.A1 = true;
    }

    public final void a(Canvas canvas) {
        em emVar = this.b;
        Rect rect = this.c;
        if (emVar != null) {
            vl vlVar = emVar.k;
            if (vlVar != null) {
                vlVar.q0((int) (rect.width() * 0.1f));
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
            em emVar = this.b;
            if (emVar != null) {
                emVar.b(this.f);
                return;
            }
            return;
        }
        imageReceiver.K();
        em emVar2 = this.b;
        if (emVar2 != null) {
            emVar2.o(this.f);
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

    public final void e(nb9 nb9Var) {
        if (Objects.equals(this.e, nb9Var)) {
            return;
        }
        ImageReceiver imageReceiver = this.a;
        imageReceiver.f();
        em emVar = this.b;
        if (emVar != null) {
            emVar.o(this.f);
            this.b = null;
        }
        this.e = nb9Var;
        boolean z = this.i;
        String str = z ? "60_60_firstframe" : "60_60";
        if (nb9Var.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sw6.d0(this.d).r.get(nb9Var.f);
            if (tL_availableReaction != null) {
                imageReceiver.Z(lr5.b(tL_availableReaction.select_animation), str, null, null, nr3.f(tL_availableReaction.select_animation, lvb.m6, 0.2f, null), 0L, "tgs", nb9Var, 0);
                return;
            }
            return;
        }
        em emVar2 = new em(z ? 13 : 1, nic.t0, nb9Var.g);
        this.b = emVar2;
        if (this.g) {
            emVar2.b(this.f);
        }
        em emVar3 = this.b;
        this.j = -16777216;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
        this.k = porterDuffColorFilter;
        emVar3.setColorFilter(porterDuffColorFilter);
    }
}
