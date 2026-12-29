// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class e30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j40 b;
    public final /* synthetic */ h16 c;

    public /* synthetic */ e30(j40 j40Var, h16 h16Var, byte b) {
        this.a = b;
        this.b = j40Var;
        this.c = h16Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h16 h16Var = this.c;
        j40 j40Var = this.b;
        switch (b) {
            case 0:
                h16Var.v();
                j40Var.F0(1);
                break;
            case 1:
                h16Var.v();
                j40Var.F0(2);
                break;
            case 2:
                h16Var.v();
                j40Var.F0(4);
                break;
            case 3:
                h16Var.v();
                j40Var.F0(7);
                break;
            default:
                j40Var.K0(true);
                eu2.v(null, 2131753866, new v41((FrameLayout) j40Var.b, j40Var.K0), R.raw.saved_messages, 36);
                h16Var.v();
                break;
        }
    }
}
