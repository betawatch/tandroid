// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h02 implements kgc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ h02(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // kgc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                s12 s12Var = (s12) callback;
                CharSequence charSequence = (CharSequence) obj;
                u02 u02Var = s12Var.B2;
                u02Var.setText(charSequence);
                u02Var.w(charSequence.length(), charSequence.length());
                s12Var.j1();
                break;
            case 1:
                s12 s12Var2 = (s12) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                w02 w02Var = s12Var2.M2;
                w02Var.setText(charSequence2);
                w02Var.w(charSequence2.length(), charSequence2.length());
                s12Var2.j1();
                break;
            default:
                wb1 wb1Var = (wb1) callback;
                mb1 mb1Var = wb1Var.f;
                mb1Var.setText((CharSequence) obj);
                mb1Var.d();
                mb1Var.k(true);
                jb1 jb1Var = wb1Var.d0;
                hl.r(jb1Var);
                jb1Var.run();
                break;
        }
    }
}
