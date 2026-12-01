// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class rhb extends ohb {
    public final qhb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final /* synthetic */ shb d;

    public rhb(shb shbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = shbVar;
        this.b = tL_mediaAreaWeather;
        j2d j2dVar = new j2d();
        j2dVar.c = tL_mediaAreaWeather.emoji;
        j2dVar.d = (float) tL_mediaAreaWeather.temperature_c;
        qhb qhbVar = new qhb(this, a.b, gl.p);
        this.a = qhbVar;
        qhbVar.setMaxWidth(gl.q.x);
        qhbVar.setIsVideo(false);
        qhbVar.d(bgc.t0, j2dVar.c);
        qhbVar.setText(j2dVar.a());
        qhbVar.e(3, tL_mediaAreaWeather.color);
        qhbVar.f();
    }

    @Override // ohb
    public final void a(Canvas canvas, float f) {
        shb shbVar = this.d;
        double d = shbVar.b;
        double d2 = shbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
        double d3 = shbVar.c;
        double d4 = shbVar.e;
        float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * mediaAreaCoordinates.w) / 100.0d);
        float f5 = (float) ((d4 * mediaAreaCoordinates.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        qhb qhbVar = this.a;
        float min = Math.min(f4 / ((qhbVar.getWidthInternal() - qhbVar.getPaddingLeft()) - qhbVar.getPaddingRight()), f5 / ((qhbVar.getHeightInternal() - qhbVar.getPaddingTop()) - qhbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - qhbVar.getPaddingLeft(), ((-r3) / 2.0f) - qhbVar.getPaddingTop());
        qhbVar.a(canvas);
        canvas.restore();
    }

    @Override // ohb
    public final void b(boolean z) {
        qhb qhbVar = this.a;
        if (!z) {
            qhbVar.L = false;
            qhbVar.r.K();
            qhbVar.s.K();
        } else {
            qhbVar.L = true;
            if (qhbVar.M) {
                qhbVar.s.I();
            } else {
                qhbVar.r.I();
            }
        }
    }

    @Override // ohb
    public final void c(View view) {
        this.c = view;
    }
}
