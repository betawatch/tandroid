// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class a9b {
    public float b;
    public nda d;
    public ImageReceiver e;
    public m88 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static y8b b(oda odaVar) {
        if (odaVar == null) {
            return null;
        }
        vf0 imageView = odaVar.getImageView();
        y8b y8bVar = new y8b(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float f = i;
        float f2 = iArr[1];
        float width = imageView.getWidth() + i;
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = y8bVar.c;
        rectF.set(f, f2, width, height);
        y8bVar.d = new nda(imageView.getContext(), null, false, R.drawable.large_repost_story, odaVar.H);
        y8bVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return y8bVar;
    }

    public static z8b c(fh3 fh3Var) {
        if (fh3Var == null) {
            return null;
        }
        ImageReceiver imageReceiver = fh3Var.r;
        if (fh3Var.getRootView() == null) {
            return null;
        }
        float f = imageReceiver.Q0;
        z8b z8bVar = new z8b(fh3Var, f / 2.0f);
        float[] fArr = new float[2];
        fh3Var.getRootView().getLocationOnScreen(new int[2]);
        pm.t1(fh3Var, (ViewGroup) fh3Var.getRootView(), fArr);
        float f2 = r5[0] + fArr[0] + imageReceiver.O0;
        float f3 = r5[1] + fArr[1] + imageReceiver.P0;
        RectF rectF = z8bVar.c;
        rectF.set(f2, f3, f2 + f, f + f3);
        z8bVar.e = imageReceiver;
        z8bVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return z8bVar;
    }

    public static y8b d(v9b v9bVar) {
        f98 currentPeerView;
        m88 m88Var;
        if (v9bVar == null) {
            return null;
        }
        y8b y8bVar = new y8b(v9bVar, (byte) 1);
        m9b m9bVar = v9bVar.r0;
        if (m9bVar == null || (currentPeerView = m9bVar.getCurrentPeerView()) == null || (m88Var = currentPeerView.G0) == null) {
            return null;
        }
        k9b k9bVar = v9bVar.s;
        float x = k9bVar == null ? 0.0f : k9bVar.getX();
        k9b k9bVar2 = v9bVar.s;
        float y = k9bVar2 != null ? k9bVar2.getY() : 0.0f;
        y8bVar.c.set(m88Var.getX() + currentPeerView.getX() + v9bVar.b0 + x + v9bVar.w.getLeft(), m88Var.getY() + currentPeerView.getY() + v9bVar.a0 + y + v9bVar.w.getTop(), (((x + v9bVar.b0) + v9bVar.w.getRight()) - (v9bVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - m88Var.getRight()), (((y + v9bVar.a0) + v9bVar.w.getBottom()) - (v9bVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - m88Var.getBottom()));
        y8bVar.a = true;
        y8bVar.b = pm.M(8.0f);
        f98 x2 = v9bVar.x();
        if (x2 != null) {
            y8bVar.f = x2.G0;
        }
        return y8bVar;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
