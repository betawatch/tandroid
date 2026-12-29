// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up4 b;

    public /* synthetic */ sp4(up4 up4Var, byte b) {
        this.a = b;
        this.b = up4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        up4 up4Var = this.b;
        switch (b) {
            case 0:
                View view = up4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    tp4 tp4Var = up4Var.s;
                    tp4Var.getClass();
                    System.currentTimeMillis();
                    tp4Var.c = false;
                    up4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = up4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    tp4 tp4Var2 = up4Var.s;
                    tp4Var2.b = false;
                    tp4Var2.a();
                    break;
                }
                break;
        }
    }
}
