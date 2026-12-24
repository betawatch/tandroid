// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class uob extends rob {
    public final tob a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final /* synthetic */ vob d;

    public uob(vob vobVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = vobVar;
        this.b = tL_mediaAreaWeather;
        fbd fbdVar = new fbd();
        fbdVar.c = tL_mediaAreaWeather.emoji;
        fbdVar.d = (float) tL_mediaAreaWeather.temperature_c;
        tob tobVar = new tob(this, a.b, bm.p);
        this.a = tobVar;
        tobVar.setMaxWidth(bm.q.x);
        tobVar.setIsVideo(false);
        tobVar.d(znc.t0, fbdVar.c);
        tobVar.setText(fbdVar.a());
        tobVar.e(3, tL_mediaAreaWeather.color);
        tobVar.f();
    }

    @Override // rob
    public final void a(Canvas canvas, float f) {
        vob vobVar = this.d;
        double d = vobVar.b;
        double d2 = vobVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
        double d3 = vobVar.c;
        double d4 = vobVar.e;
        float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * mediaAreaCoordinates.w) / 100.0d);
        float f5 = (float) ((d4 * mediaAreaCoordinates.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        tob tobVar = this.a;
        float min = Math.min(f4 / ((tobVar.getWidthInternal() - tobVar.getPaddingLeft()) - tobVar.getPaddingRight()), f5 / ((tobVar.getHeightInternal() - tobVar.getPaddingTop()) - tobVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - tobVar.getPaddingLeft(), ((-r3) / 2.0f) - tobVar.getPaddingTop());
        tobVar.a(canvas);
        canvas.restore();
    }

    @Override // rob
    public final void b(boolean z) {
        tob tobVar = this.a;
        if (!z) {
            tobVar.L = false;
            tobVar.r.J();
            tobVar.s.J();
        } else {
            tobVar.L = true;
            if (tobVar.M) {
                tobVar.s.H();
            } else {
                tobVar.r.H();
            }
        }
    }

    @Override // rob
    public final void c(View view) {
        this.c = view;
    }
}
