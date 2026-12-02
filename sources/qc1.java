// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tc1 b;

    public /* synthetic */ qc1(tc1 tc1Var, byte b) {
        this.a = b;
        this.b = tc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tc1 tc1Var = this.b;
        switch (b) {
            case 0:
                if (tc1Var.o1) {
                    tc1Var.o1 = false;
                    tc1Var.invalidate();
                    break;
                }
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.e9;
                tc1Var.setVisibility(8);
                break;
        }
    }
}
