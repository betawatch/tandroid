// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class kib extends hib {
    public final jib a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final /* synthetic */ lib d;

    public kib(lib libVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = libVar;
        this.b = tL_mediaAreaWeather;
        i3d i3dVar = new i3d();
        i3dVar.c = tL_mediaAreaWeather.emoji;
        i3dVar.d = (float) tL_mediaAreaWeather.temperature_c;
        jib jibVar = new jib(this, a.b, ol.p);
        this.a = jibVar;
        jibVar.setMaxWidth(ol.q.x);
        jibVar.setIsVideo(false);
        jibVar.d(xgc.t0, i3dVar.c);
        jibVar.setText(i3dVar.a());
        jibVar.e(3, tL_mediaAreaWeather.color);
        jibVar.f();
    }

    @Override // hib
    public final void a(Canvas canvas, float f) {
        lib libVar = this.d;
        double d = libVar.b;
        double d2 = libVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
        double d3 = libVar.c;
        double d4 = libVar.e;
        float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * mediaAreaCoordinates.w) / 100.0d);
        float f5 = (float) ((d4 * mediaAreaCoordinates.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        jib jibVar = this.a;
        float min = Math.min(f4 / ((jibVar.getWidthInternal() - jibVar.getPaddingLeft()) - jibVar.getPaddingRight()), f5 / ((jibVar.getHeightInternal() - jibVar.getPaddingTop()) - jibVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - jibVar.getPaddingLeft(), ((-r3) / 2.0f) - jibVar.getPaddingTop());
        jibVar.a(canvas);
        canvas.restore();
    }

    @Override // hib
    public final void b(boolean z) {
        jib jibVar = this.a;
        if (!z) {
            jibVar.L = false;
            jibVar.r.K();
            jibVar.s.K();
        } else {
            jibVar.L = true;
            if (jibVar.M) {
                jibVar.s.I();
            } else {
                jibVar.r.I();
            }
        }
    }

    @Override // hib
    public final void c(View view) {
        this.c = view;
    }
}
