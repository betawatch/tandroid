// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o12 implements dlc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ o12(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // dlc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                f32 f32Var = (f32) callback;
                CharSequence charSequence = (CharSequence) obj;
                f22 f22Var = f32Var.Y1;
                f22Var.setText(charSequence);
                f22Var.A(charSequence.length(), charSequence.length());
                f32Var.H0();
                break;
            case 1:
                f32 f32Var2 = (f32) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                c22 c22Var = f32Var2.N1;
                c22Var.setText(charSequence2);
                c22Var.A(charSequence2.length(), charSequence2.length());
                f32Var2.H0();
                break;
            default:
                ed1 ed1Var = (ed1) callback;
                uc1 uc1Var = ed1Var.f;
                uc1Var.setText((CharSequence) obj);
                uc1Var.l();
                uc1Var.m(true);
                sc1 sc1Var = ed1Var.d0;
                bm.r(sc1Var);
                sc1Var.run();
                break;
        }
    }
}
