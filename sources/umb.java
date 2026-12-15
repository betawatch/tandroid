// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class umb extends tmb {
    public final gkb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final uc9 c;
    public final /* synthetic */ xmb d;

    public umb(xmb xmbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = xmbVar;
        gkb gkbVar = new gkb(null);
        this.a = gkbVar;
        uc9 uc9Var = new uc9(null);
        this.c = uc9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            gkbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            gkbVar.a();
        }
        uc9Var.i = true;
        uc9Var.e(ae9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override // tmb
    public final void a(Canvas canvas, float f) {
        uc9 uc9Var = this.c;
        qm qmVar = uc9Var.b;
        ImageReceiver imageReceiver = qmVar != null ? qmVar.k : uc9Var.a;
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            gb9 y = imageReceiver.y();
            if (y == null || !y.u()) {
                xmb xmbVar = this.d;
                double d = xmbVar.b;
                double d2 = xmbVar.d;
                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
                TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
                float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
                double d3 = xmbVar.c;
                double d4 = xmbVar.e;
                float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
                float f4 = ((float) ((d2 * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
                float f5 = ((float) ((d4 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
                gkb gkbVar = this.a;
                gkbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
                gkbVar.e = (int) (255.0f * f);
                canvas.save();
                double d5 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
                if (d5 != 0.0d) {
                    canvas.rotate((float) d5, f2, f3);
                }
                Rect rect = bm.Q;
                float height = (gkbVar.getBounds().height() * 0.61f) / 2.0f;
                rect.set((int) (gkbVar.getBounds().centerX() - height), (int) (gkbVar.getBounds().centerY() - height), (int) (gkbVar.getBounds().centerX() + height), (int) (gkbVar.getBounds().centerY() + height));
                gkbVar.c(1.0f);
                gkbVar.draw(canvas);
                uc9Var.c(rect);
                uc9Var.h = f;
                uc9Var.d(gkbVar.a == 1 ? -1 : -16777216);
                uc9Var.a(canvas);
                canvas.restore();
            }
        }
    }

    @Override // tmb
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override // tmb
    public final void c(View view) {
        uc9 uc9Var = this.c;
        if (uc9Var.f == view) {
            return;
        }
        if (!uc9Var.g) {
            uc9Var.f = view;
            return;
        }
        uc9Var.b(false);
        uc9Var.f = view;
        uc9Var.b(true);
    }
}
