// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public abstract class qgb {
    public float b;
    public lja d;
    public ImageReceiver e;
    public da8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static ogb b(mja mjaVar) {
        if (mjaVar == null) {
            return null;
        }
        ne0 imageView = mjaVar.getImageView();
        ogb ogbVar = new ogb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float f = i;
        float f2 = iArr[1];
        float width = imageView.getWidth() + i;
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = ogbVar.c;
        rectF.set(f, f2, width, height);
        ogbVar.d = new lja(imageView.getContext(), null, false, R.drawable.large_repost_story, mjaVar.E);
        ogbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return ogbVar;
    }

    public static pgb c(th3 th3Var) {
        if (th3Var == null) {
            return null;
        }
        ImageReceiver imageReceiver = th3Var.r;
        if (th3Var.getRootView() == null) {
            return null;
        }
        float f = imageReceiver.N0;
        pgb pgbVar = new pgb(th3Var, f / 2.0f);
        float[] fArr = new float[2];
        th3Var.getRootView().getLocationOnScreen(new int[2]);
        gl.q1(th3Var, (ViewGroup) th3Var.getRootView(), fArr);
        float f2 = r5[0] + fArr[0] + imageReceiver.L0;
        float f3 = r5[1] + fArr[1] + imageReceiver.M0;
        RectF rectF = pgbVar.c;
        rectF.set(f2, f3, f2 + f, f + f3);
        pgbVar.e = imageReceiver;
        pgbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return pgbVar;
    }

    public static ogb d(ohb ohbVar) {
        ya8 currentPeerView;
        da8 da8Var;
        if (ohbVar == null) {
            return null;
        }
        ogb ogbVar = new ogb(ohbVar, (byte) 1);
        ehb ehbVar = ohbVar.o0;
        if (ehbVar == null || (currentPeerView = ehbVar.getCurrentPeerView()) == null || (da8Var = currentPeerView.S0) == null) {
            return null;
        }
        chb chbVar = ohbVar.s;
        float x = chbVar == null ? 0.0f : chbVar.getX();
        chb chbVar2 = ohbVar.s;
        float y = chbVar2 != null ? chbVar2.getY() : 0.0f;
        ogbVar.c.set(da8Var.getX() + currentPeerView.getX() + ohbVar.Y + x + ohbVar.w.getLeft(), da8Var.getY() + currentPeerView.getY() + ohbVar.X + y + ohbVar.w.getTop(), (((x + ohbVar.Y) + ohbVar.w.getRight()) - (ohbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - da8Var.getRight()), (((y + ohbVar.X) + ohbVar.w.getBottom()) - (ohbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - da8Var.getBottom()));
        ogbVar.a = true;
        ogbVar.b = gl.M(8.0f);
        ya8 w = ohbVar.w();
        if (w != null) {
            ogbVar.f = w.S0;
        }
        return ogbVar;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
