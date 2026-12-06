// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public abstract class fjb {
    public float b;
    public sla d;
    public ImageReceiver e;
    public kc8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static djb b(tla tlaVar) {
        if (tlaVar == null) {
            return null;
        }
        gf0 imageView = tlaVar.getImageView();
        djb djbVar = new djb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float f = i;
        float f2 = iArr[1];
        float width = imageView.getWidth() + i;
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = djbVar.c;
        rectF.set(f, f2, width, height);
        djbVar.d = new sla(imageView.getContext(), null, false, R.drawable.large_repost_story, tlaVar.E);
        djbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return djbVar;
    }

    public static ejb c(si3 si3Var) {
        if (si3Var == null) {
            return null;
        }
        ImageReceiver imageReceiver = si3Var.r;
        if (si3Var.getRootView() == null) {
            return null;
        }
        float f = imageReceiver.N0;
        ejb ejbVar = new ejb(si3Var, f / 2.0f);
        float[] fArr = new float[2];
        si3Var.getRootView().getLocationOnScreen(new int[2]);
        ul.r1(si3Var, (ViewGroup) si3Var.getRootView(), fArr);
        float f2 = r5[0] + fArr[0] + imageReceiver.L0;
        float f3 = r5[1] + fArr[1] + imageReceiver.M0;
        RectF rectF = ejbVar.c;
        rectF.set(f2, f3, f2 + f, f + f3);
        ejbVar.e = imageReceiver;
        ejbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return ejbVar;
    }

    public static djb d(dkb dkbVar) {
        dd8 currentPeerView;
        kc8 kc8Var;
        if (dkbVar == null) {
            return null;
        }
        djb djbVar = new djb(dkbVar, (byte) 1);
        tjb tjbVar = dkbVar.o0;
        if (tjbVar == null || (currentPeerView = tjbVar.getCurrentPeerView()) == null || (kc8Var = currentPeerView.C0) == null) {
            return null;
        }
        rjb rjbVar = dkbVar.s;
        float x = rjbVar == null ? 0.0f : rjbVar.getX();
        rjb rjbVar2 = dkbVar.s;
        float y = rjbVar2 != null ? rjbVar2.getY() : 0.0f;
        djbVar.c.set(kc8Var.getX() + currentPeerView.getX() + dkbVar.Y + x + dkbVar.w.getLeft(), kc8Var.getY() + currentPeerView.getY() + dkbVar.X + y + dkbVar.w.getTop(), (((x + dkbVar.Y) + dkbVar.w.getRight()) - (dkbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - kc8Var.getRight()), (((y + dkbVar.X) + dkbVar.w.getBottom()) - (dkbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - kc8Var.getBottom()));
        djbVar.a = true;
        djbVar.b = ul.M(8.0f);
        dd8 w = dkbVar.w();
        if (w != null) {
            djbVar.f = w.C0;
        }
        return djbVar;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
