// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class jeb {
    public float b;
    public dia d;
    public ImageReceiver e;
    public eb8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static heb b(eia eiaVar) {
        if (eiaVar == null) {
            return null;
        }
        wf0 imageView = eiaVar.getImageView();
        heb hebVar = new heb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float f = i;
        float f2 = iArr[1];
        float width = imageView.getWidth() + i;
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = hebVar.c;
        rectF.set(f, f2, width, height);
        hebVar.d = new dia(imageView.getContext(), null, false, R.drawable.large_repost_story, eiaVar.H);
        hebVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return hebVar;
    }

    public static ieb c(ii3 ii3Var) {
        if (ii3Var == null) {
            return null;
        }
        ImageReceiver imageReceiver = ii3Var.r;
        if (ii3Var.getRootView() == null) {
            return null;
        }
        float f = imageReceiver.Q0;
        ieb iebVar = new ieb(ii3Var, f / 2.0f);
        float[] fArr = new float[2];
        ii3Var.getRootView().getLocationOnScreen(new int[2]);
        pm.t1(ii3Var, (ViewGroup) ii3Var.getRootView(), fArr);
        float f2 = r5[0] + fArr[0] + imageReceiver.O0;
        float f3 = r5[1] + fArr[1] + imageReceiver.P0;
        RectF rectF = iebVar.c;
        rectF.set(f2, f3, f2 + f, f + f3);
        iebVar.e = imageReceiver;
        iebVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return iebVar;
    }

    public static heb d(efb efbVar) {
        xb8 currentPeerView;
        eb8 eb8Var;
        if (efbVar == null) {
            return null;
        }
        heb hebVar = new heb(efbVar, (byte) 1);
        veb vebVar = efbVar.r0;
        if (vebVar == null || (currentPeerView = vebVar.getCurrentPeerView()) == null || (eb8Var = currentPeerView.G0) == null) {
            return null;
        }
        teb tebVar = efbVar.s;
        float x = tebVar == null ? 0.0f : tebVar.getX();
        teb tebVar2 = efbVar.s;
        float y = tebVar2 != null ? tebVar2.getY() : 0.0f;
        hebVar.c.set(eb8Var.getX() + currentPeerView.getX() + efbVar.b0 + x + efbVar.w.getLeft(), eb8Var.getY() + currentPeerView.getY() + efbVar.a0 + y + efbVar.w.getTop(), (((x + efbVar.b0) + efbVar.w.getRight()) - (efbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - eb8Var.getRight()), (((y + efbVar.a0) + efbVar.w.getBottom()) - (efbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - eb8Var.getBottom()));
        hebVar.a = true;
        hebVar.b = pm.M(8.0f);
        xb8 x2 = efbVar.x();
        if (x2 != null) {
            hebVar.f = x2.G0;
        }
        return hebVar;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
