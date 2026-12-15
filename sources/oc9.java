// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.View;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class oc9 {
    public final ImageReceiver a;
    public qm b;
    public ud9 e;
    public View f;
    public boolean g;
    public boolean i;
    public int j;
    public PorterDuffColorFilter k;
    public final Rect c = new Rect();
    public final int d = wkc.t0;
    public float h = 1.0f;

    public oc9(View view) {
        this.f = view;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.A1 = true;
    }

    public final void a(Canvas canvas) {
        qm qmVar = this.b;
        Rect rect = this.c;
        if (qmVar != null) {
            hm hmVar = qmVar.k;
            if (hmVar != null) {
                hmVar.q0((int) (rect.width() * 0.1f));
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
            qm qmVar = this.b;
            if (qmVar != null) {
                qmVar.b(this.f);
                return;
            }
            return;
        }
        imageReceiver.K();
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

    public final void e(ud9 ud9Var) {
        if (Objects.equals(this.e, ud9Var)) {
            return;
        }
        ImageReceiver imageReceiver = this.a;
        imageReceiver.f();
        qm qmVar = this.b;
        if (qmVar != null) {
            qmVar.o(this.f);
            this.b = null;
        }
        this.e = ud9Var;
        boolean z = this.i;
        String str = z ? "60_60_firstframe" : "60_60";
        if (ud9Var.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) my6.d0(this.d).r.get(ud9Var.f);
            if (tL_availableReaction != null) {
                imageReceiver.Z(qt5.b(tL_availableReaction.select_animation), str, null, null, is3.f(tL_availableReaction.select_animation, vxb.g6, 0.2f, null), 0L, "tgs", ud9Var, 0);
                return;
            }
            return;
        }
        qm qmVar2 = new qm(z ? 13 : 1, wkc.t0, ud9Var.g);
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
