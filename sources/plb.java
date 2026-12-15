// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public abstract class plb {
    public float b;
    public vna d;
    public ImageReceiver e;
    public ke8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static nlb b(wna wnaVar) {
        if (wnaVar == null) {
            return null;
        }
        mf0 imageView = wnaVar.getImageView();
        nlb nlbVar = new nlb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float f = i;
        float f2 = iArr[1];
        float width = imageView.getWidth() + i;
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = nlbVar.c;
        rectF.set(f, f2, width, height);
        nlbVar.d = new vna(imageView.getContext(), null, false, R.drawable.large_repost_story, wnaVar.E);
        nlbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return nlbVar;
    }

    public static olb c(kj3 kj3Var) {
        if (kj3Var == null) {
            return null;
        }
        ImageReceiver imageReceiver = kj3Var.r;
        if (kj3Var.getRootView() == null) {
            return null;
        }
        float f = imageReceiver.N0;
        olb olbVar = new olb(kj3Var, f / 2.0f);
        float[] fArr = new float[2];
        kj3Var.getRootView().getLocationOnScreen(new int[2]);
        bm.s1(kj3Var, (ViewGroup) kj3Var.getRootView(), fArr);
        float f2 = r5[0] + fArr[0] + imageReceiver.L0;
        float f3 = r5[1] + fArr[1] + imageReceiver.M0;
        RectF rectF = olbVar.c;
        rectF.set(f2, f3, f2 + f, f + f3);
        olbVar.e = imageReceiver;
        olbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return olbVar;
    }

    public static nlb d(nmb nmbVar) {
        ef8 currentPeerView;
        ke8 ke8Var;
        if (nmbVar == null) {
            return null;
        }
        nlb nlbVar = new nlb(nmbVar, (byte) 1);
        dmb dmbVar = nmbVar.o0;
        if (dmbVar == null || (currentPeerView = dmbVar.getCurrentPeerView()) == null || (ke8Var = currentPeerView.D0) == null) {
            return null;
        }
        bmb bmbVar = nmbVar.s;
        float x = bmbVar == null ? 0.0f : bmbVar.getX();
        bmb bmbVar2 = nmbVar.s;
        float y = bmbVar2 != null ? bmbVar2.getY() : 0.0f;
        nlbVar.c.set(ke8Var.getX() + currentPeerView.getX() + nmbVar.Y + x + nmbVar.w.getLeft(), ke8Var.getY() + currentPeerView.getY() + nmbVar.X + y + nmbVar.w.getTop(), (((x + nmbVar.Y) + nmbVar.w.getRight()) - (nmbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - ke8Var.getRight()), (((y + nmbVar.X) + nmbVar.w.getBottom()) - (nmbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - ke8Var.getBottom()));
        nlbVar.a = true;
        nlbVar.b = bm.M(8.0f);
        ef8 w = nmbVar.w();
        if (w != null) {
            nlbVar.f = w.D0;
        }
        return nlbVar;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
