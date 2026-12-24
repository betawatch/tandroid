// default package

import android.view.Window;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jf6 {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public boolean c;
    public final Object d;

    public jf6(LaunchActivity launchActivity, boolean z) {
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
                        String str = LaunchActivity.J1;
                        int i2 = launchActivity.I1 + (z ? 1 : -1);
                        launchActivity.I1 = i2;
                        if6 if6Var = launchActivity.y0;
                        if (if6Var != null) {
                            if6Var.setVisibility(i2 <= 0 ? 0 : 8);
                        }
                        launchActivity.getWindow();
                        break;
                    }
                }
                break;
            default:
                if (this.b != z && !this.c) {
                    this.b = z;
                    xyc xycVar = (xyc) obj;
                    if (z) {
                        i = xycVar.b + 1;
                        xycVar.b = i;
                    } else {
                        i = xycVar.b - 1;
                        xycVar.b = i;
                    }
                    boolean z2 = i > 0;
                    if (xycVar.a != z2) {
                        xycVar.a = z2;
                        Window window = (Window) ((WeakReference) ((red) xycVar.c).b).get();
                        if (window != null) {
                            window.getDecorView().setVisibility(z2 ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public jf6(xyc xycVar) {
        this.d = xycVar;
    }
}
