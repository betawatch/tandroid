// default package

import android.view.Window;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class c66 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public boolean c;
    public final Object d;

    public c66(LaunchActivity launchActivity, boolean z) {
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
                        String str = LaunchActivity.C1;
                        int i2 = launchActivity.B1 + (z ? 1 : -1);
                        launchActivity.B1 = i2;
                        b66 b66Var = launchActivity.v0;
                        if (b66Var != null) {
                            b66Var.setVisibility(i2 <= 0 ? 0 : 8);
                        }
                        launchActivity.getWindow();
                        break;
                    }
                }
                break;
            default:
                if (this.b != z && !this.c) {
                    this.b = z;
                    djc djcVar = (djc) obj;
                    if (z) {
                        i = djcVar.b + 1;
                        djcVar.b = i;
                    } else {
                        i = djcVar.b - 1;
                        djcVar.b = i;
                    }
                    boolean z2 = i > 0;
                    if (djcVar.a != z2) {
                        djcVar.a = z2;
                        Window window = (Window) ((WeakReference) ((dzb) djcVar.c).b).get();
                        if (window != null) {
                            window.getDecorView().setVisibility(z2 ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public c66(djc djcVar) {
        this.d = djcVar;
    }
}
