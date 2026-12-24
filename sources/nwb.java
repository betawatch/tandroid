// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class nwb extends mwb {
    public final ztb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final kl9 c;
    public final /* synthetic */ qwb d;

    public nwb(qwb qwbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = qwbVar;
        ztb ztbVar = new ztb(null);
        this.a = ztbVar;
        kl9 kl9Var = new kl9(null);
        this.c = kl9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            ztbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            ztbVar.a();
        }
        kl9Var.i = true;
        kl9Var.e(pm9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override // mwb
    public final void a(Canvas canvas, float f) {
        kl9 kl9Var = this.c;
        rn rnVar = kl9Var.b;
        ImageReceiver imageReceiver = rnVar != null ? rnVar.k : kl9Var.a;
        if (imageReceiver != null && imageReceiver.C() && imageReceiver.B()) {
            vj9 x = imageReceiver.x();
            if (x == null || !x.u()) {
                qwb qwbVar = this.d;
                double d = qwbVar.b;
                double d2 = qwbVar.d;
                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
                TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
                float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
                double d3 = qwbVar.c;
                double d4 = qwbVar.e;
                float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
                float f4 = ((float) ((d2 * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
                float f5 = ((float) ((d4 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
                ztb ztbVar = this.a;
                ztbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
                ztbVar.e = (int) (255.0f * f);
                canvas.save();
                double d5 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
                if (d5 != 0.0d) {
                    canvas.rotate((float) d5, f2, f3);
                }
                Rect rect = cn.Q;
                float height = (ztbVar.getBounds().height() * 0.61f) / 2.0f;
                rect.set((int) (ztbVar.getBounds().centerX() - height), (int) (ztbVar.getBounds().centerY() - height), (int) (ztbVar.getBounds().centerX() + height), (int) (ztbVar.getBounds().centerY() + height));
                ztbVar.c(1.0f);
                ztbVar.draw(canvas);
                kl9Var.c(rect);
                kl9Var.h = f;
                kl9Var.d(ztbVar.a == 1 ? -1 : -16777216);
                kl9Var.a(canvas);
                canvas.restore();
            }
        }
    }

    @Override // mwb
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override // mwb
    public final void c(View view) {
        kl9 kl9Var = this.c;
        if (kl9Var.f == view) {
            return;
        }
        if (!kl9Var.g) {
            kl9Var.f = view;
            return;
        }
        kl9Var.b(false);
        kl9Var.f = view;
        kl9Var.b(true);
    }
}
