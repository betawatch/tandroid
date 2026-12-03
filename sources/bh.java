// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fk5 b;

    public /* synthetic */ bh(fk5 fk5Var, byte b) {
        this.a = b;
        this.b = fk5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fk5 fk5Var = this.b;
        switch (b) {
            case 0:
                ol.C2(fk5Var);
                break;
            case 1:
                ol.C2(fk5Var);
                break;
            case 2:
                ol.C2(fk5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.W0;
                ol.C2(fk5Var);
                break;
            case 4:
            case 7:
                fk5Var.f(true);
                break;
            case 5:
                fk5Var.z();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                ol.C2(fk5Var);
                break;
            case 8:
                ol.C2(fk5Var);
                break;
            case 9:
                ol.C2(fk5Var);
                break;
            default:
                ol.C2(fk5Var);
                break;
        }
    }
}
