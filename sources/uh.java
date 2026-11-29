// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ei5 b;

    public /* synthetic */ uh(ei5 ei5Var, byte b) {
        this.a = b;
        this.b = ei5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ei5 ei5Var = this.b;
        switch (b) {
            case 0:
                hm.B2(ei5Var);
                break;
            case 1:
                hm.B2(ei5Var);
                break;
            case 2:
                hm.B2(ei5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.W0;
                hm.B2(ei5Var);
                break;
            case 4:
            case 7:
                ei5Var.f(true);
                break;
            case 5:
                ei5Var.z();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                hm.B2(ei5Var);
                break;
            case 8:
                hm.B2(ei5Var);
                break;
            case 9:
                hm.B2(ei5Var);
                break;
            default:
                hm.B2(ei5Var);
                break;
        }
    }
}
