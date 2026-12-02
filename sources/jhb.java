// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public abstract class jhb {
    public float b;
    public bka d;
    public ImageReceiver e;
    public ta8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static hhb b(cka ckaVar) {
        if (ckaVar == null) {
            return null;
        }
        af0 imageView = ckaVar.getImageView();
        hhb hhbVar = new hhb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float f = i;
        float f2 = iArr[1];
        float width = imageView.getWidth() + i;
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = hhbVar.c;
        rectF.set(f, f2, width, height);
        hhbVar.d = new bka(imageView.getContext(), null, false, R.drawable.large_repost_story, ckaVar.E);
        hhbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return hhbVar;
    }

    public static ihb c(mi3 mi3Var) {
        if (mi3Var == null) {
            return null;
        }
        ImageReceiver imageReceiver = mi3Var.r;
        if (mi3Var.getRootView() == null) {
            return null;
        }
        float f = imageReceiver.N0;
        ihb ihbVar = new ihb(mi3Var, f / 2.0f);
        float[] fArr = new float[2];
        mi3Var.getRootView().getLocationOnScreen(new int[2]);
        ol.q1(mi3Var, (ViewGroup) mi3Var.getRootView(), fArr);
        float f2 = r5[0] + fArr[0] + imageReceiver.L0;
        float f3 = r5[1] + fArr[1] + imageReceiver.M0;
        RectF rectF = ihbVar.c;
        rectF.set(f2, f3, f2 + f, f + f3);
        ihbVar.e = imageReceiver;
        ihbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return ihbVar;
    }

    public static hhb d(hib hibVar) {
        ob8 currentPeerView;
        ta8 ta8Var;
        if (hibVar == null) {
            return null;
        }
        hhb hhbVar = new hhb(hibVar, (byte) 1);
        xhb xhbVar = hibVar.o0;
        if (xhbVar == null || (currentPeerView = xhbVar.getCurrentPeerView()) == null || (ta8Var = currentPeerView.W0) == null) {
            return null;
        }
        vhb vhbVar = hibVar.s;
        float x = vhbVar == null ? 0.0f : vhbVar.getX();
        vhb vhbVar2 = hibVar.s;
        float y = vhbVar2 != null ? vhbVar2.getY() : 0.0f;
        hhbVar.c.set(ta8Var.getX() + currentPeerView.getX() + hibVar.Y + x + hibVar.w.getLeft(), ta8Var.getY() + currentPeerView.getY() + hibVar.X + y + hibVar.w.getTop(), (((x + hibVar.Y) + hibVar.w.getRight()) - (hibVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - ta8Var.getRight()), (((y + hibVar.X) + hibVar.w.getBottom()) - (hibVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - ta8Var.getBottom()));
        hhbVar.a = true;
        hhbVar.b = ol.M(8.0f);
        ob8 x2 = hibVar.x();
        if (x2 != null) {
            hhbVar.f = x2.W0;
        }
        return hhbVar;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
