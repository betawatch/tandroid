// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
    public final void a(mva mvaVar, boolean z, float f, float f2) {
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
                ax4 ax4Var = (ax4) obj2;
                xw4 xw4Var = (xw4) obj;
                zw4 zw4Var = ax4Var.h1;
                if (!z) {
                    zw4Var.setTranslationY(f3);
                    zw4Var.L = false;
                    ax4Var.j1 = null;
                    ax4Var.k1 = null;
                    if (xw4Var != null) {
                        xw4Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rk(ax4 ax4Var, float f, xw4 xw4Var) {
        this.c = ax4Var;
        this.b = f;
        this.d = xw4Var;
    }
}
