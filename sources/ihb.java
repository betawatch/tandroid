// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public abstract class ihb {
    public float b;
    public aka d;
    public ImageReceiver e;
    public sa8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static ghb b(bka bkaVar) {
        if (bkaVar == null) {
            return null;
        }
        af0 imageView = bkaVar.getImageView();
        ghb ghbVar = new ghb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float f = i;
        float f2 = iArr[1];
        float width = imageView.getWidth() + i;
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = ghbVar.c;
        rectF.set(f, f2, width, height);
        ghbVar.d = new aka(imageView.getContext(), null, false, R.drawable.large_repost_story, bkaVar.E);
        ghbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return ghbVar;
    }

    public static hhb c(mi3 mi3Var) {
        if (mi3Var == null) {
            return null;
        }
        ImageReceiver imageReceiver = mi3Var.r;
        if (mi3Var.getRootView() == null) {
            return null;
        }
        float f = imageReceiver.N0;
        hhb hhbVar = new hhb(mi3Var, f / 2.0f);
        float[] fArr = new float[2];
        mi3Var.getRootView().getLocationOnScreen(new int[2]);
        ol.q1(mi3Var, (ViewGroup) mi3Var.getRootView(), fArr);
        float f2 = r5[0] + fArr[0] + imageReceiver.L0;
        float f3 = r5[1] + fArr[1] + imageReceiver.M0;
        RectF rectF = hhbVar.c;
        rectF.set(f2, f3, f2 + f, f + f3);
        hhbVar.e = imageReceiver;
        hhbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return hhbVar;
    }

    public static ghb d(gib gibVar) {
        nb8 currentPeerView;
        sa8 sa8Var;
        if (gibVar == null) {
            return null;
        }
        ghb ghbVar = new ghb(gibVar, (byte) 1);
        whb whbVar = gibVar.o0;
        if (whbVar == null || (currentPeerView = whbVar.getCurrentPeerView()) == null || (sa8Var = currentPeerView.W0) == null) {
            return null;
        }
        uhb uhbVar = gibVar.s;
        float x = uhbVar == null ? 0.0f : uhbVar.getX();
        uhb uhbVar2 = gibVar.s;
        float y = uhbVar2 != null ? uhbVar2.getY() : 0.0f;
        ghbVar.c.set(sa8Var.getX() + currentPeerView.getX() + gibVar.Y + x + gibVar.w.getLeft(), sa8Var.getY() + currentPeerView.getY() + gibVar.X + y + gibVar.w.getTop(), (((x + gibVar.Y) + gibVar.w.getRight()) - (gibVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - sa8Var.getRight()), (((y + gibVar.X) + gibVar.w.getBottom()) - (gibVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - sa8Var.getBottom()));
        ghbVar.a = true;
        ghbVar.b = ol.M(8.0f);
        nb8 x2 = gibVar.x();
        if (x2 != null) {
            ghbVar.f = x2.W0;
        }
        return ghbVar;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
