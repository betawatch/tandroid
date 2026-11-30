// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public abstract class eeb {
    public float b;
    public zga d;
    public ImageReceiver e;
    public s78 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static ceb b(aha ahaVar) {
        if (ahaVar == null) {
            return null;
        }
        de0 imageView = ahaVar.getImageView();
        ceb cebVar = new ceb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float f = i;
        float f2 = iArr[1];
        float width = imageView.getWidth() + i;
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = cebVar.c;
        rectF.set(f, f2, width, height);
        cebVar.d = new zga(imageView.getContext(), null, false, R.drawable.large_repost_story, ahaVar.E);
        cebVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return cebVar;
    }

    public static deb c(xg3 xg3Var) {
        if (xg3Var == null) {
            return null;
        }
        ImageReceiver imageReceiver = xg3Var.r;
        if (xg3Var.getRootView() == null) {
            return null;
        }
        float f = imageReceiver.N0;
        deb debVar = new deb(xg3Var, f / 2.0f);
        float[] fArr = new float[2];
        xg3Var.getRootView().getLocationOnScreen(new int[2]);
        gl.q1(xg3Var, (ViewGroup) xg3Var.getRootView(), fArr);
        float f2 = r5[0] + fArr[0] + imageReceiver.L0;
        float f3 = r5[1] + fArr[1] + imageReceiver.M0;
        RectF rectF = debVar.c;
        rectF.set(f2, f3, f2 + f, f + f3);
        debVar.e = imageReceiver;
        debVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return debVar;
    }

    public static ceb d(cfb cfbVar) {
        m88 currentPeerView;
        s78 s78Var;
        if (cfbVar == null) {
            return null;
        }
        ceb cebVar = new ceb(cfbVar, (byte) 1);
        seb sebVar = cfbVar.o0;
        if (sebVar == null || (currentPeerView = sebVar.getCurrentPeerView()) == null || (s78Var = currentPeerView.M0) == null) {
            return null;
        }
        qeb qebVar = cfbVar.s;
        float x = qebVar == null ? 0.0f : qebVar.getX();
        qeb qebVar2 = cfbVar.s;
        float y = qebVar2 != null ? qebVar2.getY() : 0.0f;
        cebVar.c.set(s78Var.getX() + currentPeerView.getX() + cfbVar.Y + x + cfbVar.w.getLeft(), s78Var.getY() + currentPeerView.getY() + cfbVar.X + y + cfbVar.w.getTop(), (((x + cfbVar.Y) + cfbVar.w.getRight()) - (cfbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - s78Var.getRight()), (((y + cfbVar.X) + cfbVar.w.getBottom()) - (cfbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - s78Var.getBottom()));
        cebVar.a = true;
        cebVar.b = gl.M(8.0f);
        m88 w = cfbVar.w();
        if (w != null) {
            cebVar.f = w.M0;
        }
        return cebVar;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
