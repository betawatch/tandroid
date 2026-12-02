// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class lib extends iib {
    public final kib a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final /* synthetic */ mib d;

    public lib(mib mibVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = mibVar;
        this.b = tL_mediaAreaWeather;
        j3d j3dVar = new j3d();
        j3dVar.c = tL_mediaAreaWeather.emoji;
        j3dVar.d = (float) tL_mediaAreaWeather.temperature_c;
        kib kibVar = new kib(this, a.b, ol.p);
        this.a = kibVar;
        kibVar.setMaxWidth(ol.q.x);
        kibVar.setIsVideo(false);
        kibVar.d(ygc.t0, j3dVar.c);
        kibVar.setText(j3dVar.a());
        kibVar.e(3, tL_mediaAreaWeather.color);
        kibVar.f();
    }

    @Override // iib
    public final void a(Canvas canvas, float f) {
        mib mibVar = this.d;
        double d = mibVar.b;
        double d2 = mibVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
        double d3 = mibVar.c;
        double d4 = mibVar.e;
        float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * mediaAreaCoordinates.w) / 100.0d);
        float f5 = (float) ((d4 * mediaAreaCoordinates.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        kib kibVar = this.a;
        float min = Math.min(f4 / ((kibVar.getWidthInternal() - kibVar.getPaddingLeft()) - kibVar.getPaddingRight()), f5 / ((kibVar.getHeightInternal() - kibVar.getPaddingTop()) - kibVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - kibVar.getPaddingLeft(), ((-r3) / 2.0f) - kibVar.getPaddingTop());
        kibVar.a(canvas);
        canvas.restore();
    }

    @Override // iib
    public final void b(boolean z) {
        kib kibVar = this.a;
        if (!z) {
            kibVar.L = false;
            kibVar.r.K();
            kibVar.s.K();
        } else {
            kibVar.L = true;
            if (kibVar.M) {
                kibVar.s.I();
            } else {
                kibVar.r.I();
            }
        }
    }

    @Override // iib
    public final void c(View view) {
        this.c = view;
    }
}
