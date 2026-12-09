// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class el implements bv3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ el(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override // bv3
    public final void a(fya fyaVar, boolean z, float f, float f2) {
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
                ux4 ux4Var = (ux4) obj2;
                rx4 rx4Var = (rx4) obj;
                tx4 tx4Var = ux4Var.h1;
                if (!z) {
                    tx4Var.setTranslationY(f3);
                    tx4Var.L = false;
                    ux4Var.j1 = null;
                    ux4Var.k1 = null;
                    if (rx4Var != null) {
                        rx4Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ el(ux4 ux4Var, float f, rx4 rx4Var) {
        this.c = ux4Var;
        this.b = f;
        this.d = rx4Var;
    }
}
