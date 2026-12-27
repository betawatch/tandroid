// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ria {
    public int a;
    public ArrayList b;
    public float c = 1.0f;
    public final OvershootInterpolator d = new OvershootInterpolator(3.0f);
    public final /* synthetic */ sia e;

    public ria(sia siaVar) {
        this.e = siaVar;
    }

    public final void a(Canvas canvas, Drawable drawable, zia ziaVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.e.n3.o1);
        } else if ((ziaVar.r || ziaVar.S) && ziaVar.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = ziaVar.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), ziaVar.f.w());
            ziaVar.f.setAlpha(f);
            ziaVar.f.g(canvas);
            canvas.restore();
        }
    }
}
