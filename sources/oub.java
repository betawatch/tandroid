// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class oub extends lub {
    public final nub a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final /* synthetic */ pub d;

    public oub(pub pubVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = pubVar;
        this.b = tL_mediaAreaWeather;
        fid fidVar = new fid();
        fidVar.c = tL_mediaAreaWeather.emoji;
        fidVar.d = (float) tL_mediaAreaWeather.temperature_c;
        nub nubVar = new nub(this, a.b, cm.p);
        this.a = nubVar;
        nubVar.setMaxWidth(cm.q.x);
        nubVar.setIsVideo(false);
        nubVar.d(ztc.w0, fidVar.c);
        nubVar.setText(fidVar.a());
        nubVar.e(3, tL_mediaAreaWeather.color);
        nubVar.f();
    }

    @Override // lub
    public final void a(Canvas canvas, float f) {
        pub pubVar = this.d;
        double d = pubVar.b;
        double d2 = pubVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
        double d3 = pubVar.c;
        double d4 = pubVar.e;
        float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * mediaAreaCoordinates.w) / 100.0d);
        float f5 = (float) ((d4 * mediaAreaCoordinates.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        nub nubVar = this.a;
        float min = Math.min(f4 / ((nubVar.getWidthInternal() - nubVar.getPaddingLeft()) - nubVar.getPaddingRight()), f5 / ((nubVar.getHeightInternal() - nubVar.getPaddingTop()) - nubVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - nubVar.getPaddingLeft(), ((-r3) / 2.0f) - nubVar.getPaddingTop());
        nubVar.a(canvas);
        canvas.restore();
    }

    @Override // lub
    public final void b(boolean z) {
        nub nubVar = this.a;
        if (!z) {
            nubVar.O = false;
            nubVar.r.J();
            nubVar.s.J();
        } else {
            nubVar.O = true;
            if (nubVar.P) {
                nubVar.s.H();
            } else {
                nubVar.r.H();
            }
        }
    }

    @Override // lub
    public final void c(View view) {
        this.c = view;
    }
}
