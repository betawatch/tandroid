// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class k12 implements jkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ k12(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // jkc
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
                zc1 zc1Var = (zc1) callback;
                pc1 pc1Var = zc1Var.f;
                pc1Var.setText((CharSequence) obj);
                pc1Var.l();
                pc1Var.m(true);
                nc1 nc1Var = zc1Var.d0;
                ul.r(nc1Var);
                nc1Var.run();
                break;
        }
    }
}
