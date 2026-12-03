// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m28 b;
    public final /* synthetic */ hia c;

    public /* synthetic */ i28(m28 m28Var, hia hiaVar, byte b) {
        this.a = b;
        this.b = m28Var;
        this.c = hiaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hia hiaVar = this.c;
        m28 m28Var = this.b;
        switch (b) {
            case 0:
                m28Var.c = hiaVar;
                RectF rectF = m28Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    m28Var.h = rectF;
                }
                m28Var.c.a(rectF);
                yt8 yt8Var = m28Var.a;
                if (yt8Var != null) {
                    yt8Var.Z();
                    break;
                }
                break;
            default:
                if (hiaVar != null && m28Var.q == 0) {
                    m28Var.q = wsb.b(m28Var.g);
                }
                byte b2 = 0;
                if (m28Var.H == (hiaVar != null)) {
                    if (hiaVar != m28Var.d) {
                        m28Var.d = hiaVar;
                        yt8 yt8Var2 = m28Var.a;
                        if (yt8Var2 != null) {
                            yt8Var2.Z();
                            break;
                        }
                    }
                } else {
                    m28Var.H = hiaVar != null;
                    ValueAnimator valueAnimator = m28Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        m28Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(m28Var.I, m28Var.H ? 1.0f : 0.0f);
                    m28Var.K = ofFloat;
                    ofFloat.addUpdateListener(new h28(m28Var, b2));
                    m28Var.K.addListener(new l28(m28Var, b2));
                    m28Var.K.setInterpolator(k63.h);
                    m28Var.K.start();
                    m28Var.d = hiaVar;
                    yt8 yt8Var3 = m28Var.a;
                    if (yt8Var3 != null) {
                        yt8Var3.Z();
                    }
                    if (m28Var.H) {
                        wx0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
