// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ngb extends kgb {
    public final mgb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final /* synthetic */ ogb d;

    public ngb(ogb ogbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = ogbVar;
        this.b = tL_mediaAreaWeather;
        g1d g1dVar = new g1d();
        g1dVar.c = tL_mediaAreaWeather.emoji;
        g1dVar.d = (float) tL_mediaAreaWeather.temperature_c;
        mgb mgbVar = new mgb(this, a.b, hl.p);
        this.a = mgbVar;
        mgbVar.setMaxWidth(hl.q.x);
        mgbVar.setIsVideo(false);
        mgbVar.d(wec.t0, g1dVar.c);
        mgbVar.setText(g1dVar.a());
        mgbVar.e(3, tL_mediaAreaWeather.color);
        mgbVar.f();
    }

    @Override // kgb
    public final void a(Canvas canvas, float f) {
        ogb ogbVar = this.d;
        double d = ogbVar.b;
        double d2 = ogbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
        double d3 = ogbVar.c;
        double d4 = ogbVar.e;
        float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * mediaAreaCoordinates.w) / 100.0d);
        float f5 = (float) ((d4 * mediaAreaCoordinates.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        mgb mgbVar = this.a;
        float min = Math.min(f4 / ((mgbVar.getWidthInternal() - mgbVar.getPaddingLeft()) - mgbVar.getPaddingRight()), f5 / ((mgbVar.getHeightInternal() - mgbVar.getPaddingTop()) - mgbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - mgbVar.getPaddingLeft(), ((-r3) / 2.0f) - mgbVar.getPaddingTop());
        mgbVar.a(canvas);
        canvas.restore();
    }

    @Override // kgb
    public final void b(boolean z) {
        mgb mgbVar = this.a;
        if (!z) {
            mgbVar.L = false;
            mgbVar.r.K();
            mgbVar.s.K();
        } else {
            mgbVar.L = true;
            if (mgbVar.M) {
                mgbVar.s.I();
            } else {
                mgbVar.r.I();
            }
        }
    }

    @Override // kgb
    public final void c(View view) {
        this.c = view;
    }
}
