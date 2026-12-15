// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class pmb extends omb {
    public final bkb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final rc9 c;
    public final /* synthetic */ smb d;

    public pmb(smb smbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = smbVar;
        bkb bkbVar = new bkb(null);
        this.a = bkbVar;
        rc9 rc9Var = new rc9(null);
        this.c = rc9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            bkbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            bkbVar.a();
        }
        rc9Var.i = true;
        rc9Var.e(xd9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override // omb
    public final void a(Canvas canvas, float f) {
        rc9 rc9Var = this.c;
        qm qmVar = rc9Var.b;
        ImageReceiver imageReceiver = qmVar != null ? qmVar.k : rc9Var.a;
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            db9 y = imageReceiver.y();
            if (y == null || !y.u()) {
                smb smbVar = this.d;
                double d = smbVar.b;
                double d2 = smbVar.d;
                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
                TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
                float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
                double d3 = smbVar.c;
                double d4 = smbVar.e;
                float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
                float f4 = ((float) ((d2 * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
                float f5 = ((float) ((d4 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
                bkb bkbVar = this.a;
                bkbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
                bkbVar.e = (int) (255.0f * f);
                canvas.save();
                double d5 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
                if (d5 != 0.0d) {
                    canvas.rotate((float) d5, f2, f3);
                }
                Rect rect = bm.Q;
                float height = (bkbVar.getBounds().height() * 0.61f) / 2.0f;
                rect.set((int) (bkbVar.getBounds().centerX() - height), (int) (bkbVar.getBounds().centerY() - height), (int) (bkbVar.getBounds().centerX() + height), (int) (bkbVar.getBounds().centerY() + height));
                bkbVar.c(1.0f);
                bkbVar.draw(canvas);
                rc9Var.c(rect);
                rc9Var.h = f;
                rc9Var.d(bkbVar.a == 1 ? -1 : -16777216);
                rc9Var.a(canvas);
                canvas.restore();
            }
        }
    }

    @Override // omb
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override // omb
    public final void c(View view) {
        rc9 rc9Var = this.c;
        if (rc9Var.f == view) {
            return;
        }
        if (!rc9Var.g) {
            rc9Var.f = view;
            return;
        }
        rc9Var.b(false);
        rc9Var.f = view;
        rc9Var.b(true);
    }
}
