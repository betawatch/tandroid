// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class el implements pv3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ el(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override // pv3
    public final void a(mza mzaVar, boolean z, float f, float f2) {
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
                iy4 iy4Var = (iy4) obj2;
                fy4 fy4Var = (fy4) obj;
                hy4 hy4Var = iy4Var.h1;
                if (!z) {
                    hy4Var.setTranslationY(f3);
                    hy4Var.L = false;
                    iy4Var.j1 = null;
                    iy4Var.k1 = null;
                    if (fy4Var != null) {
                        fy4Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ el(iy4 iy4Var, float f, fy4 fy4Var) {
        this.c = iy4Var;
        this.b = f;
        this.d = fy4Var;
    }
}
