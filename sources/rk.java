// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class rk implements ru3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rk(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override // ru3
    public final void a(nva nvaVar, boolean z, float f, float f2) {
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
                bx4 bx4Var = (bx4) obj2;
                yw4 yw4Var = (yw4) obj;
                ax4 ax4Var = bx4Var.h1;
                if (!z) {
                    ax4Var.setTranslationY(f3);
                    ax4Var.L = false;
                    bx4Var.j1 = null;
                    bx4Var.k1 = null;
                    if (yw4Var != null) {
                        yw4Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rk(bx4 bx4Var, float f, yw4 yw4Var) {
        this.c = bx4Var;
        this.b = f;
        this.d = yw4Var;
    }
}
