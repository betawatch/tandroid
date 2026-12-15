// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class rmb extends omb {
    public final qmb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final /* synthetic */ smb d;

    public rmb(smb smbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = smbVar;
        this.b = tL_mediaAreaWeather;
        u7d u7dVar = new u7d();
        u7dVar.c = tL_mediaAreaWeather.emoji;
        u7dVar.d = (float) tL_mediaAreaWeather.temperature_c;
        qmb qmbVar = new qmb(this, a.b, bm.p);
        this.a = qmbVar;
        qmbVar.setMaxWidth(bm.q.x);
        qmbVar.setIsVideo(false);
        qmbVar.d(dlc.t0, u7dVar.c);
        qmbVar.setText(u7dVar.a());
        qmbVar.e(3, tL_mediaAreaWeather.color);
        qmbVar.f();
    }

    @Override // omb
    public final void a(Canvas canvas, float f) {
        smb smbVar = this.d;
        double d = smbVar.b;
        double d2 = smbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
        double d3 = smbVar.c;
        double d4 = smbVar.e;
        float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * mediaAreaCoordinates.w) / 100.0d);
        float f5 = (float) ((d4 * mediaAreaCoordinates.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        qmb qmbVar = this.a;
        float min = Math.min(f4 / ((qmbVar.getWidthInternal() - qmbVar.getPaddingLeft()) - qmbVar.getPaddingRight()), f5 / ((qmbVar.getHeightInternal() - qmbVar.getPaddingTop()) - qmbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - qmbVar.getPaddingLeft(), ((-r3) / 2.0f) - qmbVar.getPaddingTop());
        qmbVar.a(canvas);
        canvas.restore();
    }

    @Override // omb
    public final void b(boolean z) {
        qmb qmbVar = this.a;
        if (!z) {
            qmbVar.L = false;
            qmbVar.r.K();
            qmbVar.s.K();
        } else {
            qmbVar.L = true;
            if (qmbVar.M) {
                qmbVar.s.I();
            } else {
                qmbVar.r.I();
            }
        }
    }

    @Override // omb
    public final void c(View view) {
        this.c = view;
    }
}
