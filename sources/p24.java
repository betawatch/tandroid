// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p24 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ s24 c;

    public p24(s24 s24Var, int i, int i2) {
        this.c = s24Var;
        this.a = i;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vf2 vf2Var;
        qx1 qx1Var;
        s24 s24Var = this.c;
        ot1 ot1Var = s24Var.L;
        if (s24Var.n) {
            int i = 0;
            while (true) {
                if (i >= ot1Var.getChildCount()) {
                    vf2Var = null;
                    break;
                }
                View childAt = ot1Var.getChildAt(i);
                if (childAt instanceof vf2) {
                    vf2Var = (vf2) childAt;
                    String c2 = vf2Var.getMessageObject().c2();
                    if (c2 == null) {
                        c2 = vf2Var.getMessageObject().k.message;
                    }
                    if (vf2Var.getPhotoImage().D() && c2 != null && vf2Var.getMessageObject().i1() == this.a) {
                        break;
                    }
                }
                i++;
            }
            if (vf2Var == null || (qx1Var = s24Var.a) == null) {
                return;
            }
            qx1Var.tb(vf2Var);
            String c22 = vf2Var.getMessageObject().c2();
            if (!h44.a(c22) && !"🍑".equals(c22) && !"⚰".equals(c22) && !vf2Var.getMessageObject().h4() && !vf2Var.getMessageObject().P2()) {
                try {
                    vf2Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            s24Var.n(vf2Var, this.b, false, true);
        }
    }
}
