// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wj5 b;

    public /* synthetic */ pi(wj5 wj5Var, byte b) {
        this.a = b;
        this.b = wj5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wj5 wj5Var = this.b;
        switch (b) {
            case 0:
                pm.F2(wj5Var);
                break;
            case 1:
                pm.F2(wj5Var);
                break;
            case 2:
                pm.F2(wj5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.Z0;
                pm.F2(wj5Var);
                break;
            case 4:
            case 7:
                wj5Var.f(true);
                break;
            case 5:
                wj5Var.B();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.m9;
                pm.F2(wj5Var);
                break;
            case 8:
                pm.F2(wj5Var);
                break;
            case 9:
                pm.F2(wj5Var);
                break;
            default:
                pm.F2(wj5Var);
                break;
        }
    }
}
