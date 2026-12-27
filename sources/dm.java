// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dm implements fz3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dm(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override // fz3
    public final void a(z8b z8bVar, boolean z, float f, float f2) {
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
                l35 l35Var = (l35) obj2;
                i35 i35Var = (i35) obj;
                k35 k35Var = l35Var.k1;
                if (!z) {
                    k35Var.setTranslationY(f3);
                    k35Var.O = false;
                    l35Var.m1 = null;
                    l35Var.n1 = null;
                    if (i35Var != null) {
                        i35Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ dm(l35 l35Var, float f, i35 i35Var) {
        this.c = l35Var;
        this.b = f;
        this.d = i35Var;
    }
}
