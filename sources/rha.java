// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rha {
    public int a;
    public ArrayList b;
    public float c = 1.0f;
    public final OvershootInterpolator d = new OvershootInterpolator(3.0f);
    public final /* synthetic */ sha e;

    public rha(sha shaVar) {
        this.e = shaVar;
    }

    public final void a(Canvas canvas, Drawable drawable, zha zhaVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.e.n3.o1);
        } else if ((zhaVar.r || zhaVar.S) && zhaVar.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = zhaVar.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), zhaVar.f.w());
            zhaVar.f.setAlpha(f);
            zhaVar.f.g(canvas);
            canvas.restore();
        }
    }
}
