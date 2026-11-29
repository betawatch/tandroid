// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class pfb extends mfb {
    public final ofb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final /* synthetic */ qfb d;

    public pfb(qfb qfbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = qfbVar;
        this.b = tL_mediaAreaWeather;
        a0d a0dVar = new a0d();
        a0dVar.c = tL_mediaAreaWeather.emoji;
        a0dVar.d = (float) tL_mediaAreaWeather.temperature_c;
        ofb ofbVar = new ofb(this, a.b, hm.p);
        this.a = ofbVar;
        ofbVar.setMaxWidth(hm.q.x);
        ofbVar.setIsVideo(false);
        ofbVar.d(aec.t0, a0dVar.c);
        ofbVar.setText(a0dVar.a());
        ofbVar.e(3, tL_mediaAreaWeather.color);
        ofbVar.f();
    }

    @Override // mfb
    public final void a(Canvas canvas, float f) {
        qfb qfbVar = this.d;
        double d = qfbVar.b;
        double d2 = qfbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
        double d3 = qfbVar.c;
        double d4 = qfbVar.e;
        float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * mediaAreaCoordinates.w) / 100.0d);
        float f5 = (float) ((d4 * mediaAreaCoordinates.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        ofb ofbVar = this.a;
        float min = Math.min(f4 / ((ofbVar.getWidthInternal() - ofbVar.getPaddingLeft()) - ofbVar.getPaddingRight()), f5 / ((ofbVar.getHeightInternal() - ofbVar.getPaddingTop()) - ofbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - ofbVar.getPaddingLeft(), ((-r3) / 2.0f) - ofbVar.getPaddingTop());
        ofbVar.a(canvas);
        canvas.restore();
    }

    @Override // mfb
    public final void b(boolean z) {
        ofb ofbVar = this.a;
        if (!z) {
            ofbVar.L = false;
            ofbVar.r.K();
            ofbVar.s.K();
        } else {
            ofbVar.L = true;
            if (ofbVar.M) {
                ofbVar.s.I();
            } else {
                ofbVar.r.I();
            }
        }
    }

    @Override // mfb
    public final void c(View view) {
        this.c = view;
    }
}
