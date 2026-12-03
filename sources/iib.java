// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class iib extends hib {
    public final ufb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final y89 c;
    public final /* synthetic */ lib d;

    public iib(lib libVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = libVar;
        ufb ufbVar = new ufb(null);
        this.a = ufbVar;
        y89 y89Var = new y89(null);
        this.c = y89Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            ufbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            ufbVar.a();
        }
        y89Var.i = true;
        y89Var.e(ea9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override // hib
    public final void a(Canvas canvas, float f) {
        y89 y89Var = this.c;
        dm dmVar = y89Var.b;
        ImageReceiver imageReceiver = dmVar != null ? dmVar.k : y89Var.a;
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            k79 y = imageReceiver.y();
            if (y == null || !y.u()) {
                lib libVar = this.d;
                double d = libVar.b;
                double d2 = libVar.d;
                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
                TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
                float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
                double d3 = libVar.c;
                double d4 = libVar.e;
                float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
                float f4 = ((float) ((d2 * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
                float f5 = ((float) ((d4 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
                ufb ufbVar = this.a;
                ufbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
                ufbVar.e = (int) (255.0f * f);
                canvas.save();
                double d5 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
                if (d5 != 0.0d) {
                    canvas.rotate((float) d5, f2, f3);
                }
                Rect rect = ol.Q;
                float height = (ufbVar.getBounds().height() * 0.61f) / 2.0f;
                rect.set((int) (ufbVar.getBounds().centerX() - height), (int) (ufbVar.getBounds().centerY() - height), (int) (ufbVar.getBounds().centerX() + height), (int) (ufbVar.getBounds().centerY() + height));
                ufbVar.c(1.0f);
                ufbVar.draw(canvas);
                y89Var.c(rect);
                y89Var.h = f;
                y89Var.d(ufbVar.a == 1 ? -1 : -16777216);
                y89Var.a(canvas);
                canvas.restore();
            }
        }
    }

    @Override // hib
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override // hib
    public final void c(View view) {
        y89 y89Var = this.c;
        if (y89Var.f == view) {
            return;
        }
        if (!y89Var.g) {
            y89Var.f = view;
            return;
        }
        y89Var.b(false);
        y89Var.f = view;
        y89Var.b(true);
    }
}
