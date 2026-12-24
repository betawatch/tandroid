// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ed1 b;

    public /* synthetic */ bd1(ed1 ed1Var, byte b) {
        this.a = b;
        this.b = ed1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ed1 ed1Var = this.b;
        switch (b) {
            case 0:
                if (ed1Var.o1) {
                    ed1Var.o1 = false;
                    ed1Var.invalidate();
                    break;
                }
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.f9;
                ed1Var.setVisibility(8);
                break;
        }
    }
}
