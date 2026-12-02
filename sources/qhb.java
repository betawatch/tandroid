// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class qhb extends phb {
    public final cfb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final h89 c;
    public final /* synthetic */ thb d;

    public qhb(thb thbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = thbVar;
        cfb cfbVar = new cfb(null);
        this.a = cfbVar;
        h89 h89Var = new h89(null);
        this.c = h89Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            cfbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            cfbVar.a();
        }
        h89Var.i = true;
        h89Var.e(o99.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override // phb
    public final void a(Canvas canvas, float f) {
        h89 h89Var = this.c;
        vl vlVar = h89Var.b;
        ImageReceiver imageReceiver = vlVar != null ? vlVar.k : h89Var.a;
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            t69 y = imageReceiver.y();
            if (y == null || !y.t()) {
                thb thbVar = this.d;
                double d = thbVar.b;
                double d2 = thbVar.d;
                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
                TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
                float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
                double d3 = thbVar.c;
                double d4 = thbVar.e;
                float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
                float f4 = ((float) ((d2 * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
                float f5 = ((float) ((d4 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
                cfb cfbVar = this.a;
                cfbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
                cfbVar.e = (int) (255.0f * f);
                canvas.save();
                double d5 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
                if (d5 != 0.0d) {
                    canvas.rotate((float) d5, f2, f3);
                }
                Rect rect = gl.Q;
                float height = (cfbVar.getBounds().height() * 0.61f) / 2.0f;
                rect.set((int) (cfbVar.getBounds().centerX() - height), (int) (cfbVar.getBounds().centerY() - height), (int) (cfbVar.getBounds().centerX() + height), (int) (cfbVar.getBounds().centerY() + height));
                cfbVar.c(1.0f);
                cfbVar.draw(canvas);
                h89Var.c(rect);
                h89Var.h = f;
                h89Var.d(cfbVar.a == 1 ? -1 : -16777216);
                h89Var.a(canvas);
                canvas.restore();
            }
        }
    }

    @Override // phb
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override // phb
    public final void c(View view) {
        h89 h89Var = this.c;
        if (h89Var.f == view) {
            return;
        }
        if (!h89Var.g) {
            h89Var.f = view;
            return;
        }
        h89Var.b(false);
        h89Var.f = view;
        h89Var.b(true);
    }
}
