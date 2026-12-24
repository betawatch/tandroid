// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public abstract class ovb {
    public float b;
    public lxa d;
    public ImageReceiver e;
    public qm8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static mvb b(mxa mxaVar) {
        if (mxaVar == null) {
            return null;
        }
        yg0 imageView = mxaVar.getImageView();
        mvb mvbVar = new mvb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float f = i;
        float f2 = iArr[1];
        float width = imageView.getWidth() + i;
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = mvbVar.c;
        rectF.set(f, f2, width, height);
        mvbVar.d = new lxa(imageView.getContext(), null, false, R.drawable.large_repost_story, mxaVar.H);
        mvbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return mvbVar;
    }

    public static nvb c(dn3 dn3Var) {
        if (dn3Var == null) {
            return null;
        }
        ImageReceiver imageReceiver = dn3Var.r;
        if (dn3Var.getRootView() == null) {
            return null;
        }
        float f = imageReceiver.Q0;
        nvb nvbVar = new nvb(dn3Var, f / 2.0f);
        float[] fArr = new float[2];
        dn3Var.getRootView().getLocationOnScreen(new int[2]);
        cn.t1(dn3Var, (ViewGroup) dn3Var.getRootView(), fArr);
        float f2 = r5[0] + fArr[0] + imageReceiver.O0;
        float f3 = r5[1] + fArr[1] + imageReceiver.P0;
        RectF rectF = nvbVar.c;
        rectF.set(f2, f3, f2 + f, f + f3);
        nvbVar.e = imageReceiver;
        nvbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return nvbVar;
    }

    public static mvb d(lwb lwbVar) {
        jn8 currentPeerView;
        qm8 qm8Var;
        if (lwbVar == null) {
            return null;
        }
        mvb mvbVar = new mvb(lwbVar, (byte) 1);
        bwb bwbVar = lwbVar.r0;
        if (bwbVar == null || (currentPeerView = bwbVar.getCurrentPeerView()) == null || (qm8Var = currentPeerView.G0) == null) {
            return null;
        }
        zvb zvbVar = lwbVar.s;
        float x = zvbVar == null ? 0.0f : zvbVar.getX();
        zvb zvbVar2 = lwbVar.s;
        float y = zvbVar2 != null ? zvbVar2.getY() : 0.0f;
        mvbVar.c.set(qm8Var.getX() + currentPeerView.getX() + lwbVar.b0 + x + lwbVar.w.getLeft(), qm8Var.getY() + currentPeerView.getY() + lwbVar.a0 + y + lwbVar.w.getTop(), (((x + lwbVar.b0) + lwbVar.w.getRight()) - (lwbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - qm8Var.getRight()), (((y + lwbVar.a0) + lwbVar.w.getBottom()) - (lwbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - qm8Var.getBottom()));
        mvbVar.a = true;
        mvbVar.b = cn.M(8.0f);
        jn8 w = lwbVar.w();
        if (w != null) {
            mvbVar.f = w.G0;
        }
        return mvbVar;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
