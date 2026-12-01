// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class phb extends ohb {
    public final bfb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final g89 c;
    public final /* synthetic */ shb d;

    public phb(shb shbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = shbVar;
        bfb bfbVar = new bfb(null);
        this.a = bfbVar;
        g89 g89Var = new g89(null);
        this.c = g89Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            bfbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            bfbVar.a();
        }
        g89Var.i = true;
        g89Var.e(m99.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override // ohb
    public final void a(Canvas canvas, float f) {
        g89 g89Var = this.c;
        vl vlVar = g89Var.b;
        ImageReceiver imageReceiver = vlVar != null ? vlVar.k : g89Var.a;
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            r69 y = imageReceiver.y();
            if (y == null || !y.t()) {
                shb shbVar = this.d;
                double d = shbVar.b;
                double d2 = shbVar.d;
                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
                TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
                float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
                double d3 = shbVar.c;
                double d4 = shbVar.e;
                float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
                float f4 = ((float) ((d2 * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
                float f5 = ((float) ((d4 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
                bfb bfbVar = this.a;
                bfbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
                bfbVar.e = (int) (255.0f * f);
                canvas.save();
                double d5 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
                if (d5 != 0.0d) {
                    canvas.rotate((float) d5, f2, f3);
                }
                Rect rect = gl.Q;
                float height = (bfbVar.getBounds().height() * 0.61f) / 2.0f;
                rect.set((int) (bfbVar.getBounds().centerX() - height), (int) (bfbVar.getBounds().centerY() - height), (int) (bfbVar.getBounds().centerX() + height), (int) (bfbVar.getBounds().centerY() + height));
                bfbVar.c(1.0f);
                bfbVar.draw(canvas);
                g89Var.c(rect);
                g89Var.h = f;
                g89Var.d(bfbVar.a == 1 ? -1 : -16777216);
                g89Var.a(canvas);
                canvas.restore();
            }
        }
    }

    @Override // ohb
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override // ohb
    public final void c(View view) {
        g89 g89Var = this.c;
        if (g89Var.f == view) {
            return;
        }
        if (!g89Var.g) {
            g89Var.f = view;
            return;
        }
        g89Var.b(false);
        g89Var.f = view;
        g89Var.b(true);
    }
}
