// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jk implements yt3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jk(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override // yt3
    public final void a(tua tuaVar, boolean z, float f, float f2) {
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
                hw4 hw4Var = (hw4) obj2;
                ew4 ew4Var = (ew4) obj;
                gw4 gw4Var = hw4Var.h1;
                if (!z) {
                    gw4Var.setTranslationY(f3);
                    gw4Var.L = false;
                    hw4Var.j1 = null;
                    hw4Var.k1 = null;
                    if (ew4Var != null) {
                        ew4Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ jk(hw4 hw4Var, float f, ew4 ew4Var) {
        this.c = hw4Var;
        this.b = f;
        this.d = ew4Var;
    }
}
