// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class dlb extends alb {
    public final clb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final /* synthetic */ elb d;

    public dlb(elb elbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = elbVar;
        this.b = tL_mediaAreaWeather;
        a6d a6dVar = new a6d();
        a6dVar.c = tL_mediaAreaWeather.emoji;
        a6dVar.d = (float) tL_mediaAreaWeather.temperature_c;
        clb clbVar = new clb(this, a.b, bm.p);
        this.a = clbVar;
        clbVar.setMaxWidth(bm.q.x);
        clbVar.setIsVideo(false);
        clbVar.d(njc.t0, a6dVar.c);
        clbVar.setText(a6dVar.a());
        clbVar.e(3, tL_mediaAreaWeather.color);
        clbVar.f();
    }

    @Override // alb
    public final void a(Canvas canvas, float f) {
        elb elbVar = this.d;
        double d = elbVar.b;
        double d2 = elbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
        double d3 = elbVar.c;
        double d4 = elbVar.e;
        float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * mediaAreaCoordinates.w) / 100.0d);
        float f5 = (float) ((d4 * mediaAreaCoordinates.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        clb clbVar = this.a;
        float min = Math.min(f4 / ((clbVar.getWidthInternal() - clbVar.getPaddingLeft()) - clbVar.getPaddingRight()), f5 / ((clbVar.getHeightInternal() - clbVar.getPaddingTop()) - clbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - clbVar.getPaddingLeft(), ((-r3) / 2.0f) - clbVar.getPaddingTop());
        clbVar.a(canvas);
        canvas.restore();
    }

    @Override // alb
    public final void b(boolean z) {
        clb clbVar = this.a;
        if (!z) {
            clbVar.L = false;
            clbVar.r.K();
            clbVar.s.K();
        } else {
            clbVar.L = true;
            if (clbVar.M) {
                clbVar.s.I();
            } else {
                clbVar.r.I();
            }
        }
    }

    @Override // alb
    public final void c(View view) {
        this.c = view;
    }
}
