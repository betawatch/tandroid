// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.View;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class qe9 {
    public final ImageReceiver a;
    public qm b;
    public vf9 e;
    public View f;
    public boolean g;
    public boolean i;
    public int j;
    public PorterDuffColorFilter k;
    public final Rect c = new Rect();
    public final int d = znc.t0;
    public float h = 1.0f;

    public qe9(View view) {
        this.f = view;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.z1 = true;
    }

    public final void a(Canvas canvas) {
        qm qmVar = this.b;
        Rect rect = this.c;
        if (qmVar != null) {
            hm hmVar = qmVar.k;
            if (hmVar != null) {
                hmVar.o0((int) (rect.width() * 0.1f));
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
            qm qmVar = this.b;
            if (qmVar != null) {
                qmVar.b(this.f);
                return;
            }
            return;
        }
        imageReceiver.J();
        qm qmVar2 = this.b;
        if (qmVar2 != null) {
            qmVar2.o(this.f);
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

    public final void e(vf9 vf9Var) {
        if (Objects.equals(this.e, vf9Var)) {
            return;
        }
        ImageReceiver imageReceiver = this.a;
        imageReceiver.f();
        qm qmVar = this.b;
        if (qmVar != null) {
            qmVar.o(this.f);
            this.b = null;
        }
        this.e = vf9Var;
        boolean z = this.i;
        String str = z ? "60_60_firstframe" : "60_60";
        if (vf9Var.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(this.d).r.get(vf9Var.f);
            if (tL_availableReaction != null) {
                imageReceiver.X(gu5.b(tL_availableReaction.select_animation), str, null, null, os3.f(tL_availableReaction.select_animation, p0c.g6, 0.2f, null), 0L, "tgs", vf9Var, 0);
                return;
            }
            return;
        }
        qm qmVar2 = new qm(z ? 13 : 1, znc.t0, vf9Var.g);
        this.b = qmVar2;
        if (this.g) {
            qmVar2.b(this.f);
        }
        qm qmVar3 = this.b;
        this.j = -16777216;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
        this.k = porterDuffColorFilter;
        qmVar3.setColorFilter(porterDuffColorFilter);
    }
}
