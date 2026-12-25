// default package

import android.view.Window;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gf6 {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public boolean c;
    public final Object d;

    public gf6(LaunchActivity launchActivity, boolean z) {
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
                        ff6 ff6Var = launchActivity.y0;
                        if (ff6Var != null) {
                            ff6Var.setVisibility(i2 <= 0 ? 0 : 8);
                        }
                        launchActivity.getWindow();
                        break;
                    }
                }
                break;
            default:
                if (this.b != z && !this.c) {
                    this.b = z;
                    pxc pxcVar = (pxc) obj;
                    if (z) {
                        i = pxcVar.b + 1;
                        pxcVar.b = i;
                    } else {
                        i = pxcVar.b - 1;
                        pxcVar.b = i;
                    }
                    boolean z2 = i > 0;
                    if (pxcVar.a != z2) {
                        pxcVar.a = z2;
                        Window window = (Window) ((WeakReference) ((bfd) pxcVar.c).b).get();
                        if (window != null) {
                            window.getDecorView().setVisibility(z2 ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public gf6(pxc pxcVar) {
        this.d = pxcVar;
    }
}
