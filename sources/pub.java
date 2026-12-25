// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class pub {
    public float b;
    public lwa d;
    public ImageReceiver e;
    public ql8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static nub b(mwa mwaVar) {
        if (mwaVar == null) {
            return null;
        }
        yg0 imageView = mwaVar.getImageView();
        nub nubVar = new nub(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float f = i;
        float f2 = iArr[1];
        float width = imageView.getWidth() + i;
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = nubVar.c;
        rectF.set(f, f2, width, height);
        nubVar.d = new lwa(imageView.getContext(), null, false, R.drawable.large_repost_story, mwaVar.H);
        nubVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return nubVar;
    }

    public static oub c(bn3 bn3Var) {
        if (bn3Var == null) {
            return null;
        }
        ImageReceiver imageReceiver = bn3Var.r;
        if (bn3Var.getRootView() == null) {
            return null;
        }
        float f = imageReceiver.Q0;
        oub oubVar = new oub(bn3Var, f / 2.0f);
        float[] fArr = new float[2];
        bn3Var.getRootView().getLocationOnScreen(new int[2]);
        cn.t1(bn3Var, (ViewGroup) bn3Var.getRootView(), fArr);
        float f2 = r5[0] + fArr[0] + imageReceiver.O0;
        float f3 = r5[1] + fArr[1] + imageReceiver.P0;
        RectF rectF = oubVar.c;
        rectF.set(f2, f3, f2 + f, f + f3);
        oubVar.e = imageReceiver;
        oubVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return oubVar;
    }

    public static nub d(nvb nvbVar) {
        jm8 currentPeerView;
        ql8 ql8Var;
        if (nvbVar == null) {
            return null;
        }
        nub nubVar = new nub(nvbVar, (byte) 1);
        dvb dvbVar = nvbVar.r0;
        if (dvbVar == null || (currentPeerView = dvbVar.getCurrentPeerView()) == null || (ql8Var = currentPeerView.G0) == null) {
            return null;
        }
        bvb bvbVar = nvbVar.s;
        float x = bvbVar == null ? 0.0f : bvbVar.getX();
        bvb bvbVar2 = nvbVar.s;
        float y = bvbVar2 != null ? bvbVar2.getY() : 0.0f;
        nubVar.c.set(ql8Var.getX() + currentPeerView.getX() + nvbVar.b0 + x + nvbVar.w.getLeft(), ql8Var.getY() + currentPeerView.getY() + nvbVar.a0 + y + nvbVar.w.getTop(), (((x + nvbVar.b0) + nvbVar.w.getRight()) - (nvbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - ql8Var.getRight()), (((y + nvbVar.a0) + nvbVar.w.getBottom()) - (nvbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - ql8Var.getBottom()));
        nubVar.a = true;
        nubVar.b = cn.M(8.0f);
        jm8 w = nvbVar.w();
        if (w != null) {
            nubVar.f = w.G0;
        }
        return nubVar;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
