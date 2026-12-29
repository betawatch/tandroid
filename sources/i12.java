// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class i12 implements rbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ i12(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // rbf
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                w22 w22Var = (w22) callback;
                CharSequence charSequence = (CharSequence) obj;
                y12 y12Var = w22Var.b2;
                y12Var.setText(charSequence);
                y12Var.A(charSequence.length(), charSequence.length());
                w22Var.H0();
                break;
            case 1:
                w22 w22Var2 = (w22) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                w12 w12Var = w22Var2.Q1;
                w12Var.setText(charSequence2);
                w12Var.A(charSequence2.length(), charSequence2.length());
                w22Var2.H0();
                break;
            default:
                jd1 jd1Var = (jd1) callback;
                ad1 ad1Var = jd1Var.f;
                ad1Var.setText((CharSequence) obj);
                ad1Var.l();
                ad1Var.m(true);
                yc1 yc1Var = jd1Var.g0;
                nm.r(yc1Var);
                yc1Var.run();
                break;
        }
    }
}
