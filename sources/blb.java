// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class blb extends alb {
    public final nib a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final wb9 c;
    public final /* synthetic */ elb d;

    public blb(elb elbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = elbVar;
        nib nibVar = new nib(null);
        this.a = nibVar;
        wb9 wb9Var = new wb9(null);
        this.c = wb9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            nibVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            nibVar.a();
        }
        wb9Var.i = true;
        wb9Var.e(bd9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override // alb
    public final void a(Canvas canvas, float f) {
        wb9 wb9Var = this.c;
        qm qmVar = wb9Var.b;
        ImageReceiver imageReceiver = qmVar != null ? qmVar.k : wb9Var.a;
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            ia9 y = imageReceiver.y();
            if (y == null || !y.u()) {
                elb elbVar = this.d;
                double d = elbVar.b;
                double d2 = elbVar.d;
                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
                TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
                float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
                double d3 = elbVar.c;
                double d4 = elbVar.e;
                float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
                float f4 = ((float) ((d2 * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
                float f5 = ((float) ((d4 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
                nib nibVar = this.a;
                nibVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
                nibVar.e = (int) (255.0f * f);
                canvas.save();
                double d5 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
                if (d5 != 0.0d) {
                    canvas.rotate((float) d5, f2, f3);
                }
                Rect rect = bm.Q;
                float height = (nibVar.getBounds().height() * 0.61f) / 2.0f;
                rect.set((int) (nibVar.getBounds().centerX() - height), (int) (nibVar.getBounds().centerY() - height), (int) (nibVar.getBounds().centerX() + height), (int) (nibVar.getBounds().centerY() + height));
                nibVar.c(1.0f);
                nibVar.draw(canvas);
                wb9Var.c(rect);
                wb9Var.h = f;
                wb9Var.d(nibVar.a == 1 ? -1 : -16777216);
                wb9Var.a(canvas);
                canvas.restore();
            }
        }
    }

    @Override // alb
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override // alb
    public final void c(View view) {
        wb9 wb9Var = this.c;
        if (wb9Var.f == view) {
            return;
        }
        if (!wb9Var.g) {
            wb9Var.f = view;
            return;
        }
        wb9Var.b(false);
        wb9Var.f = view;
        wb9Var.b(true);
    }
}
