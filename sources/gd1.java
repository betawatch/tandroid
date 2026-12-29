// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jd1 b;

    public /* synthetic */ gd1(jd1 jd1Var, byte b) {
        this.a = b;
        this.b = jd1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jd1 jd1Var = this.b;
        switch (b) {
            case 0:
                if (jd1Var.r1) {
                    jd1Var.r1 = false;
                    jd1Var.invalidate();
                    break;
                }
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.m9;
                jd1Var.setVisibility(8);
                break;
        }
    }
}
