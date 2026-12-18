// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m22 implements vvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ m22(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // vvc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                d42 d42Var = (d42) callback;
                CharSequence charSequence = (CharSequence) obj;
                d32 d32Var = d42Var.b2;
                d32Var.setText(charSequence);
                d32Var.A(charSequence.length(), charSequence.length());
                d42Var.H0();
                break;
            case 1:
                d42 d42Var2 = (d42) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                a32 a32Var = d42Var2.Q1;
                a32Var.setText(charSequence2);
                a32Var.A(charSequence2.length(), charSequence2.length());
                d42Var2.H0();
                break;
            default:
                yd1 yd1Var = (yd1) callback;
                od1 od1Var = yd1Var.f;
                od1Var.setText((CharSequence) obj);
                od1Var.l();
                od1Var.m(true);
                md1 md1Var = yd1Var.g0;
                cm.r(md1Var);
                md1Var.run();
                break;
        }
    }
}
