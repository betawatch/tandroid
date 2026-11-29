// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class nfb extends mfb {
    public final zcb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final f69 c;
    public final /* synthetic */ qfb d;

    public nfb(qfb qfbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = qfbVar;
        zcb zcbVar = new zcb(null);
        this.a = zcbVar;
        f69 f69Var = new f69(null);
        this.c = f69Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            zcbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            zcbVar.a();
        }
        f69Var.i = true;
        f69Var.e(l79.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override // mfb
    public final void a(Canvas canvas, float f) {
        f69 f69Var = this.c;
        wm wmVar = f69Var.b;
        ImageReceiver imageReceiver = wmVar != null ? wmVar.k : f69Var.a;
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            q49 y = imageReceiver.y();
            if (y == null || !y.t()) {
                qfb qfbVar = this.d;
                double d = qfbVar.b;
                double d2 = qfbVar.d;
                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
                TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
                float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
                double d3 = qfbVar.c;
                double d4 = qfbVar.e;
                float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
                float f4 = ((float) ((d2 * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
                float f5 = ((float) ((d4 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
                zcb zcbVar = this.a;
                zcbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
                zcbVar.e = (int) (255.0f * f);
                canvas.save();
                double d5 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
                if (d5 != 0.0d) {
                    canvas.rotate((float) d5, f2, f3);
                }
                Rect rect = hm.Q;
                float height = (zcbVar.getBounds().height() * 0.61f) / 2.0f;
                rect.set((int) (zcbVar.getBounds().centerX() - height), (int) (zcbVar.getBounds().centerY() - height), (int) (zcbVar.getBounds().centerX() + height), (int) (zcbVar.getBounds().centerY() + height));
                zcbVar.c(1.0f);
                zcbVar.draw(canvas);
                f69Var.c(rect);
                f69Var.h = f;
                f69Var.d(zcbVar.a == 1 ? -1 : -16777216);
                f69Var.a(canvas);
                canvas.restore();
            }
        }
    }

    @Override // mfb
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override // mfb
    public final void c(View view) {
        f69 f69Var = this.c;
        if (f69Var.f == view) {
            return;
        }
        if (!f69Var.g) {
            f69Var.f = view;
            return;
        }
        f69Var.b(false);
        f69Var.f = view;
        f69Var.b(true);
    }
}
