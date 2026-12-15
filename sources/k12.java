// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k12 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ k12(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // zmc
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
                hd1 hd1Var = (hd1) callback;
                xc1 xc1Var = hd1Var.f;
                xc1Var.setText((CharSequence) obj);
                xc1Var.l();
                xc1Var.m(true);
                vc1 vc1Var = hd1Var.d0;
                bm.r(vc1Var);
                vc1Var.run();
                break;
        }
    }
}
