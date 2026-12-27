// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.window.OnBackInvokedCallback;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class tq implements OnBackInvokedCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tq(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void onBackInvoked() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ar) obj).r();
                break;
            case 1:
                ((u05) obj).invoke();
                break;
            case 2:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                Activity activity = photoViewer.H;
                if (!(activity instanceof LaunchActivity)) {
                    if (photoViewer.W0()) {
                        photoViewer.B(true, false);
                        break;
                    }
                } else {
                    ((LaunchActivity) activity).onBackPressed();
                    break;
                }
                break;
            case 3:
                ((lvb) obj).L();
                break;
            case 4:
                ewb ewbVar = (ewb) obj;
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity == null) {
                    ewbVar.p();
                    break;
                } else {
                    launchActivity.onBackPressed();
                    break;
                }
            case 5:
                ((Runnable) obj).run();
                break;
            default:
                ((jqe) obj).run();
                break;
        }
    }
}
