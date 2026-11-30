// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class gfb extends dfb {
    public final ffb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final /* synthetic */ hfb d;

    public gfb(hfb hfbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = hfbVar;
        this.b = tL_mediaAreaWeather;
        qzc qzcVar = new qzc();
        qzcVar.c = tL_mediaAreaWeather.emoji;
        qzcVar.d = (float) tL_mediaAreaWeather.temperature_c;
        ffb ffbVar = new ffb(this, a.b, gl.p);
        this.a = ffbVar;
        ffbVar.setMaxWidth(gl.q.x);
        ffbVar.setIsVideo(false);
        ffbVar.d(pdc.t0, qzcVar.c);
        ffbVar.setText(qzcVar.a());
        ffbVar.e(3, tL_mediaAreaWeather.color);
        ffbVar.f();
    }

    @Override // dfb
    public final void a(Canvas canvas, float f) {
        hfb hfbVar = this.d;
        double d = hfbVar.b;
        double d2 = hfbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
        double d3 = hfbVar.c;
        double d4 = hfbVar.e;
        float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * mediaAreaCoordinates.w) / 100.0d);
        float f5 = (float) ((d4 * mediaAreaCoordinates.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        ffb ffbVar = this.a;
        float min = Math.min(f4 / ((ffbVar.getWidthInternal() - ffbVar.getPaddingLeft()) - ffbVar.getPaddingRight()), f5 / ((ffbVar.getHeightInternal() - ffbVar.getPaddingTop()) - ffbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - ffbVar.getPaddingLeft(), ((-r3) / 2.0f) - ffbVar.getPaddingTop());
        ffbVar.a(canvas);
        canvas.restore();
    }

    @Override // dfb
    public final void b(boolean z) {
        ffb ffbVar = this.a;
        if (!z) {
            ffbVar.L = false;
            ffbVar.r.K();
            ffbVar.s.K();
        } else {
            ffbVar.L = true;
            if (ffbVar.M) {
                ffbVar.s.I();
            } else {
                ffbVar.r.I();
            }
        }
    }

    @Override // dfb
    public final void c(View view) {
        this.c = view;
    }
}
