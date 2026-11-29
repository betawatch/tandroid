// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d12 implements ofc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ d12(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // ofc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                o22 o22Var = (o22) callback;
                CharSequence charSequence = (CharSequence) obj;
                q12 q12Var = o22Var.B2;
                q12Var.setText(charSequence);
                q12Var.w(charSequence.length(), charSequence.length());
                o22Var.j1();
                break;
            case 1:
                o22 o22Var2 = (o22) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                s12 s12Var = o22Var2.M2;
                s12Var.setText(charSequence2);
                s12Var.w(charSequence2.length(), charSequence2.length());
                o22Var2.j1();
                break;
            default:
                vc1 vc1Var = (vc1) callback;
                lc1 lc1Var = vc1Var.f;
                lc1Var.setText((CharSequence) obj);
                lc1Var.d();
                lc1Var.k(true);
                jc1 jc1Var = vc1Var.d0;
                hm.r(jc1Var);
                jc1Var.run();
                break;
        }
    }
}
