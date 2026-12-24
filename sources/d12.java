// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d12 implements zpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ d12(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // zpc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                u22 u22Var = (u22) callback;
                CharSequence charSequence = (CharSequence) obj;
                u12 u12Var = u22Var.Y1;
                u12Var.setText(charSequence);
                u12Var.A(charSequence.length(), charSequence.length());
                u22Var.H0();
                break;
            case 1:
                u22 u22Var2 = (u22) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                r12 r12Var = u22Var2.N1;
                r12Var.setText(charSequence2);
                r12Var.A(charSequence2.length(), charSequence2.length());
                u22Var2.H0();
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
