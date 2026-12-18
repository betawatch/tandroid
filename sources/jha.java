// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jha {
    public int a;
    public ArrayList b;
    public float c = 1.0f;
    public final OvershootInterpolator d = new OvershootInterpolator(3.0f);
    public final /* synthetic */ kha e;

    public jha(kha khaVar) {
        this.e = khaVar;
    }

    public final void a(Canvas canvas, Drawable drawable, rha rhaVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.e.o3.o1);
        } else if ((rhaVar.r || rhaVar.S) && rhaVar.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = rhaVar.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), rhaVar.f.w());
            rhaVar.f.setAlpha(f);
            rhaVar.f.g(canvas);
            canvas.restore();
        }
    }
}
