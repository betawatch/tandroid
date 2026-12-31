// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class sl implements pu3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sl(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override // pu3
    public final void a(ata ataVar, boolean z, float f, float f2) {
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
                vw4 vw4Var = (vw4) obj2;
                sw4 sw4Var = (sw4) obj;
                uw4 uw4Var = vw4Var.k1;
                if (!z) {
                    uw4Var.setTranslationY(f3);
                    uw4Var.O = false;
                    vw4Var.m1 = null;
                    vw4Var.n1 = null;
                    if (sw4Var != null) {
                        sw4Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ sl(vw4 vw4Var, float f, sw4 sw4Var) {
        this.c = vw4Var;
        this.b = f;
        this.d = sw4Var;
    }
}
