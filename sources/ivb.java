// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ivb extends hvb {
    public final tsb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final fk9 c;
    public final /* synthetic */ lvb d;

    public ivb(lvb lvbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = lvbVar;
        tsb tsbVar = new tsb(null);
        this.a = tsbVar;
        fk9 fk9Var = new fk9(null);
        this.c = fk9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            tsbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            tsbVar.a();
        }
        fk9Var.i = true;
        fk9Var.e(kl9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override // hvb
    public final void a(Canvas canvas, float f) {
        fk9 fk9Var = this.c;
        pn pnVar = fk9Var.b;
        ImageReceiver imageReceiver = pnVar != null ? pnVar.k : fk9Var.a;
        if (imageReceiver != null && imageReceiver.C() && imageReceiver.B()) {
            qi9 x = imageReceiver.x();
            if (x == null || !x.u()) {
                lvb lvbVar = this.d;
                double d = lvbVar.b;
                double d2 = lvbVar.d;
                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
                TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
                float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
                double d3 = lvbVar.c;
                double d4 = lvbVar.e;
                float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
                float f4 = ((float) ((d2 * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
                float f5 = ((float) ((d4 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
                tsb tsbVar = this.a;
                tsbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
                tsbVar.e = (int) (255.0f * f);
                canvas.save();
                double d5 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
                if (d5 != 0.0d) {
                    canvas.rotate((float) d5, f2, f3);
                }
                Rect rect = an.Q;
                float height = (tsbVar.getBounds().height() * 0.61f) / 2.0f;
                rect.set((int) (tsbVar.getBounds().centerX() - height), (int) (tsbVar.getBounds().centerY() - height), (int) (tsbVar.getBounds().centerX() + height), (int) (tsbVar.getBounds().centerY() + height));
                tsbVar.c(1.0f);
                tsbVar.draw(canvas);
                fk9Var.c(rect);
                fk9Var.h = f;
                fk9Var.d(tsbVar.a == 1 ? -1 : -16777216);
                fk9Var.a(canvas);
                canvas.restore();
            }
        }
    }

    @Override // hvb
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override // hvb
    public final void c(View view) {
        fk9 fk9Var = this.c;
        if (fk9Var.f == view) {
            return;
        }
        if (!fk9Var.g) {
            fk9Var.f = view;
            return;
        }
        fk9Var.b(false);
        fk9Var.f = view;
        fk9Var.b(true);
    }
}
