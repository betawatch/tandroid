// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jk implements zs3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jk(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override // zs3
    public final void a(hsa hsaVar, boolean z, float f, float f2) {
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
                xu4 xu4Var = (xu4) obj2;
                uu4 uu4Var = (uu4) obj;
                wu4 wu4Var = xu4Var.l1;
                if (!z) {
                    wu4Var.setTranslationY(f3);
                    wu4Var.L = false;
                    xu4Var.n1 = null;
                    xu4Var.o1 = null;
                    if (uu4Var != null) {
                        uu4Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ jk(xu4 xu4Var, float f, uu4 uu4Var) {
        this.c = xu4Var;
        this.b = f;
        this.d = uu4Var;
    }
}
