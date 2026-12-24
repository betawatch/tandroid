// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class sob extends rob {
    public final emb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final qe9 c;
    public final /* synthetic */ vob d;

    public sob(vob vobVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = vobVar;
        emb embVar = new emb(null);
        this.a = embVar;
        qe9 qe9Var = new qe9(null);
        this.c = qe9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            embVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            embVar.a();
        }
        qe9Var.i = true;
        qe9Var.e(vf9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override // rob
    public final void a(Canvas canvas, float f) {
        qe9 qe9Var = this.c;
        qm qmVar = qe9Var.b;
        ImageReceiver imageReceiver = qmVar != null ? qmVar.k : qe9Var.a;
        if (imageReceiver != null && imageReceiver.C() && imageReceiver.B()) {
            cd9 x = imageReceiver.x();
            if (x == null || !x.u()) {
                vob vobVar = this.d;
                double d = vobVar.b;
                double d2 = vobVar.d;
                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
                TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
                float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
                double d3 = vobVar.c;
                double d4 = vobVar.e;
                float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
                float f4 = ((float) ((d2 * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
                float f5 = ((float) ((d4 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
                emb embVar = this.a;
                embVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
                embVar.e = (int) (255.0f * f);
                canvas.save();
                double d5 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
                if (d5 != 0.0d) {
                    canvas.rotate((float) d5, f2, f3);
                }
                Rect rect = bm.Q;
                float height = (embVar.getBounds().height() * 0.61f) / 2.0f;
                rect.set((int) (embVar.getBounds().centerX() - height), (int) (embVar.getBounds().centerY() - height), (int) (embVar.getBounds().centerX() + height), (int) (embVar.getBounds().centerY() + height));
                embVar.c(1.0f);
                embVar.draw(canvas);
                qe9Var.c(rect);
                qe9Var.h = f;
                qe9Var.d(embVar.a == 1 ? -1 : -16777216);
                qe9Var.a(canvas);
                canvas.restore();
            }
        }
    }

    @Override // rob
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override // rob
    public final void c(View view) {
        qe9 qe9Var = this.c;
        if (qe9Var.f == view) {
            return;
        }
        if (!qe9Var.g) {
            qe9Var.f = view;
            return;
        }
        qe9Var.b(false);
        qe9Var.f = view;
        qe9Var.b(true);
    }
}
