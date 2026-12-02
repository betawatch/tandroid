// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class jib extends iib {
    public final vfb a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final z89 c;
    public final /* synthetic */ mib d;

    public jib(mib mibVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = mibVar;
        vfb vfbVar = new vfb(null);
        this.a = vfbVar;
        z89 z89Var = new z89(null);
        this.c = z89Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            vfbVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            vfbVar.a();
        }
        z89Var.i = true;
        z89Var.e(fa9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override // iib
    public final void a(Canvas canvas, float f) {
        z89 z89Var = this.c;
        dm dmVar = z89Var.b;
        ImageReceiver imageReceiver = dmVar != null ? dmVar.k : z89Var.a;
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            l79 y = imageReceiver.y();
            if (y == null || !y.t()) {
                mib mibVar = this.d;
                double d = mibVar.b;
                double d2 = mibVar.d;
                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
                TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
                float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
                double d3 = mibVar.c;
                double d4 = mibVar.e;
                float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
                float f4 = ((float) ((d2 * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
                float f5 = ((float) ((d4 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
                vfb vfbVar = this.a;
                vfbVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
                vfbVar.e = (int) (255.0f * f);
                canvas.save();
                double d5 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
                if (d5 != 0.0d) {
                    canvas.rotate((float) d5, f2, f3);
                }
                Rect rect = ol.Q;
                float height = (vfbVar.getBounds().height() * 0.61f) / 2.0f;
                rect.set((int) (vfbVar.getBounds().centerX() - height), (int) (vfbVar.getBounds().centerY() - height), (int) (vfbVar.getBounds().centerX() + height), (int) (vfbVar.getBounds().centerY() + height));
                vfbVar.c(1.0f);
                vfbVar.draw(canvas);
                z89Var.c(rect);
                z89Var.h = f;
                z89Var.d(vfbVar.a == 1 ? -1 : -16777216);
                z89Var.a(canvas);
                canvas.restore();
            }
        }
    }

    @Override // iib
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override // iib
    public final void c(View view) {
        z89 z89Var = this.c;
        if (z89Var.f == view) {
            return;
        }
        if (!z89Var.g) {
            z89Var.f = view;
            return;
        }
        z89Var.b(false);
        z89Var.f = view;
        z89Var.b(true);
    }
}
