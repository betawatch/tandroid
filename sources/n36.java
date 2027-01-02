// default package

import android.view.Window;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class n36 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public boolean c;
    public final Object d;

    public n36(LaunchActivity launchActivity, boolean z) {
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
                        ks5 ks5Var = launchActivity.y0;
                        if (ks5Var != null) {
                            ks5Var.setVisibility(i2 <= 0 ? 0 : 8);
                        }
                        launchActivity.getWindow();
                        break;
                    }
                }
                break;
            default:
                if (this.b != z && !this.c) {
                    this.b = z;
                    kkf kkfVar = (kkf) obj;
                    if (z) {
                        i = kkfVar.b + 1;
                        kkfVar.b = i;
                    } else {
                        i = kkfVar.b - 1;
                        kkfVar.b = i;
                    }
                    boolean z2 = i > 0;
                    if (kkfVar.a != z2) {
                        kkfVar.a = z2;
                        Window window = (Window) ((WeakReference) ((epf) kkfVar.c).b).get();
                        if (window != null) {
                            window.getDecorView().setVisibility(z2 ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public n36(kkf kkfVar) {
        this.d = kkfVar;
    }
}
