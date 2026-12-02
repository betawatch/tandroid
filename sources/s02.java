// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s02 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ s02(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // shc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                j22 j22Var = (j22) callback;
                CharSequence charSequence = (CharSequence) obj;
                j12 j12Var = j22Var.Y1;
                j12Var.setText(charSequence);
                j12Var.A(charSequence.length(), charSequence.length());
                j22Var.H0();
                break;
            case 1:
                j22 j22Var2 = (j22) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                g12 g12Var = j22Var2.N1;
                g12Var.setText(charSequence2);
                g12Var.A(charSequence2.length(), charSequence2.length());
                j22Var2.H0();
                break;
            default:
                hc1 hc1Var = (hc1) callback;
                xb1 xb1Var = hc1Var.f;
                xb1Var.setText((CharSequence) obj);
                xb1Var.l();
                xb1Var.m(true);
                vb1 vb1Var = hc1Var.d0;
                gl.r(vb1Var);
                vb1Var.run();
                break;
        }
    }
}
