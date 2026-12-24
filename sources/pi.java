// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ws5 b;

    public /* synthetic */ pi(ws5 ws5Var, byte b) {
        this.a = b;
        this.b = ws5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ws5 ws5Var = this.b;
        switch (b) {
            case 0:
                cn.F2(ws5Var);
                break;
            case 1:
                cn.F2(ws5Var);
                break;
            case 2:
                cn.F2(ws5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.Z0;
                cn.F2(ws5Var);
                break;
            case 4:
            case 7:
                ws5Var.f(true);
                break;
            case 5:
                ws5Var.B();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.i9;
                cn.F2(ws5Var);
                break;
            case 8:
                cn.F2(ws5Var);
                break;
            case 9:
                cn.F2(ws5Var);
                break;
            default:
                cn.F2(ws5Var);
                break;
        }
    }
}
