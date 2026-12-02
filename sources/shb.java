// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class shb extends phb {
    public final rhb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final /* synthetic */ thb d;

    public shb(thb thbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = thbVar;
        this.b = tL_mediaAreaWeather;
        k2d k2dVar = new k2d();
        k2dVar.c = tL_mediaAreaWeather.emoji;
        k2dVar.d = (float) tL_mediaAreaWeather.temperature_c;
        rhb rhbVar = new rhb(this, a.b, gl.p);
        this.a = rhbVar;
        rhbVar.setMaxWidth(gl.q.x);
        rhbVar.setIsVideo(false);
        rhbVar.d(dgc.t0, k2dVar.c);
        rhbVar.setText(k2dVar.a());
        rhbVar.e(3, tL_mediaAreaWeather.color);
        rhbVar.f();
    }

    @Override // phb
    public final void a(Canvas canvas, float f) {
        thb thbVar = this.d;
        double d = thbVar.b;
        double d2 = thbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
        double d3 = thbVar.c;
        double d4 = thbVar.e;
        float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * mediaAreaCoordinates.w) / 100.0d);
        float f5 = (float) ((d4 * mediaAreaCoordinates.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        rhb rhbVar = this.a;
        float min = Math.min(f4 / ((rhbVar.getWidthInternal() - rhbVar.getPaddingLeft()) - rhbVar.getPaddingRight()), f5 / ((rhbVar.getHeightInternal() - rhbVar.getPaddingTop()) - rhbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - rhbVar.getPaddingLeft(), ((-r3) / 2.0f) - rhbVar.getPaddingTop());
        rhbVar.a(canvas);
        canvas.restore();
    }

    @Override // phb
    public final void b(boolean z) {
        rhb rhbVar = this.a;
        if (!z) {
            rhbVar.L = false;
            rhbVar.r.K();
            rhbVar.s.K();
        } else {
            rhbVar.L = true;
            if (rhbVar.M) {
                rhbVar.s.I();
            } else {
                rhbVar.r.I();
            }
        }
    }

    @Override // phb
    public final void c(View view) {
        this.c = view;
    }
}
