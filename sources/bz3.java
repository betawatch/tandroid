// default package

import android.app.Activity;
import android.content.Context;
import android.view.OrientationEventListener;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bz3 extends OrientationEventListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bz3(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i) {
        Activity activity;
        fm8 fm8Var;
        Activity activity2;
        byte b;
        byte b2 = this.a;
        Object obj = this.b;
        switch (b2) {
            case 0:
                hz3 hz3Var = (hz3) obj;
                vzf vzfVar = hz3Var.l1;
                if (hz3Var.y1 != null && vzfVar.getVisibility() == 0 && (activity = hz3Var.r1) != null && vzfVar.a0 && hz3Var.F1) {
                    if (i >= 240 && i <= 300) {
                        hz3Var.G1 = true;
                        break;
                    } else if (hz3Var.G1 && i > 0) {
                        if (i >= 330 || i <= 30) {
                            activity.setRequestedOrientation(hz3Var.E1);
                            hz3Var.F1 = false;
                            hz3Var.G1 = false;
                            break;
                        }
                    }
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                if (photoViewer.Z3 != null && (fm8Var = photoViewer.C2) != null && fm8Var.getVisibility() == 0 && (activity2 = photoViewer.H) != null && (b = photoViewer.b4) != 0) {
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
