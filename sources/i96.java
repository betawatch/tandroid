// default package

import android.view.Window;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class i96 {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public boolean c;
    public final Object d;

    public i96(LaunchActivity launchActivity, boolean z) {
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
                        kd kdVar = launchActivity.v0;
                        if (kdVar != null) {
                            kdVar.setVisibility(i2 <= 0 ? 0 : 8);
                        }
                        launchActivity.getWindow();
                        break;
                    }
                }
                break;
            default:
                if (this.b != z && !this.c) {
                    this.b = z;
                    pqc pqcVar = (pqc) obj;
                    if (z) {
                        i = pqcVar.b + 1;
                        pqcVar.b = i;
                    } else {
                        i = pqcVar.b - 1;
                        pqcVar.b = i;
                    }
                    boolean z2 = i > 0;
                    if (pqcVar.a != z2) {
                        pqcVar.a = z2;
                        Window window = (Window) ((WeakReference) ((oed) pqcVar.c).b).get();
                        if (window != null) {
                            window.getDecorView().setVisibility(z2 ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public i96(pqc pqcVar) {
        this.d = pqcVar;
    }
}
