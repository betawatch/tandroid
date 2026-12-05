// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f12 implements ckc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ f12(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // ckc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                w22 w22Var = (w22) callback;
                CharSequence charSequence = (CharSequence) obj;
                w12 w12Var = w22Var.Y1;
                w12Var.setText(charSequence);
                w12Var.A(charSequence.length(), charSequence.length());
                w22Var.H0();
                break;
            case 1:
                w22 w22Var2 = (w22) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                t12 t12Var = w22Var2.N1;
                t12Var.setText(charSequence2);
                t12Var.A(charSequence2.length(), charSequence2.length());
                w22Var2.H0();
                break;
            default:
                uc1 uc1Var = (uc1) callback;
                kc1 kc1Var = uc1Var.f;
                kc1Var.setText((CharSequence) obj);
                kc1Var.l();
                kc1Var.m(true);
                ic1 ic1Var = uc1Var.d0;
                pl.r(ic1Var);
                ic1Var.run();
                break;
        }
    }
}
