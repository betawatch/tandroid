// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class el implements rv3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ el(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override // rv3
    public final void a(l1b l1bVar, boolean z, float f, float f2) {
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
                py4 py4Var = (py4) obj2;
                my4 my4Var = (my4) obj;
                oy4 oy4Var = py4Var.h1;
                if (!z) {
                    oy4Var.setTranslationY(f3);
                    oy4Var.L = false;
                    py4Var.j1 = null;
                    py4Var.k1 = null;
                    if (my4Var != null) {
                        my4Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ el(py4 py4Var, float f, my4 my4Var) {
        this.c = py4Var;
        this.b = f;
        this.d = my4Var;
    }
}
