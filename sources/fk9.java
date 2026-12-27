// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.View;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class fk9 {
    public final ImageReceiver a;
    public pn b;
    public kl9 e;
    public View f;
    public boolean g;
    public boolean i;
    public int j;
    public PorterDuffColorFilter k;
    public final Rect c = new Rect();
    public final int d = aee.w0;
    public float h = 1.0f;

    public fk9(View view) {
        this.f = view;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.C1 = true;
    }

    public final void a(Canvas canvas) {
        pn pnVar = this.b;
        Rect rect = this.c;
        if (pnVar != null) {
            gn gnVar = pnVar.k;
            if (gnVar != null) {
                gnVar.p0((int) (rect.width() * 0.1f));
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
        imageReceiver.h0(f, f2, width, height);
        imageReceiver.setAlpha(this.h);
        imageReceiver.g(canvas);
    }

    public final void b(boolean z) {
        this.g = z;
        ImageReceiver imageReceiver = this.a;
        if (z) {
            imageReceiver.H();
            pn pnVar = this.b;
            if (pnVar != null) {
                pnVar.b(this.f);
                return;
            }
            return;
        }
        imageReceiver.J();
        pn pnVar2 = this.b;
        if (pnVar2 != null) {
            pnVar2.o(this.f);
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

    public final void e(kl9 kl9Var) {
        if (Objects.equals(this.e, kl9Var)) {
            return;
        }
        ImageReceiver imageReceiver = this.a;
        imageReceiver.f();
        pn pnVar = this.b;
        if (pnVar != null) {
            pnVar.o(this.f);
            this.b = null;
        }
        this.e = kl9Var;
        boolean z = this.i;
        String str = z ? "60_60_firstframe" : "60_60";
        if (kl9Var.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) c57.e0(this.d).r.get(kl9Var.f);
            if (tL_availableReaction != null) {
                imageReceiver.Y(mz5.b(tL_availableReaction.select_animation), str, null, null, aw3.f(tL_availableReaction.select_animation, fqd.g6, 0.2f, null), 0L, "tgs", kl9Var, 0);
                return;
            }
            return;
        }
        pn pnVar2 = new pn(z ? 13 : 1, aee.w0, kl9Var.g);
        this.b = pnVar2;
        if (this.g) {
            pnVar2.b(this.f);
        }
        pn pnVar3 = this.b;
        this.j = -16777216;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
        this.k = porterDuffColorFilter;
        pnVar3.setColorFilter(porterDuffColorFilter);
    }
}
