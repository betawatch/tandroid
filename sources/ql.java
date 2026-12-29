// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ql implements fw3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ql(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override // fw3
    public final void a(sza szaVar, boolean z, float f, float f2) {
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
                lz4 lz4Var = (lz4) obj2;
                iz4 iz4Var = (iz4) obj;
                kz4 kz4Var = lz4Var.k1;
                if (!z) {
                    kz4Var.setTranslationY(f3);
                    kz4Var.O = false;
                    lz4Var.m1 = null;
                    lz4Var.n1 = null;
                    if (iz4Var != null) {
                        iz4Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ql(lz4 lz4Var, float f, iz4 iz4Var) {
        this.c = lz4Var;
        this.b = f;
        this.d = iz4Var;
    }
}
