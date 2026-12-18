// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class mub extends lub {
    public final xrb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final qj9 c;
    public final /* synthetic */ pub d;

    public mub(pub pubVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = pubVar;
        xrb xrbVar = new xrb(null);
        this.a = xrbVar;
        qj9 qj9Var = new qj9(null);
        this.c = qj9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            xrbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            xrbVar.a();
        }
        qj9Var.i = true;
        qj9Var.e(vk9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override // lub
    public final void a(Canvas canvas, float f) {
        qj9 qj9Var = this.c;
        rm rmVar = qj9Var.b;
        ImageReceiver imageReceiver = rmVar != null ? rmVar.k : qj9Var.a;
        if (imageReceiver != null && imageReceiver.C() && imageReceiver.B()) {
            bi9 x = imageReceiver.x();
            if (x == null || !x.u()) {
                pub pubVar = this.d;
                double d = pubVar.b;
                double d2 = pubVar.d;
                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
                TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
                float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
                double d3 = pubVar.c;
                double d4 = pubVar.e;
                float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
                float f4 = ((float) ((d2 * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
                float f5 = ((float) ((d4 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
                xrb xrbVar = this.a;
                xrbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
                xrbVar.e = (int) (255.0f * f);
                canvas.save();
                double d5 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
                if (d5 != 0.0d) {
                    canvas.rotate((float) d5, f2, f3);
                }
                Rect rect = cm.Q;
                float height = (xrbVar.getBounds().height() * 0.61f) / 2.0f;
                rect.set((int) (xrbVar.getBounds().centerX() - height), (int) (xrbVar.getBounds().centerY() - height), (int) (xrbVar.getBounds().centerX() + height), (int) (xrbVar.getBounds().centerY() + height));
                xrbVar.c(1.0f);
                xrbVar.draw(canvas);
                qj9Var.c(rect);
                qj9Var.h = f;
                qj9Var.d(xrbVar.a == 1 ? -1 : -16777216);
                qj9Var.a(canvas);
                canvas.restore();
            }
        }
    }

    @Override // lub
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override // lub
    public final void c(View view) {
        qj9 qj9Var = this.c;
        if (qj9Var.f == view) {
            return;
        }
        if (!qj9Var.g) {
            qj9Var.f = view;
            return;
        }
        qj9Var.b(false);
        qj9Var.f = view;
        qj9Var.b(true);
    }
}
