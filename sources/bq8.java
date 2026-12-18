// default package

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bq8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;
    public final /* synthetic */ View b;
    public final /* synthetic */ er8 c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ AnimatorSet f;

    public /* synthetic */ bq8(PhotoViewer photoViewer, View view, er8 er8Var, float f, float f2, AnimatorSet animatorSet) {
        this.a = photoViewer;
        this.b = view;
        this.c = er8Var;
        this.d = f;
        this.e = f2;
        this.f = animatorSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Drawable[] drawableArr = PhotoViewer.i9;
        View view = this.b;
        er8 er8Var = this.c;
        view.setOutlineProvider(er8Var);
        view.setClipToOutline(true);
        PhotoViewer photoViewer = this.a;
        photoViewer.A3.setOutlineProvider(er8Var);
        photoViewer.A3.setClipToOutline(true);
        ks8 ks8Var = photoViewer.I2;
        if (ks8Var != null) {
            ks8Var.setOutlineProvider(er8Var);
            photoViewer.I2.setClipToOutline(true);
        }
        photoViewer.A3.setTranslationY(this.d);
        float f = this.e;
        view.setTranslationY(f);
        ks8 ks8Var2 = photoViewer.I2;
        if (ks8Var2 != null) {
            ks8Var2.setTranslationY(f);
        }
        photoViewer.a6 = 0.0f;
        photoViewer.i0.invalidate();
        this.f.start();
    }
}
