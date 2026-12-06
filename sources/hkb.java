// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class hkb extends ekb {
    public final gkb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final /* synthetic */ ikb d;

    public hkb(ikb ikbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = ikbVar;
        this.b = tL_mediaAreaWeather;
        f5d f5dVar = new f5d();
        f5dVar.c = tL_mediaAreaWeather.emoji;
        f5dVar.d = (float) tL_mediaAreaWeather.temperature_c;
        gkb gkbVar = new gkb(this, a.b, ul.p);
        this.a = gkbVar;
        gkbVar.setMaxWidth(ul.q.x);
        gkbVar.setIsVideo(false);
        gkbVar.d(uic.t0, f5dVar.c);
        gkbVar.setText(f5dVar.a());
        gkbVar.e(3, tL_mediaAreaWeather.color);
        gkbVar.f();
    }

    @Override // ekb
    public final void a(Canvas canvas, float f) {
        ikb ikbVar = this.d;
        double d = ikbVar.b;
        double d2 = ikbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
        double d3 = ikbVar.c;
        double d4 = ikbVar.e;
        float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * mediaAreaCoordinates.w) / 100.0d);
        float f5 = (float) ((d4 * mediaAreaCoordinates.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        gkb gkbVar = this.a;
        float min = Math.min(f4 / ((gkbVar.getWidthInternal() - gkbVar.getPaddingLeft()) - gkbVar.getPaddingRight()), f5 / ((gkbVar.getHeightInternal() - gkbVar.getPaddingTop()) - gkbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - gkbVar.getPaddingLeft(), ((-r3) / 2.0f) - gkbVar.getPaddingTop());
        gkbVar.a(canvas);
        canvas.restore();
    }

    @Override // ekb
    public final void b(boolean z) {
        gkb gkbVar = this.a;
        if (!z) {
            gkbVar.L = false;
            gkbVar.r.K();
            gkbVar.s.K();
        } else {
            gkbVar.L = true;
            if (gkbVar.M) {
                gkbVar.s.I();
            } else {
                gkbVar.r.I();
            }
        }
    }

    @Override // ekb
    public final void c(View view) {
        this.c = view;
    }
}
