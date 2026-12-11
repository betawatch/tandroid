// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class k12 implements ukc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ k12(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // ukc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                b32 b32Var = (b32) callback;
                CharSequence charSequence = (CharSequence) obj;
                b22 b22Var = b32Var.Y1;
                b22Var.setText(charSequence);
                b22Var.A(charSequence.length(), charSequence.length());
                b32Var.H0();
                break;
            case 1:
                b32 b32Var2 = (b32) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                y12 y12Var = b32Var2.N1;
                y12Var.setText(charSequence2);
                y12Var.A(charSequence2.length(), charSequence2.length());
                b32Var2.H0();
                break;
            default:
                ed1 ed1Var = (ed1) callback;
                uc1 uc1Var = ed1Var.f;
                uc1Var.setText((CharSequence) obj);
                uc1Var.l();
                uc1Var.m(true);
                sc1 sc1Var = ed1Var.d0;
                am.r(sc1Var);
                sc1Var.run();
                break;
        }
    }
}
