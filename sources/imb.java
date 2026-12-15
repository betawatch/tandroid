// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class imb extends hmb {
    public final ujb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final oc9 c;
    public final /* synthetic */ lmb d;

    public imb(lmb lmbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = lmbVar;
        ujb ujbVar = new ujb(null);
        this.a = ujbVar;
        oc9 oc9Var = new oc9(null);
        this.c = oc9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            ujbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            ujbVar.a();
        }
        oc9Var.i = true;
        oc9Var.e(ud9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override // hmb
    public final void a(Canvas canvas, float f) {
        oc9 oc9Var = this.c;
        qm qmVar = oc9Var.b;
        ImageReceiver imageReceiver = qmVar != null ? qmVar.k : oc9Var.a;
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            ab9 y = imageReceiver.y();
            if (y == null || !y.u()) {
                lmb lmbVar = this.d;
                double d = lmbVar.b;
                double d2 = lmbVar.d;
                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
                TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
                float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
                double d3 = lmbVar.c;
                double d4 = lmbVar.e;
                float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
                float f4 = ((float) ((d2 * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
                float f5 = ((float) ((d4 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
                ujb ujbVar = this.a;
                ujbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
                ujbVar.e = (int) (255.0f * f);
                canvas.save();
                double d5 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
                if (d5 != 0.0d) {
                    canvas.rotate((float) d5, f2, f3);
                }
                Rect rect = bm.Q;
                float height = (ujbVar.getBounds().height() * 0.61f) / 2.0f;
                rect.set((int) (ujbVar.getBounds().centerX() - height), (int) (ujbVar.getBounds().centerY() - height), (int) (ujbVar.getBounds().centerX() + height), (int) (ujbVar.getBounds().centerY() + height));
                ujbVar.c(1.0f);
                ujbVar.draw(canvas);
                oc9Var.c(rect);
                oc9Var.h = f;
                oc9Var.d(ujbVar.a == 1 ? -1 : -16777216);
                oc9Var.a(canvas);
                canvas.restore();
            }
        }
    }

    @Override // hmb
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override // hmb
    public final void c(View view) {
        oc9 oc9Var = this.c;
        if (oc9Var.f == view) {
            return;
        }
        if (!oc9Var.g) {
            oc9Var.f = view;
            return;
        }
        oc9Var.b(false);
        oc9Var.f = view;
        oc9Var.b(true);
    }
}
