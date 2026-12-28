// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ql implements ew3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ql(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override // ew3
    public final void a(xxa xxaVar, boolean z, float f, float f2) {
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
                kz4 kz4Var = (kz4) obj2;
                hz4 hz4Var = (hz4) obj;
                jz4 jz4Var = kz4Var.k1;
                if (!z) {
                    jz4Var.setTranslationY(f3);
                    jz4Var.O = false;
                    kz4Var.m1 = null;
                    kz4Var.n1 = null;
                    if (hz4Var != null) {
                        hz4Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ql(kz4 kz4Var, float f, hz4 hz4Var) {
        this.c = kz4Var;
        this.b = f;
        this.d = hz4Var;
    }
}
