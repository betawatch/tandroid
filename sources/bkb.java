// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public abstract class bkb {
    public float b;
    public pma d;
    public ImageReceiver e;
    public od8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static zjb b(qma qmaVar) {
        if (qmaVar == null) {
            return null;
        }
        lf0 imageView = qmaVar.getImageView();
        zjb zjbVar = new zjb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float f = i;
        float f2 = iArr[1];
        float width = imageView.getWidth() + i;
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = zjbVar.c;
        rectF.set(f, f2, width, height);
        zjbVar.d = new pma(imageView.getContext(), null, false, R.drawable.large_repost_story, qmaVar.E);
        zjbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return zjbVar;
    }

    public static akb c(yi3 yi3Var) {
        if (yi3Var == null) {
            return null;
        }
        ImageReceiver imageReceiver = yi3Var.r;
        if (yi3Var.getRootView() == null) {
            return null;
        }
        float f = imageReceiver.N0;
        akb akbVar = new akb(yi3Var, f / 2.0f);
        float[] fArr = new float[2];
        yi3Var.getRootView().getLocationOnScreen(new int[2]);
        bm.s1(yi3Var, (ViewGroup) yi3Var.getRootView(), fArr);
        float f2 = r5[0] + fArr[0] + imageReceiver.L0;
        float f3 = r5[1] + fArr[1] + imageReceiver.M0;
        RectF rectF = akbVar.c;
        rectF.set(f2, f3, f2 + f, f + f3);
        akbVar.e = imageReceiver;
        akbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return akbVar;
    }

    public static zjb d(zkb zkbVar) {
        ie8 currentPeerView;
        od8 od8Var;
        if (zkbVar == null) {
            return null;
        }
        zjb zjbVar = new zjb(zkbVar, (byte) 1);
        pkb pkbVar = zkbVar.o0;
        if (pkbVar == null || (currentPeerView = pkbVar.getCurrentPeerView()) == null || (od8Var = currentPeerView.C0) == null) {
            return null;
        }
        nkb nkbVar = zkbVar.s;
        float x = nkbVar == null ? 0.0f : nkbVar.getX();
        nkb nkbVar2 = zkbVar.s;
        float y = nkbVar2 != null ? nkbVar2.getY() : 0.0f;
        zjbVar.c.set(od8Var.getX() + currentPeerView.getX() + zkbVar.Y + x + zkbVar.w.getLeft(), od8Var.getY() + currentPeerView.getY() + zkbVar.X + y + zkbVar.w.getTop(), (((x + zkbVar.Y) + zkbVar.w.getRight()) - (zkbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - od8Var.getRight()), (((y + zkbVar.X) + zkbVar.w.getBottom()) - (zkbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - od8Var.getBottom()));
        zjbVar.a = true;
        zjbVar.b = bm.M(8.0f);
        ie8 w = zkbVar.w();
        if (w != null) {
            zjbVar.f = w.C0;
        }
        return zjbVar;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
