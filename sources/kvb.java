// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class kvb extends hvb {
    public final jvb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final /* synthetic */ lvb d;

    public kvb(lvb lvbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = lvbVar;
        this.b = tL_mediaAreaWeather;
        l2f l2fVar = new l2f();
        l2fVar.c = tL_mediaAreaWeather.emoji;
        l2fVar.d = (float) tL_mediaAreaWeather.temperature_c;
        jvb jvbVar = new jvb(this, a.b, an.p);
        this.a = jvbVar;
        jvbVar.setMaxWidth(an.q.x);
        jvbVar.setIsVideo(false);
        jvbVar.d(aee.w0, l2fVar.c);
        jvbVar.setText(l2fVar.a());
        jvbVar.e(3, tL_mediaAreaWeather.color);
        jvbVar.f();
    }

    @Override // hvb
    public final void a(Canvas canvas, float f) {
        lvb lvbVar = this.d;
        double d = lvbVar.b;
        double d2 = lvbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
        double d3 = lvbVar.c;
        double d4 = lvbVar.e;
        float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * mediaAreaCoordinates.w) / 100.0d);
        float f5 = (float) ((d4 * mediaAreaCoordinates.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        jvb jvbVar = this.a;
        float min = Math.min(f4 / ((jvbVar.getWidthInternal() - jvbVar.getPaddingLeft()) - jvbVar.getPaddingRight()), f5 / ((jvbVar.getHeightInternal() - jvbVar.getPaddingTop()) - jvbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - jvbVar.getPaddingLeft(), ((-r3) / 2.0f) - jvbVar.getPaddingTop());
        jvbVar.a(canvas);
        canvas.restore();
    }

    @Override // hvb
    public final void b(boolean z) {
        jvb jvbVar = this.a;
        if (!z) {
            jvbVar.O = false;
            jvbVar.r.J();
            jvbVar.s.J();
        } else {
            jvbVar.O = true;
            if (jvbVar.P) {
                jvbVar.s.H();
            } else {
                jvbVar.r.H();
            }
        }
    }

    @Override // hvb
    public final void c(View view) {
        this.c = view;
    }
}
