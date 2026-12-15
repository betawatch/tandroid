// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public abstract class slb {
    public float b;
    public wna d;
    public ImageReceiver e;
    public le8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static qlb b(xna xnaVar) {
        if (xnaVar == null) {
            return null;
        }
        mf0 imageView = xnaVar.getImageView();
        qlb qlbVar = new qlb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float f = i;
        float f2 = iArr[1];
        float width = imageView.getWidth() + i;
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = qlbVar.c;
        rectF.set(f, f2, width, height);
        qlbVar.d = new wna(imageView.getContext(), null, false, R.drawable.large_repost_story, xnaVar.E);
        qlbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return qlbVar;
    }

    public static rlb c(kj3 kj3Var) {
        if (kj3Var == null) {
            return null;
        }
        ImageReceiver imageReceiver = kj3Var.r;
        if (kj3Var.getRootView() == null) {
            return null;
        }
        float f = imageReceiver.N0;
        rlb rlbVar = new rlb(kj3Var, f / 2.0f);
        float[] fArr = new float[2];
        kj3Var.getRootView().getLocationOnScreen(new int[2]);
        bm.s1(kj3Var, (ViewGroup) kj3Var.getRootView(), fArr);
        float f2 = r5[0] + fArr[0] + imageReceiver.L0;
        float f3 = r5[1] + fArr[1] + imageReceiver.M0;
        RectF rectF = rlbVar.c;
        rectF.set(f2, f3, f2 + f, f + f3);
        rlbVar.e = imageReceiver;
        rlbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return rlbVar;
    }

    public static qlb d(qmb qmbVar) {
        ff8 currentPeerView;
        le8 le8Var;
        if (qmbVar == null) {
            return null;
        }
        qlb qlbVar = new qlb(qmbVar, (byte) 1);
        gmb gmbVar = qmbVar.o0;
        if (gmbVar == null || (currentPeerView = gmbVar.getCurrentPeerView()) == null || (le8Var = currentPeerView.D0) == null) {
            return null;
        }
        emb embVar = qmbVar.s;
        float x = embVar == null ? 0.0f : embVar.getX();
        emb embVar2 = qmbVar.s;
        float y = embVar2 != null ? embVar2.getY() : 0.0f;
        qlbVar.c.set(le8Var.getX() + currentPeerView.getX() + qmbVar.Y + x + qmbVar.w.getLeft(), le8Var.getY() + currentPeerView.getY() + qmbVar.X + y + qmbVar.w.getTop(), (((x + qmbVar.Y) + qmbVar.w.getRight()) - (qmbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - le8Var.getRight()), (((y + qmbVar.X) + qmbVar.w.getBottom()) - (qmbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - le8Var.getBottom()));
        qlbVar.a = true;
        qlbVar.b = bm.M(8.0f);
        ff8 w = qmbVar.w();
        if (w != null) {
            qlbVar.f = w.D0;
        }
        return qlbVar;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
