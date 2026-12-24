// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class pwb extends mwb {
    public final owb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final /* synthetic */ qwb d;

    public pwb(qwb qwbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = qwbVar;
        this.b = tL_mediaAreaWeather;
        tkd tkdVar = new tkd();
        tkdVar.c = tL_mediaAreaWeather.emoji;
        tkdVar.d = (float) tL_mediaAreaWeather.temperature_c;
        owb owbVar = new owb(this, a.b, cn.p);
        this.a = owbVar;
        owbVar.setMaxWidth(cn.q.x);
        owbVar.setIsVideo(false);
        owbVar.d(hwc.w0, tkdVar.c);
        owbVar.setText(tkdVar.a());
        owbVar.e(3, tL_mediaAreaWeather.color);
        owbVar.f();
    }

    @Override // mwb
    public final void a(Canvas canvas, float f) {
        qwb qwbVar = this.d;
        double d = qwbVar.b;
        double d2 = qwbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
        double d3 = qwbVar.c;
        double d4 = qwbVar.e;
        float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * mediaAreaCoordinates.w) / 100.0d);
        float f5 = (float) ((d4 * mediaAreaCoordinates.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        owb owbVar = this.a;
        float min = Math.min(f4 / ((owbVar.getWidthInternal() - owbVar.getPaddingLeft()) - owbVar.getPaddingRight()), f5 / ((owbVar.getHeightInternal() - owbVar.getPaddingTop()) - owbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - owbVar.getPaddingLeft(), ((-r3) / 2.0f) - owbVar.getPaddingTop());
        owbVar.a(canvas);
        canvas.restore();
    }

    @Override // mwb
    public final void b(boolean z) {
        owb owbVar = this.a;
        if (!z) {
            owbVar.O = false;
            owbVar.r.J();
            owbVar.s.J();
        } else {
            owbVar.O = true;
            if (owbVar.P) {
                owbVar.s.H();
            } else {
                owbVar.r.H();
            }
        }
    }

    @Override // mwb
    public final void c(View view) {
        this.c = view;
    }
}
