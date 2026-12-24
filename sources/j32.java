// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j32 implements hyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ j32(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // hyc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                a52 a52Var = (a52) callback;
                CharSequence charSequence = (CharSequence) obj;
                a42 a42Var = a52Var.b2;
                a42Var.setText(charSequence);
                a42Var.A(charSequence.length(), charSequence.length());
                a52Var.H0();
                break;
            case 1:
                a52 a52Var2 = (a52) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                x32 x32Var = a52Var2.Q1;
                x32Var.setText(charSequence2);
                x32Var.A(charSequence2.length(), charSequence2.length());
                a52Var2.H0();
                break;
            default:
                xe1 xe1Var = (xe1) callback;
                ne1 ne1Var = xe1Var.f;
                ne1Var.setText((CharSequence) obj);
                ne1Var.l();
                ne1Var.m(true);
                le1 le1Var = xe1Var.g0;
                cn.r(le1Var);
                le1Var.run();
                break;
        }
    }
}
