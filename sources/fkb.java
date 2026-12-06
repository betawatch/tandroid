// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class fkb extends ekb {
    public final rhb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final qa9 c;
    public final /* synthetic */ ikb d;

    public fkb(ikb ikbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = ikbVar;
        rhb rhbVar = new rhb(null);
        this.a = rhbVar;
        qa9 qa9Var = new qa9(null);
        this.c = qa9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            rhbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            rhbVar.a();
        }
        qa9Var.i = true;
        qa9Var.e(wb9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override // ekb
    public final void a(Canvas canvas, float f) {
        qa9 qa9Var = this.c;
        jm jmVar = qa9Var.b;
        ImageReceiver imageReceiver = jmVar != null ? jmVar.k : qa9Var.a;
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            d99 y = imageReceiver.y();
            if (y == null || !y.u()) {
                ikb ikbVar = this.d;
                double d = ikbVar.b;
                double d2 = ikbVar.d;
                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
                TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
                float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
                double d3 = ikbVar.c;
                double d4 = ikbVar.e;
                float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
                float f4 = ((float) ((d2 * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
                float f5 = ((float) ((d4 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
                rhb rhbVar = this.a;
                rhbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
                rhbVar.e = (int) (255.0f * f);
                canvas.save();
                double d5 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
                if (d5 != 0.0d) {
                    canvas.rotate((float) d5, f2, f3);
                }
                Rect rect = ul.Q;
                float height = (rhbVar.getBounds().height() * 0.61f) / 2.0f;
                rect.set((int) (rhbVar.getBounds().centerX() - height), (int) (rhbVar.getBounds().centerY() - height), (int) (rhbVar.getBounds().centerX() + height), (int) (rhbVar.getBounds().centerY() + height));
                rhbVar.c(1.0f);
                rhbVar.draw(canvas);
                qa9Var.c(rect);
                qa9Var.h = f;
                qa9Var.d(rhbVar.a == 1 ? -1 : -16777216);
                qa9Var.a(canvas);
                canvas.restore();
            }
        }
    }

    @Override // ekb
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override // ekb
    public final void c(View view) {
        qa9 qa9Var = this.c;
        if (qa9Var.f == view) {
            return;
        }
        if (!qa9Var.g) {
            qa9Var.f = view;
            return;
        }
        qa9Var.b(false);
        qa9Var.f = view;
        qa9Var.b(true);
    }
}
