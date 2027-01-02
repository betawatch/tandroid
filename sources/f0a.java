// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f0a {
    public int a;
    public ArrayList b;
    public float c = 1.0f;
    public final OvershootInterpolator d = new OvershootInterpolator(3.0f);
    public final /* synthetic */ g0a e;

    public f0a(g0a g0aVar) {
        this.e = g0aVar;
    }

    public final void a(Canvas canvas, Drawable drawable, n0a n0aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.e.n3.o1);
        } else if ((n0aVar.r || n0aVar.S) && n0aVar.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = n0aVar.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), n0aVar.f.w());
            n0aVar.f.setAlpha(f);
            n0aVar.f.g(canvas);
            canvas.restore();
        }
    }
}
