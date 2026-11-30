// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public abstract class lfb {
    public float b;
    public fia d;
    public ImageReceiver e;
    public z88 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static jfb b(gia giaVar) {
        if (giaVar == null) {
            return null;
        }
        de0 imageView = giaVar.getImageView();
        jfb jfbVar = new jfb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float f = i;
        float f2 = iArr[1];
        float width = imageView.getWidth() + i;
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = jfbVar.c;
        rectF.set(f, f2, width, height);
        jfbVar.d = new fia(imageView.getContext(), null, false, R.drawable.large_repost_story, giaVar.E);
        jfbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return jfbVar;
    }

    public static kfb c(ah3 ah3Var) {
        if (ah3Var == null) {
            return null;
        }
        ImageReceiver imageReceiver = ah3Var.r;
        if (ah3Var.getRootView() == null) {
            return null;
        }
        float f = imageReceiver.N0;
        kfb kfbVar = new kfb(ah3Var, f / 2.0f);
        float[] fArr = new float[2];
        ah3Var.getRootView().getLocationOnScreen(new int[2]);
        hl.q1(ah3Var, (ViewGroup) ah3Var.getRootView(), fArr);
        float f2 = r5[0] + fArr[0] + imageReceiver.L0;
        float f3 = r5[1] + fArr[1] + imageReceiver.M0;
        RectF rectF = kfbVar.c;
        rectF.set(f2, f3, f2 + f, f + f3);
        kfbVar.e = imageReceiver;
        kfbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return kfbVar;
    }

    public static jfb d(jgb jgbVar) {
        t98 currentPeerView;
        z88 z88Var;
        if (jgbVar == null) {
            return null;
        }
        jfb jfbVar = new jfb(jgbVar, (byte) 1);
        zfb zfbVar = jgbVar.o0;
        if (zfbVar == null || (currentPeerView = zfbVar.getCurrentPeerView()) == null || (z88Var = currentPeerView.S0) == null) {
            return null;
        }
        xfb xfbVar = jgbVar.s;
        float x = xfbVar == null ? 0.0f : xfbVar.getX();
        xfb xfbVar2 = jgbVar.s;
        float y = xfbVar2 != null ? xfbVar2.getY() : 0.0f;
        jfbVar.c.set(z88Var.getX() + currentPeerView.getX() + jgbVar.Y + x + jgbVar.w.getLeft(), z88Var.getY() + currentPeerView.getY() + jgbVar.X + y + jgbVar.w.getTop(), (((x + jgbVar.Y) + jgbVar.w.getRight()) - (jgbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - z88Var.getRight()), (((y + jgbVar.X) + jgbVar.w.getBottom()) - (jgbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - z88Var.getBottom()));
        jfbVar.a = true;
        jfbVar.b = hl.M(8.0f);
        t98 w = jgbVar.w();
        if (w != null) {
            jfbVar.f = w.S0;
        }
        return jfbVar;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
