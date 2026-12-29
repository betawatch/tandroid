// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class nlb {
    public float b;
    public poa d;
    public ImageReceiver e;
    public ag8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static llb b(qoa qoaVar) {
        if (qoaVar == null) {
            return null;
        }
        cg0 imageView = qoaVar.getImageView();
        llb llbVar = new llb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float f = i;
        float f2 = iArr[1];
        float width = imageView.getWidth() + i;
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = llbVar.c;
        rectF.set(f, f2, width, height);
        llbVar.d = new poa(imageView.getContext(), null, false, R.drawable.large_repost_story, qoaVar.H);
        llbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return llbVar;
    }

    public static mlb c(zj3 zj3Var) {
        if (zj3Var == null) {
            return null;
        }
        ImageReceiver imageReceiver = zj3Var.r;
        if (zj3Var.getRootView() == null) {
            return null;
        }
        float f = imageReceiver.Q0;
        mlb mlbVar = new mlb(zj3Var, f / 2.0f);
        float[] fArr = new float[2];
        zj3Var.getRootView().getLocationOnScreen(new int[2]);
        nm.t1(zj3Var, (ViewGroup) zj3Var.getRootView(), fArr);
        float f2 = r5[0] + fArr[0] + imageReceiver.O0;
        float f3 = r5[1] + fArr[1] + imageReceiver.P0;
        RectF rectF = mlbVar.c;
        rectF.set(f2, f3, f2 + f, f + f3);
        mlbVar.e = imageReceiver;
        mlbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return mlbVar;
    }

    public static llb d(lmb lmbVar) {
        tg8 currentPeerView;
        ag8 ag8Var;
        if (lmbVar == null) {
            return null;
        }
        llb llbVar = new llb(lmbVar, (byte) 1);
        bmb bmbVar = lmbVar.r0;
        if (bmbVar == null || (currentPeerView = bmbVar.getCurrentPeerView()) == null || (ag8Var = currentPeerView.G0) == null) {
            return null;
        }
        zlb zlbVar = lmbVar.s;
        float x = zlbVar == null ? 0.0f : zlbVar.getX();
        zlb zlbVar2 = lmbVar.s;
        float y = zlbVar2 != null ? zlbVar2.getY() : 0.0f;
        llbVar.c.set(ag8Var.getX() + currentPeerView.getX() + lmbVar.b0 + x + lmbVar.w.getLeft(), ag8Var.getY() + currentPeerView.getY() + lmbVar.a0 + y + lmbVar.w.getTop(), (((x + lmbVar.b0) + lmbVar.w.getRight()) - (lmbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - ag8Var.getRight()), (((y + lmbVar.a0) + lmbVar.w.getBottom()) - (lmbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - ag8Var.getBottom()));
        llbVar.a = true;
        llbVar.b = nm.M(8.0f);
        tg8 x2 = lmbVar.x();
        if (x2 != null) {
            llbVar.f = x2.G0;
        }
        return llbVar;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
