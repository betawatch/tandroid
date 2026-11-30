// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i20 b;
    public final /* synthetic */ jw5 c;

    public /* synthetic */ c10(i20 i20Var, jw5 jw5Var, byte b) {
        this.a = b;
        this.b = i20Var;
        this.c = jw5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jw5 jw5Var = this.c;
        i20 i20Var = this.b;
        switch (b) {
            case 0:
                jw5Var.v();
                i20Var.K0(1);
                break;
            case 1:
                jw5Var.v();
                i20Var.K0(2);
                break;
            case 2:
                jw5Var.v();
                i20Var.K0(4);
                break;
            case 3:
                jw5Var.v();
                i20Var.K0(7);
                break;
            default:
                i20Var.P0(true);
                ls2.u(null, 2131753897, new e31((FrameLayout) i20Var.b, i20Var.J0), R.raw.saved_messages, 36);
                jw5Var.v();
                break;
        }
    }
}
