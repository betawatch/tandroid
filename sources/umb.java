// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class umb extends rmb {
    public final tmb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final /* synthetic */ vmb d;

    public umb(vmb vmbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = vmbVar;
        this.b = tL_mediaAreaWeather;
        w7d w7dVar = new w7d();
        w7dVar.c = tL_mediaAreaWeather.emoji;
        w7dVar.d = (float) tL_mediaAreaWeather.temperature_c;
        tmb tmbVar = new tmb(this, a.b, bm.p);
        this.a = tmbVar;
        tmbVar.setMaxWidth(bm.q.x);
        tmbVar.setIsVideo(false);
        tmbVar.d(glc.t0, w7dVar.c);
        tmbVar.setText(w7dVar.a());
        tmbVar.e(3, tL_mediaAreaWeather.color);
        tmbVar.f();
    }

    @Override // rmb
    public final void a(Canvas canvas, float f) {
        vmb vmbVar = this.d;
        double d = vmbVar.b;
        double d2 = vmbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
        double d3 = vmbVar.c;
        double d4 = vmbVar.e;
        float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * mediaAreaCoordinates.w) / 100.0d);
        float f5 = (float) ((d4 * mediaAreaCoordinates.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        tmb tmbVar = this.a;
        float min = Math.min(f4 / ((tmbVar.getWidthInternal() - tmbVar.getPaddingLeft()) - tmbVar.getPaddingRight()), f5 / ((tmbVar.getHeightInternal() - tmbVar.getPaddingTop()) - tmbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - tmbVar.getPaddingLeft(), ((-r3) / 2.0f) - tmbVar.getPaddingTop());
        tmbVar.a(canvas);
        canvas.restore();
    }

    @Override // rmb
    public final void b(boolean z) {
        tmb tmbVar = this.a;
        if (!z) {
            tmbVar.L = false;
            tmbVar.r.K();
            tmbVar.s.K();
        } else {
            tmbVar.L = true;
            if (tmbVar.M) {
                tmbVar.s.I();
            } else {
                tmbVar.r.I();
            }
        }
    }

    @Override // rmb
    public final void c(View view) {
        this.c = view;
    }
}
