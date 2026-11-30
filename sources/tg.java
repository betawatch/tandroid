// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jh5 b;

    public /* synthetic */ tg(jh5 jh5Var, byte b) {
        this.a = b;
        this.b = jh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jh5 jh5Var = this.b;
        switch (b) {
            case 0:
                gl.C2(jh5Var);
                break;
            case 1:
                gl.C2(jh5Var);
                break;
            case 2:
                gl.C2(jh5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.W0;
                gl.C2(jh5Var);
                break;
            case 4:
            case 7:
                jh5Var.f(true);
                break;
            case 5:
                jh5Var.z();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.d9;
                gl.C2(jh5Var);
                break;
            case 8:
                gl.C2(jh5Var);
                break;
            case 9:
                gl.C2(jh5Var);
                break;
            default:
                gl.C2(jh5Var);
                break;
        }
    }
}
