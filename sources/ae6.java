// default package

import android.view.Window;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ae6 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public boolean c;
    public final Object d;

    public ae6(LaunchActivity launchActivity, boolean z) {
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
                        String str = LaunchActivity.G1;
                        int i2 = launchActivity.F1 + (z ? 1 : -1);
                        launchActivity.F1 = i2;
                        la6 la6Var = launchActivity.y0;
                        if (la6Var != null) {
                            la6Var.setVisibility(i2 <= 0 ? 0 : 8);
                        }
                        launchActivity.getWindow();
                        break;
                    }
                }
                break;
            default:
                if (this.b != z && !this.c) {
                    this.b = z;
                    lwc lwcVar = (lwc) obj;
                    if (z) {
                        i = lwcVar.b + 1;
                        lwcVar.b = i;
                    } else {
                        i = lwcVar.b - 1;
                        lwcVar.b = i;
                    }
                    boolean z2 = i > 0;
                    if (lwcVar.a != z2) {
                        lwcVar.a = z2;
                        Window window = (Window) ((WeakReference) ((emd) lwcVar.c).b).get();
                        if (window != null) {
                            window.getDecorView().setVisibility(z2 ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public ae6(lwc lwcVar) {
        this.d = lwcVar;
    }
}
