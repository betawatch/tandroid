// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class iub {
    public float b;
    public dwa d;
    public ImageReceiver e;
    public ml8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static gub b(ewa ewaVar) {
        if (ewaVar == null) {
            return null;
        }
        vg0 imageView = ewaVar.getImageView();
        gub gubVar = new gub(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float f = i;
        float f2 = iArr[1];
        float width = imageView.getWidth() + i;
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = gubVar.c;
        rectF.set(f, f2, width, height);
        gubVar.d = new dwa(imageView.getContext(), null, false, R.drawable.large_repost_story, ewaVar.H);
        gubVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return gubVar;
    }

    public static hub c(vm3 vm3Var) {
        if (vm3Var == null) {
            return null;
        }
        ImageReceiver imageReceiver = vm3Var.r;
        if (vm3Var.getRootView() == null) {
            return null;
        }
        float f = imageReceiver.Q0;
        hub hubVar = new hub(vm3Var, f / 2.0f);
        float[] fArr = new float[2];
        vm3Var.getRootView().getLocationOnScreen(new int[2]);
        an.t1(vm3Var, (ViewGroup) vm3Var.getRootView(), fArr);
        float f2 = r5[0] + fArr[0] + imageReceiver.O0;
        float f3 = r5[1] + fArr[1] + imageReceiver.P0;
        RectF rectF = hubVar.c;
        rectF.set(f2, f3, f2 + f, f + f3);
        hubVar.e = imageReceiver;
        hubVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return hubVar;
    }

    public static gub d(gvb gvbVar) {
        fm8 currentPeerView;
        ml8 ml8Var;
        if (gvbVar == null) {
            return null;
        }
        gub gubVar = new gub(gvbVar, (byte) 1);
        wub wubVar = gvbVar.r0;
        if (wubVar == null || (currentPeerView = wubVar.getCurrentPeerView()) == null || (ml8Var = currentPeerView.G0) == null) {
            return null;
        }
        uub uubVar = gvbVar.s;
        float x = uubVar == null ? 0.0f : uubVar.getX();
        uub uubVar2 = gvbVar.s;
        float y = uubVar2 != null ? uubVar2.getY() : 0.0f;
        gubVar.c.set(ml8Var.getX() + currentPeerView.getX() + gvbVar.b0 + x + gvbVar.w.getLeft(), ml8Var.getY() + currentPeerView.getY() + gvbVar.a0 + y + gvbVar.w.getTop(), (((x + gvbVar.b0) + gvbVar.w.getRight()) - (gvbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - ml8Var.getRight()), (((y + gvbVar.a0) + gvbVar.w.getBottom()) - (gvbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - ml8Var.getBottom()));
        gubVar.a = true;
        gubVar.b = an.M(8.0f);
        fm8 x2 = gvbVar.x();
        if (x2 != null) {
            gubVar.f = x2.G0;
        }
        return gubVar;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
