// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class e02 implements vjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ e02(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // vjf
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                s12 s12Var = (s12) callback;
                CharSequence charSequence = (CharSequence) obj;
                u02 u02Var = s12Var.b2;
                u02Var.setText(charSequence);
                u02Var.A(charSequence.length(), charSequence.length());
                s12Var.H0();
                break;
            case 1:
                s12 s12Var2 = (s12) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                s02 s02Var = s12Var2.Q1;
                s02Var.setText(charSequence2);
                s02Var.A(charSequence2.length(), charSequence2.length());
                s12Var2.H0();
                break;
            default:
                uc1 uc1Var = (uc1) callback;
                lc1 lc1Var = uc1Var.f;
                lc1Var.setText((CharSequence) obj);
                lc1Var.l();
                lc1Var.m(true);
                jc1 jc1Var = uc1Var.g0;
                pm.r(jc1Var);
                jc1Var.run();
                break;
        }
    }
}
