// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nw3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ pw3 c;

    public nw3(pw3 pw3Var, int i, int i2) {
        this.c = pw3Var;
        this.a = i;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nb2 nb2Var;
        ku1 ku1Var;
        pw3 pw3Var = this.c;
        a89 a89Var = pw3Var.L;
        if (pw3Var.n) {
            int i = 0;
            while (true) {
                if (i >= a89Var.getChildCount()) {
                    nb2Var = null;
                    break;
                }
                View childAt = a89Var.getChildAt(i);
                if (childAt instanceof nb2) {
                    nb2Var = (nb2) childAt;
                    String d2 = nb2Var.getMessageObject().d2();
                    if (d2 == null) {
                        d2 = nb2Var.getMessageObject().k.message;
                    }
                    if (nb2Var.getPhotoImage().D() && d2 != null && nb2Var.getMessageObject().j1() == this.a) {
                        break;
                    }
                }
                i++;
            }
            if (nb2Var == null || (ku1Var = pw3Var.a) == null) {
                return;
            }
            ku1Var.tb(nb2Var);
            String d22 = nb2Var.getMessageObject().d2();
            if (!cy3.a(d22) && !"🍑".equals(d22) && !"⚰".equals(d22) && !nb2Var.getMessageObject().j4() && !nb2Var.getMessageObject().R2()) {
                try {
                    nb2Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            pw3Var.n(nb2Var, this.b, false, true);
        }
    }
}
