// default package

import android.app.Activity;
import android.content.Context;
import android.view.OrientationEventListener;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class b24 extends OrientationEventListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b24(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i) {
        Activity activity;
        xs8 xs8Var;
        Activity activity2;
        byte b;
        byte b2 = this.a;
        Object obj = this.b;
        switch (b2) {
            case 0:
                i24 i24Var = (i24) obj;
                p5f p5fVar = i24Var.l1;
                if (i24Var.y1 != null && p5fVar.getVisibility() == 0 && (activity = i24Var.r1) != null && p5fVar.a0 && i24Var.F1) {
                    if (i >= 240 && i <= 300) {
                        i24Var.G1 = true;
                        break;
                    } else if (i24Var.G1 && i > 0) {
                        if (i >= 330 || i <= 30) {
                            activity.setRequestedOrientation(i24Var.E1);
                            i24Var.F1 = false;
                            i24Var.G1 = false;
                            break;
                        }
                    }
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                if (photoViewer.Z3 != null && (xs8Var = photoViewer.C2) != null && xs8Var.getVisibility() == 0 && (activity2 = photoViewer.H) != null && (b = photoViewer.b4) != 0) {
                    if (b != 1) {
                        if (i > 0 && (i >= 330 || i <= 30)) {
                            photoViewer.c4 = true;
                            break;
                        } else if (photoViewer.c4 && i >= 240 && i <= 300) {
                            activity2.setRequestedOrientation(photoViewer.a4);
                            photoViewer.b4 = (byte) 0;
                            photoViewer.c4 = false;
                            break;
                        }
                    } else if (i >= 240 && i <= 300) {
                        photoViewer.c4 = true;
                        break;
                    } else if (photoViewer.c4 && i > 0) {
                        if (i >= 330 || i <= 30) {
                            activity2.setRequestedOrientation(photoViewer.a4);
                            photoViewer.b4 = (byte) 0;
                            photoViewer.c4 = false;
                            break;
                        }
                    }
                }
                break;
        }
    }
}
