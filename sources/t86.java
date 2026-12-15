// default package

import android.view.Window;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class t86 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public boolean c;
    public final Object d;

    public t86(LaunchActivity launchActivity, boolean z) {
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
                        String str = LaunchActivity.D1;
                        int i2 = launchActivity.C1 + (z ? 1 : -1);
                        launchActivity.C1 = i2;
                        s86 s86Var = launchActivity.v0;
                        if (s86Var != null) {
                            s86Var.setVisibility(i2 <= 0 ? 0 : 8);
                        }
                        launchActivity.getWindow();
                        break;
                    }
                }
                break;
            default:
                if (this.b != z && !this.c) {
                    this.b = z;
                    knc kncVar = (knc) obj;
                    if (z) {
                        i = kncVar.b + 1;
                        kncVar.b = i;
                    } else {
                        i = kncVar.b - 1;
                        kncVar.b = i;
                    }
                    boolean z2 = i > 0;
                    if (kncVar.a != z2) {
                        kncVar.a = z2;
                        Window window = (Window) ((WeakReference) ((d3c) kncVar.c).b).get();
                        if (window != null) {
                            window.getDecorView().setVisibility(z2 ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public t86(knc kncVar) {
        this.d = kncVar;
    }
}
