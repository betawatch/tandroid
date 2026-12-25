// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class rvb extends ovb {
    public final qvb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final /* synthetic */ svb d;

    public rvb(svb svbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = svbVar;
        this.b = tL_mediaAreaWeather;
        kjd kjdVar = new kjd();
        kjdVar.c = tL_mediaAreaWeather.emoji;
        kjdVar.d = (float) tL_mediaAreaWeather.temperature_c;
        qvb qvbVar = new qvb(this, a.b, cn.p);
        this.a = qvbVar;
        qvbVar.setMaxWidth(cn.q.x);
        qvbVar.setIsVideo(false);
        qvbVar.d(yuc.w0, kjdVar.c);
        qvbVar.setText(kjdVar.a());
        qvbVar.e(3, tL_mediaAreaWeather.color);
        qvbVar.f();
    }

    @Override // ovb
    public final void a(Canvas canvas, float f) {
        svb svbVar = this.d;
        double d = svbVar.b;
        double d2 = svbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
        double d3 = svbVar.c;
        double d4 = svbVar.e;
        float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * mediaAreaCoordinates.w) / 100.0d);
        float f5 = (float) ((d4 * mediaAreaCoordinates.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        qvb qvbVar = this.a;
        float min = Math.min(f4 / ((qvbVar.getWidthInternal() - qvbVar.getPaddingLeft()) - qvbVar.getPaddingRight()), f5 / ((qvbVar.getHeightInternal() - qvbVar.getPaddingTop()) - qvbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - qvbVar.getPaddingLeft(), ((-r3) / 2.0f) - qvbVar.getPaddingTop());
        qvbVar.a(canvas);
        canvas.restore();
    }

    @Override // ovb
    public final void b(boolean z) {
        qvb qvbVar = this.a;
        if (!z) {
            qvbVar.O = false;
            qvbVar.r.J();
            qvbVar.s.J();
        } else {
            qvbVar.O = true;
            if (qvbVar.P) {
                qvbVar.s.H();
            } else {
                qvbVar.r.H();
            }
        }
    }

    @Override // ovb
    public final void c(View view) {
        this.c = view;
    }
}
