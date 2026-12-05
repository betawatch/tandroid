// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sk implements tu3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sk(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override // tu3
    public final void a(axa axaVar, boolean z, float f, float f2) {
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
                kx4 kx4Var = (kx4) obj2;
                hx4 hx4Var = (hx4) obj;
                jx4 jx4Var = kx4Var.h1;
                if (!z) {
                    jx4Var.setTranslationY(f3);
                    jx4Var.L = false;
                    kx4Var.j1 = null;
                    kx4Var.k1 = null;
                    if (hx4Var != null) {
                        hx4Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ sk(kx4 kx4Var, float f, hx4 hx4Var) {
        this.c = kx4Var;
        this.b = f;
        this.d = hx4Var;
    }
}
