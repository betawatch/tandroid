// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s45 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c55 b;

    public /* synthetic */ s45(c55 c55Var, byte b) {
        this.a = b;
        this.b = c55Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c55 c55Var = this.b;
        switch (b) {
            case 0:
                c55Var.p1 = false;
                break;
            default:
                Object obj = c55.Q1;
                if (!c55Var.L && c55Var.L1 > 0) {
                    ValueAnimator valueAnimator = c55Var.P1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    c55Var.P1 = ofFloat;
                    ofFloat.addUpdateListener(new y84((Object) c55Var, c55Var.L1, (Object) new int[1], (byte) 1));
                    c55Var.P1.setDuration(250L);
                    c55Var.P1.setInterpolator(kb.w);
                    c55Var.P1.start();
                    break;
                }
                break;
        }
    }
}
