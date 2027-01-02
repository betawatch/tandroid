// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yh5 b;

    public /* synthetic */ qi(yh5 yh5Var, byte b) {
        this.a = b;
        this.b = yh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yh5 yh5Var = this.b;
        switch (b) {
            case 0:
                pm.F2(yh5Var);
                break;
            case 1:
                pm.F2(yh5Var);
                break;
            case 2:
                pm.F2(yh5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.Z0;
                pm.F2(yh5Var);
                break;
            case 4:
            case 7:
                yh5Var.f(true);
                break;
            case 5:
                yh5Var.B();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.m9;
                pm.F2(yh5Var);
                break;
            case 8:
                pm.F2(yh5Var);
                break;
            case 9:
                pm.F2(yh5Var);
                break;
            default:
                pm.F2(yh5Var);
                break;
        }
    }
}
