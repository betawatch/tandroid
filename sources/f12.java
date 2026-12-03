// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class f12 implements nic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ f12(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // nic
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
                tc1 tc1Var = (tc1) callback;
                jc1 jc1Var = tc1Var.f;
                jc1Var.setText((CharSequence) obj);
                jc1Var.l();
                jc1Var.m(true);
                hc1 hc1Var = tc1Var.d0;
                ol.r(hc1Var);
                hc1Var.run();
                break;
        }
    }
}
