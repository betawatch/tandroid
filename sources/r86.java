// default package

import android.view.Window;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class r86 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public boolean c;
    public final Object d;

    public r86(LaunchActivity launchActivity, boolean z) {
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
                        q86 q86Var = launchActivity.v0;
                        if (q86Var != null) {
                            q86Var.setVisibility(i2 <= 0 ? 0 : 8);
                        }
                        launchActivity.getWindow();
                        break;
                    }
                }
                break;
            default:
                if (this.b != z && !this.c) {
                    this.b = z;
                    dnc dncVar = (dnc) obj;
                    if (z) {
                        i = dncVar.b + 1;
                        dncVar.b = i;
                    } else {
                        i = dncVar.b - 1;
                        dncVar.b = i;
                    }
                    boolean z2 = i > 0;
                    if (dncVar.a != z2) {
                        dncVar.a = z2;
                        Window window = (Window) ((WeakReference) ((v2c) dncVar.c).b).get();
                        if (window != null) {
                            window.getDecorView().setVisibility(z2 ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public r86(dnc dncVar) {
        this.d = dncVar;
    }
}
