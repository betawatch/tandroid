// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dm implements ez3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dm(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override // ez3
    public final void a(a8b a8bVar, boolean z, float f, float f2) {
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
                k35 k35Var = (k35) obj2;
                h35 h35Var = (h35) obj;
                j35 j35Var = k35Var.k1;
                if (!z) {
                    j35Var.setTranslationY(f3);
                    j35Var.O = false;
                    k35Var.m1 = null;
                    k35Var.n1 = null;
                    if (h35Var != null) {
                        h35Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ dm(k35 k35Var, float f, h35 h35Var) {
        this.c = k35Var;
        this.b = f;
        this.d = h35Var;
    }
}
