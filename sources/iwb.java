// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class iwb extends fwb {
    public final hwb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final /* synthetic */ jwb d;

    public iwb(jwb jwbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = jwbVar;
        this.b = tL_mediaAreaWeather;
        a4f a4fVar = new a4f();
        a4fVar.c = tL_mediaAreaWeather.emoji;
        a4fVar.d = (float) tL_mediaAreaWeather.temperature_c;
        hwb hwbVar = new hwb(this, a.b, an.p);
        this.a = hwbVar;
        hwbVar.setMaxWidth(an.q.x);
        hwbVar.setIsVideo(false);
        hwbVar.d(mfe.w0, a4fVar.c);
        hwbVar.setText(a4fVar.a());
        hwbVar.e(3, tL_mediaAreaWeather.color);
        hwbVar.f();
    }

    @Override // fwb
    public final void a(Canvas canvas, float f) {
        jwb jwbVar = this.d;
        double d = jwbVar.b;
        double d2 = jwbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
        double d3 = jwbVar.c;
        double d4 = jwbVar.e;
        float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * mediaAreaCoordinates.w) / 100.0d);
        float f5 = (float) ((d4 * mediaAreaCoordinates.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        hwb hwbVar = this.a;
        float min = Math.min(f4 / ((hwbVar.getWidthInternal() - hwbVar.getPaddingLeft()) - hwbVar.getPaddingRight()), f5 / ((hwbVar.getHeightInternal() - hwbVar.getPaddingTop()) - hwbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - hwbVar.getPaddingLeft(), ((-r3) / 2.0f) - hwbVar.getPaddingTop());
        hwbVar.a(canvas);
        canvas.restore();
    }

    @Override // fwb
    public final void b(boolean z) {
        hwb hwbVar = this.a;
        if (!z) {
            hwbVar.O = false;
            hwbVar.r.J();
            hwbVar.s.J();
        } else {
            hwbVar.O = true;
            if (hwbVar.P) {
                hwbVar.s.H();
            } else {
                hwbVar.r.H();
            }
        }
    }

    @Override // fwb
    public final void c(View view) {
        this.c = view;
    }
}
