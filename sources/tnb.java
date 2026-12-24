// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public abstract class tnb {
    public float b;
    public vpa d;
    public ImageReceiver e;
    public cg8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static rnb b(wpa wpaVar) {
        if (wpaVar == null) {
            return null;
        }
        mf0 imageView = wpaVar.getImageView();
        rnb rnbVar = new rnb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float f = i;
        float f2 = iArr[1];
        float width = imageView.getWidth() + i;
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = rnbVar.c;
        rectF.set(f, f2, width, height);
        rnbVar.d = new vpa(imageView.getContext(), null, false, R.drawable.large_repost_story, wpaVar.E);
        rnbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return rnbVar;
    }

    public static snb c(jj3 jj3Var) {
        if (jj3Var == null) {
            return null;
        }
        ImageReceiver imageReceiver = jj3Var.r;
        if (jj3Var.getRootView() == null) {
            return null;
        }
        float f = imageReceiver.N0;
        snb snbVar = new snb(jj3Var, f / 2.0f);
        float[] fArr = new float[2];
        jj3Var.getRootView().getLocationOnScreen(new int[2]);
        bm.t1(jj3Var, (ViewGroup) jj3Var.getRootView(), fArr);
        float f2 = r5[0] + fArr[0] + imageReceiver.L0;
        float f3 = r5[1] + fArr[1] + imageReceiver.M0;
        RectF rectF = snbVar.c;
        rectF.set(f2, f3, f2 + f, f + f3);
        snbVar.e = imageReceiver;
        snbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return snbVar;
    }

    public static rnb d(qob qobVar) {
        vg8 currentPeerView;
        cg8 cg8Var;
        if (qobVar == null) {
            return null;
        }
        rnb rnbVar = new rnb(qobVar, (byte) 1);
        gob gobVar = qobVar.o0;
        if (gobVar == null || (currentPeerView = gobVar.getCurrentPeerView()) == null || (cg8Var = currentPeerView.D0) == null) {
            return null;
        }
        eob eobVar = qobVar.s;
        float x = eobVar == null ? 0.0f : eobVar.getX();
        eob eobVar2 = qobVar.s;
        float y = eobVar2 != null ? eobVar2.getY() : 0.0f;
        rnbVar.c.set(cg8Var.getX() + currentPeerView.getX() + qobVar.Y + x + qobVar.w.getLeft(), cg8Var.getY() + currentPeerView.getY() + qobVar.X + y + qobVar.w.getTop(), (((x + qobVar.Y) + qobVar.w.getRight()) - (qobVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - cg8Var.getRight()), (((y + qobVar.X) + qobVar.w.getBottom()) - (qobVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - cg8Var.getBottom()));
        rnbVar.a = true;
        rnbVar.b = bm.M(8.0f);
        vg8 x2 = qobVar.x();
        if (x2 != null) {
            rnbVar.f = x2.D0;
        }
        return rnbVar;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
