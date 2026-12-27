// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public abstract class hvb {
    public float b;
    public dxa d;
    public ImageReceiver e;
    public mm8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static fvb b(exa exaVar) {
        if (exaVar == null) {
            return null;
        }
        vg0 imageView = exaVar.getImageView();
        fvb fvbVar = new fvb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float f = i;
        float f2 = iArr[1];
        float width = imageView.getWidth() + i;
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = fvbVar.c;
        rectF.set(f, f2, width, height);
        fvbVar.d = new dxa(imageView.getContext(), null, false, R.drawable.large_repost_story, exaVar.H);
        fvbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return fvbVar;
    }

    public static gvb c(wm3 wm3Var) {
        if (wm3Var == null) {
            return null;
        }
        ImageReceiver imageReceiver = wm3Var.r;
        if (wm3Var.getRootView() == null) {
            return null;
        }
        float f = imageReceiver.Q0;
        gvb gvbVar = new gvb(wm3Var, f / 2.0f);
        float[] fArr = new float[2];
        wm3Var.getRootView().getLocationOnScreen(new int[2]);
        an.t1(wm3Var, (ViewGroup) wm3Var.getRootView(), fArr);
        float f2 = r5[0] + fArr[0] + imageReceiver.O0;
        float f3 = r5[1] + fArr[1] + imageReceiver.P0;
        RectF rectF = gvbVar.c;
        rectF.set(f2, f3, f2 + f, f + f3);
        gvbVar.e = imageReceiver;
        gvbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return gvbVar;
    }

    public static fvb d(ewb ewbVar) {
        fn8 currentPeerView;
        mm8 mm8Var;
        if (ewbVar == null) {
            return null;
        }
        fvb fvbVar = new fvb(ewbVar, (byte) 1);
        uvb uvbVar = ewbVar.r0;
        if (uvbVar == null || (currentPeerView = uvbVar.getCurrentPeerView()) == null || (mm8Var = currentPeerView.G0) == null) {
            return null;
        }
        svb svbVar = ewbVar.s;
        float x = svbVar == null ? 0.0f : svbVar.getX();
        svb svbVar2 = ewbVar.s;
        float y = svbVar2 != null ? svbVar2.getY() : 0.0f;
        fvbVar.c.set(mm8Var.getX() + currentPeerView.getX() + ewbVar.b0 + x + ewbVar.w.getLeft(), mm8Var.getY() + currentPeerView.getY() + ewbVar.a0 + y + ewbVar.w.getTop(), (((x + ewbVar.b0) + ewbVar.w.getRight()) - (ewbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - mm8Var.getRight()), (((y + ewbVar.a0) + ewbVar.w.getBottom()) - (ewbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - mm8Var.getBottom()));
        fvbVar.a = true;
        fvbVar.b = an.M(8.0f);
        fn8 x2 = ewbVar.x();
        if (x2 != null) {
            fvbVar.f = x2.G0;
        }
        return fvbVar;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
