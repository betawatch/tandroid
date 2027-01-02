// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class sl implements ft3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sl(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override // ft3
    public final void a(eoa eoaVar, boolean z, float f, float f2) {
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
                bv4 bv4Var = (bv4) obj2;
                yu4 yu4Var = (yu4) obj;
                av4 av4Var = bv4Var.k1;
                if (!z) {
                    av4Var.setTranslationY(f3);
                    av4Var.O = false;
                    bv4Var.m1 = null;
                    bv4Var.n1 = null;
                    if (yu4Var != null) {
                        yu4Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ sl(bv4 bv4Var, float f, yu4 yu4Var) {
        this.c = bv4Var;
        this.b = f;
        this.d = yu4Var;
    }
}
