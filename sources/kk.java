// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kk implements dt3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kk(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override // dt3
    public final void a(pta ptaVar, boolean z, float f, float f2) {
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
                kv4 kv4Var = (kv4) obj2;
                hv4 hv4Var = (hv4) obj;
                jv4 jv4Var = kv4Var.l1;
                if (!z) {
                    jv4Var.setTranslationY(f3);
                    jv4Var.L = false;
                    kv4Var.n1 = null;
                    kv4Var.o1 = null;
                    if (hv4Var != null) {
                        hv4Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ kk(kv4 kv4Var, float f, hv4 hv4Var) {
        this.c = kv4Var;
        this.b = f;
        this.d = hv4Var;
    }
}
