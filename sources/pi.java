// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ss5 b;

    public /* synthetic */ pi(ss5 ss5Var, byte b) {
        this.a = b;
        this.b = ss5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ss5 ss5Var = this.b;
        switch (b) {
            case 0:
                cn.F2(ss5Var);
                break;
            case 1:
                cn.F2(ss5Var);
                break;
            case 2:
                cn.F2(ss5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.Z0;
                cn.F2(ss5Var);
                break;
            case 4:
            case 7:
                ss5Var.f(true);
                break;
            case 5:
                ss5Var.B();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.i9;
                cn.F2(ss5Var);
                break;
            case 8:
                cn.F2(ss5Var);
                break;
            case 9:
                cn.F2(ss5Var);
                break;
            default:
                cn.F2(ss5Var);
                break;
        }
    }
}
