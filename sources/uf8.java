// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class uf8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ uf8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.j9 = false;
                photoViewer.I0();
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.m9;
                photoViewer.H1.b(photoViewer.M2, photoViewer.N2, photoViewer.O2, photoViewer.S2, photoViewer.U2, photoViewer.R2, photoViewer.A1(true), photoViewer.A1(true), photoViewer.P2, photoViewer.Q2, 0.0f, 0.0f, photoViewer.T2);
                photoViewer.p2(0);
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.m9;
                photoViewer.A(false, false);
                s12 s12Var = photoViewer.e2;
                if (s12Var != null) {
                    s12Var.V(true);
                }
                e eVar = photoViewer.o4;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.m9;
                photoViewer.A7 = null;
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.m9;
                photoViewer.A(true, false);
                break;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.m9;
                photoViewer.P2();
                break;
            default:
                Drawable[] drawableArr7 = PhotoViewer.m9;
                photoViewer.G2();
                break;
        }
    }
}
