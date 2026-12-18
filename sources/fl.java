// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fl implements dy3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fl(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override // dy3
    public final void a(j7b j7bVar, boolean z, float f, float f2) {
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
                m25 m25Var = (m25) obj2;
                j25 j25Var = (j25) obj;
                l25 l25Var = m25Var.k1;
                if (!z) {
                    l25Var.setTranslationY(f3);
                    l25Var.O = false;
                    m25Var.m1 = null;
                    m25Var.n1 = null;
                    if (j25Var != null) {
                        j25Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ fl(m25 m25Var, float f, j25 j25Var) {
        this.c = m25Var;
        this.b = f;
        this.d = j25Var;
    }
}
