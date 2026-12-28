// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class sjb {
    public float b;
    public tma d;
    public ImageReceiver e;
    public ie8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static qjb b(uma umaVar) {
        if (umaVar == null) {
            return null;
        }
        cg0 imageView = umaVar.getImageView();
        qjb qjbVar = new qjb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float f = i;
        float f2 = iArr[1];
        float width = imageView.getWidth() + i;
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = qjbVar.c;
        rectF.set(f, f2, width, height);
        qjbVar.d = new tma(imageView.getContext(), null, false, R.drawable.large_repost_story, umaVar.H);
        qjbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return qjbVar;
    }

    public static rjb c(yj3 yj3Var) {
        if (yj3Var == null) {
            return null;
        }
        ImageReceiver imageReceiver = yj3Var.r;
        if (yj3Var.getRootView() == null) {
            return null;
        }
        float f = imageReceiver.Q0;
        rjb rjbVar = new rjb(yj3Var, f / 2.0f);
        float[] fArr = new float[2];
        yj3Var.getRootView().getLocationOnScreen(new int[2]);
        nm.t1(yj3Var, (ViewGroup) yj3Var.getRootView(), fArr);
        float f2 = r5[0] + fArr[0] + imageReceiver.O0;
        float f3 = r5[1] + fArr[1] + imageReceiver.P0;
        RectF rectF = rjbVar.c;
        rectF.set(f2, f3, f2 + f, f + f3);
        rjbVar.e = imageReceiver;
        rjbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return rjbVar;
    }

    public static qjb d(qkb qkbVar) {
        bf8 currentPeerView;
        ie8 ie8Var;
        if (qkbVar == null) {
            return null;
        }
        qjb qjbVar = new qjb(qkbVar, (byte) 1);
        gkb gkbVar = qkbVar.r0;
        if (gkbVar == null || (currentPeerView = gkbVar.getCurrentPeerView()) == null || (ie8Var = currentPeerView.G0) == null) {
            return null;
        }
        ekb ekbVar = qkbVar.s;
        float x = ekbVar == null ? 0.0f : ekbVar.getX();
        ekb ekbVar2 = qkbVar.s;
        float y = ekbVar2 != null ? ekbVar2.getY() : 0.0f;
        qjbVar.c.set(ie8Var.getX() + currentPeerView.getX() + qkbVar.b0 + x + qkbVar.w.getLeft(), ie8Var.getY() + currentPeerView.getY() + qkbVar.a0 + y + qkbVar.w.getTop(), (((x + qkbVar.b0) + qkbVar.w.getRight()) - (qkbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - ie8Var.getRight()), (((y + qkbVar.a0) + qkbVar.w.getBottom()) - (qkbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - ie8Var.getBottom()));
        qjbVar.a = true;
        qjbVar.b = nm.M(8.0f);
        bf8 x2 = qkbVar.x();
        if (x2 != null) {
            qjbVar.f = x2.G0;
        }
        return qjbVar;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
