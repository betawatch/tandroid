// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jk implements xt3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jk(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override // xt3
    public final void a(uua uuaVar, boolean z, float f, float f2) {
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
                gw4 gw4Var = (gw4) obj2;
                dw4 dw4Var = (dw4) obj;
                fw4 fw4Var = gw4Var.h1;
                if (!z) {
                    fw4Var.setTranslationY(f3);
                    fw4Var.L = false;
                    gw4Var.j1 = null;
                    gw4Var.k1 = null;
                    if (dw4Var != null) {
                        dw4Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ jk(gw4 gw4Var, float f, dw4 dw4Var) {
        this.c = gw4Var;
        this.b = f;
        this.d = dw4Var;
    }
}
