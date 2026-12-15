// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class el implements nv3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ el(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override // nv3
    public final void a(jza jzaVar, boolean z, float f, float f2) {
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
                gy4 gy4Var = (gy4) obj2;
                dy4 dy4Var = (dy4) obj;
                fy4 fy4Var = gy4Var.h1;
                if (!z) {
                    fy4Var.setTranslationY(f3);
                    fy4Var.L = false;
                    gy4Var.j1 = null;
                    gy4Var.k1 = null;
                    if (dy4Var != null) {
                        dy4Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ el(gy4 gy4Var, float f, dy4 dy4Var) {
        this.c = gy4Var;
        this.b = f;
        this.d = dy4Var;
    }
}
