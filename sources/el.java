// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class el implements qv3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ el(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override // qv3
    public final void a(nza nzaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.d;
        float f3 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                Runnable runnable = (Runnable) obj2;
                View view = (View) obj;
                if (runnable != null) {
                    runnable.run();
                }
                view.setTranslationX(f3);
                view.setTag(R.id.spring_tag, null);
                view.setTag(R.id.spring_was_translation_x_tag, null);
                break;
            default:
                jy4 jy4Var = (jy4) obj2;
                gy4 gy4Var = (gy4) obj;
                iy4 iy4Var = jy4Var.h1;
                if (!z) {
                    iy4Var.setTranslationY(f3);
                    iy4Var.L = false;
                    jy4Var.j1 = null;
                    jy4Var.k1 = null;
                    if (gy4Var != null) {
                        gy4Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ el(jy4 jy4Var, float f, gy4 gy4Var) {
        this.c = jy4Var;
        this.b = f;
        this.d = gy4Var;
    }
}
