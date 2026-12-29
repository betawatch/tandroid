// default package

import android.view.Window;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d96 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public boolean c;
    public final Object d;

    public d96(LaunchActivity launchActivity, boolean z) {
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
                        tx5 tx5Var = launchActivity.y0;
                        if (tx5Var != null) {
                            tx5Var.setVisibility(i2 <= 0 ? 0 : 8);
                        }
                        launchActivity.getWindow();
                        break;
                    }
                }
                break;
            default:
                if (this.b != z && !this.c) {
                    this.b = z;
                    hcf hcfVar = (hcf) obj;
                    if (z) {
                        i = hcfVar.b + 1;
                        hcfVar.b = i;
                    } else {
                        i = hcfVar.b - 1;
                        hcfVar.b = i;
                    }
                    boolean z2 = i > 0;
                    if (hcfVar.a != z2) {
                        hcfVar.a = z2;
                        Window window = (Window) ((WeakReference) ((nhf) hcfVar.c).b).get();
                        if (window != null) {
                            window.getDecorView().setVisibility(z2 ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public d96(hcf hcfVar) {
        this.d = hcfVar;
    }
}
