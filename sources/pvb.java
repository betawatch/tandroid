// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class pvb extends ovb {
    public final btb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final kk9 c;
    public final /* synthetic */ svb d;

    public pvb(svb svbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = svbVar;
        btb btbVar = new btb(null);
        this.a = btbVar;
        kk9 kk9Var = new kk9(null);
        this.c = kk9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            btbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            btbVar.a();
        }
        kk9Var.i = true;
        kk9Var.e(pl9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override // ovb
    public final void a(Canvas canvas, float f) {
        kk9 kk9Var = this.c;
        rn rnVar = kk9Var.b;
        ImageReceiver imageReceiver = rnVar != null ? rnVar.k : kk9Var.a;
        if (imageReceiver != null && imageReceiver.C() && imageReceiver.B()) {
            vi9 x = imageReceiver.x();
            if (x == null || !x.u()) {
                svb svbVar = this.d;
                double d = svbVar.b;
                double d2 = svbVar.d;
                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
                TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
                float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
                double d3 = svbVar.c;
                double d4 = svbVar.e;
                float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
                float f4 = ((float) ((d2 * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
                float f5 = ((float) ((d4 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
                btb btbVar = this.a;
                btbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
                btbVar.e = (int) (255.0f * f);
                canvas.save();
                double d5 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
                if (d5 != 0.0d) {
                    canvas.rotate((float) d5, f2, f3);
                }
                Rect rect = cn.Q;
                float height = (btbVar.getBounds().height() * 0.61f) / 2.0f;
                rect.set((int) (btbVar.getBounds().centerX() - height), (int) (btbVar.getBounds().centerY() - height), (int) (btbVar.getBounds().centerX() + height), (int) (btbVar.getBounds().centerY() + height));
                btbVar.c(1.0f);
                btbVar.draw(canvas);
                kk9Var.c(rect);
                kk9Var.h = f;
                kk9Var.d(btbVar.a == 1 ? -1 : -16777216);
                kk9Var.a(canvas);
                canvas.restore();
            }
        }
    }

    @Override // ovb
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override // ovb
    public final void c(View view) {
        kk9 kk9Var = this.c;
        if (kk9Var.f == view) {
            return;
        }
        if (!kk9Var.g) {
            kk9Var.f = view;
            return;
        }
        kk9Var.b(false);
        kk9Var.f = view;
        kk9Var.b(true);
    }
}
