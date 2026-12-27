// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c32 implements nhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ c32(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // nhe
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                t42 t42Var = (t42) callback;
                CharSequence charSequence = (CharSequence) obj;
                t32 t32Var = t42Var.b2;
                t32Var.setText(charSequence);
                t32Var.A(charSequence.length(), charSequence.length());
                t42Var.H0();
                break;
            case 1:
                t42 t42Var2 = (t42) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                q32 q32Var = t42Var2.Q1;
                q32Var.setText(charSequence2);
                q32Var.A(charSequence2.length(), charSequence2.length());
                t42Var2.H0();
                break;
            default:
                re1 re1Var = (re1) callback;
                he1 he1Var = re1Var.f;
                he1Var.setText((CharSequence) obj);
                he1Var.l();
                he1Var.m(true);
                fe1 fe1Var = re1Var.g0;
                an.r(fe1Var);
                fe1Var.run();
                break;
        }
    }
}
