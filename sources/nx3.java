// default package

import android.app.Activity;
import android.content.Context;
import android.view.OrientationEventListener;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nx3 extends OrientationEventListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nx3(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i) {
        Activity activity;
        rj8 rj8Var;
        Activity activity2;
        byte b;
        byte b2 = this.a;
        Object obj = this.b;
        switch (b2) {
            case 0:
                tx3 tx3Var = (tx3) obj;
                g7d g7dVar = tx3Var.i1;
                if (tx3Var.v1 != null && g7dVar.getVisibility() == 0 && (activity = tx3Var.o1) != null && g7dVar.U && tx3Var.C1) {
                    if (i >= 240 && i <= 300) {
                        tx3Var.D1 = true;
                        break;
                    } else if (tx3Var.D1 && i > 0) {
                        if (i >= 330 || i <= 30) {
                            activity.setRequestedOrientation(tx3Var.B1);
                            tx3Var.C1 = false;
                            tx3Var.D1 = false;
                            break;
                        }
                    }
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                if (photoViewer.W3 != null && (rj8Var = photoViewer.z2) != null && rj8Var.getVisibility() == 0 && (activity2 = photoViewer.E) != null && (b = photoViewer.Y3) != 0) {
                    if (b != 1) {
                        if (i > 0 && (i >= 330 || i <= 30)) {
                            photoViewer.Z3 = true;
                            break;
                        } else if (photoViewer.Z3 && i >= 240 && i <= 300) {
                            activity2.setRequestedOrientation(photoViewer.X3);
                            photoViewer.Y3 = (byte) 0;
                            photoViewer.Z3 = false;
                            break;
                        }
                    } else if (i >= 240 && i <= 300) {
                        photoViewer.Z3 = true;
                        break;
                    } else if (photoViewer.Z3 && i > 0) {
                        if (i >= 330 || i <= 30) {
                            activity2.setRequestedOrientation(photoViewer.X3);
                            photoViewer.Y3 = (byte) 0;
                            photoViewer.Z3 = false;
                            break;
                        }
                    }
                }
                break;
        }
    }
}
