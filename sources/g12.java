// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g12 implements nic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ g12(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // nic
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                x22 x22Var = (x22) callback;
                CharSequence charSequence = (CharSequence) obj;
                x12 x12Var = x22Var.Y1;
                x12Var.setText(charSequence);
                x12Var.A(charSequence.length(), charSequence.length());
                x22Var.H0();
                break;
            case 1:
                x22 x22Var2 = (x22) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                u12 u12Var = x22Var2.N1;
                u12Var.setText(charSequence2);
                u12Var.A(charSequence2.length(), charSequence2.length());
                x22Var2.H0();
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
