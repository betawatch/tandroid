// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public abstract class pgb {
    public float b;
    public kja d;
    public ImageReceiver e;
    public ca8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static ngb b(lja ljaVar) {
        if (ljaVar == null) {
            return null;
        }
        ne0 imageView = ljaVar.getImageView();
        ngb ngbVar = new ngb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float f = i;
        float f2 = iArr[1];
        float width = imageView.getWidth() + i;
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = ngbVar.c;
        rectF.set(f, f2, width, height);
        ngbVar.d = new kja(imageView.getContext(), null, false, R.drawable.large_repost_story, ljaVar.E);
        ngbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return ngbVar;
    }

    public static ogb c(th3 th3Var) {
        if (th3Var == null) {
            return null;
        }
        ImageReceiver imageReceiver = th3Var.r;
        if (th3Var.getRootView() == null) {
            return null;
        }
        float f = imageReceiver.N0;
        ogb ogbVar = new ogb(th3Var, f / 2.0f);
        float[] fArr = new float[2];
        th3Var.getRootView().getLocationOnScreen(new int[2]);
        gl.q1(th3Var, (ViewGroup) th3Var.getRootView(), fArr);
        float f2 = r5[0] + fArr[0] + imageReceiver.L0;
        float f3 = r5[1] + fArr[1] + imageReceiver.M0;
        RectF rectF = ogbVar.c;
        rectF.set(f2, f3, f2 + f, f + f3);
        ogbVar.e = imageReceiver;
        ogbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return ogbVar;
    }

    public static ngb d(nhb nhbVar) {
        xa8 currentPeerView;
        ca8 ca8Var;
        if (nhbVar == null) {
            return null;
        }
        ngb ngbVar = new ngb(nhbVar, (byte) 1);
        dhb dhbVar = nhbVar.o0;
        if (dhbVar == null || (currentPeerView = dhbVar.getCurrentPeerView()) == null || (ca8Var = currentPeerView.S0) == null) {
            return null;
        }
        bhb bhbVar = nhbVar.s;
        float x = bhbVar == null ? 0.0f : bhbVar.getX();
        bhb bhbVar2 = nhbVar.s;
        float y = bhbVar2 != null ? bhbVar2.getY() : 0.0f;
        ngbVar.c.set(ca8Var.getX() + currentPeerView.getX() + nhbVar.Y + x + nhbVar.w.getLeft(), ca8Var.getY() + currentPeerView.getY() + nhbVar.X + y + nhbVar.w.getTop(), (((x + nhbVar.Y) + nhbVar.w.getRight()) - (nhbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - ca8Var.getRight()), (((y + nhbVar.X) + nhbVar.w.getBottom()) - (nhbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - ca8Var.getBottom()));
        ngbVar.a = true;
        ngbVar.b = gl.M(8.0f);
        xa8 w = nhbVar.w();
        if (w != null) {
            ngbVar.f = w.S0;
        }
        return ngbVar;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
