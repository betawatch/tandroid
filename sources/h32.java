// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class h32 implements zwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ h32(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // zwc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                y42 y42Var = (y42) callback;
                CharSequence charSequence = (CharSequence) obj;
                y32 y32Var = y42Var.b2;
                y32Var.setText(charSequence);
                y32Var.A(charSequence.length(), charSequence.length());
                y42Var.H0();
                break;
            case 1:
                y42 y42Var2 = (y42) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                v32 v32Var = y42Var2.Q1;
                v32Var.setText(charSequence2);
                v32Var.A(charSequence2.length(), charSequence2.length());
                y42Var2.H0();
                break;
            default:
                ve1 ve1Var = (ve1) callback;
                le1 le1Var = ve1Var.f;
                le1Var.setText((CharSequence) obj);
                le1Var.l();
                le1Var.m(true);
                je1 je1Var = ve1Var.g0;
                cn.r(je1Var);
                je1Var.run();
                break;
        }
    }
}
