// default package

import android.view.Window;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class u86 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public boolean c;
    public final Object d;

    public u86(LaunchActivity launchActivity, boolean z) {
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
                        t86 t86Var = launchActivity.v0;
                        if (t86Var != null) {
                            t86Var.setVisibility(i2 <= 0 ? 0 : 8);
                        }
                        launchActivity.getWindow();
                        break;
                    }
                }
                break;
            default:
                if (this.b != z && !this.c) {
                    this.b = z;
                    mnc mncVar = (mnc) obj;
                    if (z) {
                        i = mncVar.b + 1;
                        mncVar.b = i;
                    } else {
                        i = mncVar.b - 1;
                        mncVar.b = i;
                    }
                    boolean z2 = i > 0;
                    if (mncVar.a != z2) {
                        mncVar.a = z2;
                        Window window = (Window) ((WeakReference) ((f3c) mncVar.c).b).get();
                        if (window != null) {
                            window.getDecorView().setVisibility(z2 ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public u86(mnc mncVar) {
        this.d = mncVar;
    }
}
