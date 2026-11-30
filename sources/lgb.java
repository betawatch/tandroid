// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class lgb extends kgb {
    public final xdb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final d79 c;
    public final /* synthetic */ ogb d;

    public lgb(ogb ogbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = ogbVar;
        xdb xdbVar = new xdb(null);
        this.a = xdbVar;
        d79 d79Var = new d79(null);
        this.c = d79Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            xdbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            xdbVar.a();
        }
        d79Var.i = true;
        d79Var.e(k89.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override // kgb
    public final void a(Canvas canvas, float f) {
        d79 d79Var = this.c;
        wl wlVar = d79Var.b;
        ImageReceiver imageReceiver = wlVar != null ? wlVar.k : d79Var.a;
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            p59 y = imageReceiver.y();
            if (y == null || !y.t()) {
                ogb ogbVar = this.d;
                double d = ogbVar.b;
                double d2 = ogbVar.d;
                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
                TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
                float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
                double d3 = ogbVar.c;
                double d4 = ogbVar.e;
                float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
                float f4 = ((float) ((d2 * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
                float f5 = ((float) ((d4 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
                xdb xdbVar = this.a;
                xdbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
                xdbVar.e = (int) (255.0f * f);
                canvas.save();
                double d5 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
                if (d5 != 0.0d) {
                    canvas.rotate((float) d5, f2, f3);
                }
                Rect rect = hl.Q;
                float height = (xdbVar.getBounds().height() * 0.61f) / 2.0f;
                rect.set((int) (xdbVar.getBounds().centerX() - height), (int) (xdbVar.getBounds().centerY() - height), (int) (xdbVar.getBounds().centerX() + height), (int) (xdbVar.getBounds().centerY() + height));
                xdbVar.c(1.0f);
                xdbVar.draw(canvas);
                d79Var.c(rect);
                d79Var.h = f;
                d79Var.d(xdbVar.a == 1 ? -1 : -16777216);
                d79Var.a(canvas);
                canvas.restore();
            }
        }
    }

    @Override // kgb
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override // kgb
    public final void c(View view) {
        d79 d79Var = this.c;
        if (d79Var.f == view) {
            return;
        }
        if (!d79Var.g) {
            d79Var.f = view;
            return;
        }
        d79Var.b(false);
        d79Var.f = view;
        d79Var.b(true);
    }
}
