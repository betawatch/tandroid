// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class efb extends dfb {
    public final rcb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final x59 c;
    public final /* synthetic */ hfb d;

    public efb(hfb hfbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = hfbVar;
        rcb rcbVar = new rcb(null);
        this.a = rcbVar;
        x59 x59Var = new x59(null);
        this.c = x59Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            rcbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            rcbVar.a();
        }
        x59Var.i = true;
        x59Var.e(e79.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override // dfb
    public final void a(Canvas canvas, float f) {
        x59 x59Var = this.c;
        vl vlVar = x59Var.b;
        ImageReceiver imageReceiver = vlVar != null ? vlVar.k : x59Var.a;
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            j49 y = imageReceiver.y();
            if (y == null || !y.t()) {
                hfb hfbVar = this.d;
                double d = hfbVar.b;
                double d2 = hfbVar.d;
                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
                TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
                float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
                double d3 = hfbVar.c;
                double d4 = hfbVar.e;
                float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
                float f4 = ((float) ((d2 * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
                float f5 = ((float) ((d4 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
                rcb rcbVar = this.a;
                rcbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
                rcbVar.e = (int) (255.0f * f);
                canvas.save();
                double d5 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
                if (d5 != 0.0d) {
                    canvas.rotate((float) d5, f2, f3);
                }
                Rect rect = gl.Q;
                float height = (rcbVar.getBounds().height() * 0.61f) / 2.0f;
                rect.set((int) (rcbVar.getBounds().centerX() - height), (int) (rcbVar.getBounds().centerY() - height), (int) (rcbVar.getBounds().centerX() + height), (int) (rcbVar.getBounds().centerY() + height));
                rcbVar.c(1.0f);
                rcbVar.draw(canvas);
                x59Var.c(rect);
                x59Var.h = f;
                x59Var.d(rcbVar.a == 1 ? -1 : -16777216);
                x59Var.a(canvas);
                canvas.restore();
            }
        }
    }

    @Override // dfb
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override // dfb
    public final void c(View view) {
        x59 x59Var = this.c;
        if (x59Var.f == view) {
            return;
        }
        if (!x59Var.g) {
            x59Var.f = view;
            return;
        }
        x59Var.b(false);
        x59Var.f = view;
        x59Var.b(true);
    }
}
