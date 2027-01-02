// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rz1 implements ujf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ rz1(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // ujf
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                f12 f12Var = (f12) callback;
                CharSequence charSequence = (CharSequence) obj;
                h02 h02Var = f12Var.b2;
                h02Var.setText(charSequence);
                h02Var.A(charSequence.length(), charSequence.length());
                f12Var.H0();
                break;
            case 1:
                f12 f12Var2 = (f12) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                f02 f02Var = f12Var2.Q1;
                f02Var.setText(charSequence2);
                f02Var.A(charSequence2.length(), charSequence2.length());
                f12Var2.H0();
                break;
            default:
                oc1 oc1Var = (oc1) callback;
                fc1 fc1Var = oc1Var.f;
                fc1Var.setText((CharSequence) obj);
                fc1Var.l();
                fc1Var.m(true);
                dc1 dc1Var = oc1Var.g0;
                pm.r(dc1Var);
                dc1Var.run();
                break;
        }
    }
}
