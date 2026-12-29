// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an5 b;

    public /* synthetic */ ni(an5 an5Var, byte b) {
        this.a = b;
        this.b = an5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        an5 an5Var = this.b;
        switch (b) {
            case 0:
                nm.F2(an5Var);
                break;
            case 1:
                nm.F2(an5Var);
                break;
            case 2:
                nm.F2(an5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.Z0;
                nm.F2(an5Var);
                break;
            case 4:
            case 7:
                an5Var.f(true);
                break;
            case 5:
                an5Var.B();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.m9;
                nm.F2(an5Var);
                break;
            case 8:
                nm.F2(an5Var);
                break;
            case 9:
                nm.F2(an5Var);
                break;
            default:
                nm.F2(an5Var);
                break;
        }
    }
}
