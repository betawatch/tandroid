// default package

import android.view.Window;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bf6 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public boolean c;
    public final Object d;

    public bf6(LaunchActivity launchActivity, boolean z) {
        this.d = new WeakReference(launchActivity);
    }

    public final void a() {
        switch (this.a) {
            case 0:
                b(false);
                this.c = true;
                break;
            default:
                b(false);
                this.c = true;
                break;
        }
    }

    public final void b(boolean z) {
        int i;
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                if (this.b != z && !this.c) {
                    this.b = z;
                    LaunchActivity launchActivity = (LaunchActivity) ((WeakReference) obj).get();
                    if (launchActivity != null) {
                        String str = LaunchActivity.I1;
                        int i2 = launchActivity.H1 + (z ? 1 : -1);
                        launchActivity.H1 = i2;
                        af6 af6Var = launchActivity.y0;
                        if (af6Var != null) {
                            af6Var.setVisibility(i2 <= 0 ? 0 : 8);
                        }
                        launchActivity.getWindow();
                        break;
                    }
                }
                break;
            default:
                if (this.b != z && !this.c) {
                    this.b = z;
                    die dieVar = (die) obj;
                    if (z) {
                        i = dieVar.b + 1;
                        dieVar.b = i;
                    } else {
                        i = dieVar.b - 1;
                        dieVar.b = i;
                    }
                    boolean z2 = i > 0;
                    if (dieVar.a != z2) {
                        dieVar.a = z2;
                        Window window = (Window) ((WeakReference) ((xxe) dieVar.c).b).get();
                        if (window != null) {
                            window.getDecorView().setVisibility(z2 ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public bf6(die dieVar) {
        this.d = dieVar;
    }
}
