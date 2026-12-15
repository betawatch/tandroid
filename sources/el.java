// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class el implements qv3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ el(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override // qv3
    public final void a(pza pzaVar, boolean z, float f, float f2) {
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
                ly4 ly4Var = (ly4) obj2;
                iy4 iy4Var = (iy4) obj;
                ky4 ky4Var = ly4Var.h1;
                if (!z) {
                    ky4Var.setTranslationY(f3);
                    ky4Var.L = false;
                    ly4Var.j1 = null;
                    ly4Var.k1 = null;
                    if (iy4Var != null) {
                        iy4Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ el(ly4 ly4Var, float f, iy4 iy4Var) {
        this.c = ly4Var;
        this.b = f;
        this.d = iy4Var;
    }
}
