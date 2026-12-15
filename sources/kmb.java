// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class kmb extends hmb {
    public final jmb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final /* synthetic */ lmb d;

    public kmb(lmb lmbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = lmbVar;
        this.b = tL_mediaAreaWeather;
        k7d k7dVar = new k7d();
        k7dVar.c = tL_mediaAreaWeather.emoji;
        k7dVar.d = (float) tL_mediaAreaWeather.temperature_c;
        jmb jmbVar = new jmb(this, a.b, bm.p);
        this.a = jmbVar;
        jmbVar.setMaxWidth(bm.q.x);
        jmbVar.setIsVideo(false);
        jmbVar.d(wkc.t0, k7dVar.c);
        jmbVar.setText(k7dVar.a());
        jmbVar.e(3, tL_mediaAreaWeather.color);
        jmbVar.f();
    }

    @Override // hmb
    public final void a(Canvas canvas, float f) {
        lmb lmbVar = this.d;
        double d = lmbVar.b;
        double d2 = lmbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
        double d3 = lmbVar.c;
        double d4 = lmbVar.e;
        float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * mediaAreaCoordinates.w) / 100.0d);
        float f5 = (float) ((d4 * mediaAreaCoordinates.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        jmb jmbVar = this.a;
        float min = Math.min(f4 / ((jmbVar.getWidthInternal() - jmbVar.getPaddingLeft()) - jmbVar.getPaddingRight()), f5 / ((jmbVar.getHeightInternal() - jmbVar.getPaddingTop()) - jmbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - jmbVar.getPaddingLeft(), ((-r3) / 2.0f) - jmbVar.getPaddingTop());
        jmbVar.a(canvas);
        canvas.restore();
    }

    @Override // hmb
    public final void b(boolean z) {
        jmb jmbVar = this.a;
        if (!z) {
            jmbVar.L = false;
            jmbVar.r.K();
            jmbVar.s.K();
        } else {
            jmbVar.L = true;
            if (jmbVar.M) {
                jmbVar.s.I();
            } else {
                jmbVar.r.I();
            }
        }
    }

    @Override // hmb
    public final void c(View view) {
        this.c = view;
    }
}
