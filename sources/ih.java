// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ih implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uk5 b;

    public /* synthetic */ ih(uk5 uk5Var, byte b) {
        this.a = b;
        this.b = uk5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uk5 uk5Var = this.b;
        switch (b) {
            case 0:
                ul.D2(uk5Var);
                break;
            case 1:
                ul.D2(uk5Var);
                break;
            case 2:
                ul.D2(uk5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.W0;
                ul.D2(uk5Var);
                break;
            case 4:
            case 7:
                uk5Var.f(true);
                break;
            case 5:
                uk5Var.z();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                ul.D2(uk5Var);
                break;
            case 8:
                ul.D2(uk5Var);
                break;
            case 9:
                ul.D2(uk5Var);
                break;
            default:
                ul.D2(uk5Var);
                break;
        }
    }
}
