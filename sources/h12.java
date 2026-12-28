// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h12 implements a8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ h12(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // a8f
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                v22 v22Var = (v22) callback;
                CharSequence charSequence = (CharSequence) obj;
                x12 x12Var = v22Var.b2;
                x12Var.setText(charSequence);
                x12Var.A(charSequence.length(), charSequence.length());
                v22Var.H0();
                break;
            case 1:
                v22 v22Var2 = (v22) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                v12 v12Var = v22Var2.Q1;
                v12Var.setText(charSequence2);
                v12Var.A(charSequence2.length(), charSequence2.length());
                v22Var2.H0();
                break;
            default:
                id1 id1Var = (id1) callback;
                zc1 zc1Var = id1Var.f;
                zc1Var.setText((CharSequence) obj);
                zc1Var.l();
                zc1Var.m(true);
                xc1 xc1Var = id1Var.g0;
                nm.r(xc1Var);
                xc1Var.run();
                break;
        }
    }
}
