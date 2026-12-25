// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class fm implements jz3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fm(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override // jz3
    public final void a(h8b h8bVar, boolean z, float f, float f2) {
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
                o35 o35Var = (o35) obj2;
                l35 l35Var = (l35) obj;
                n35 n35Var = o35Var.k1;
                if (!z) {
                    n35Var.setTranslationY(f3);
                    n35Var.O = false;
                    o35Var.m1 = null;
                    o35Var.n1 = null;
                    if (l35Var != null) {
                        l35Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ fm(o35 o35Var, float f, l35 l35Var) {
        this.c = o35Var;
        this.b = f;
        this.d = l35Var;
    }
}
