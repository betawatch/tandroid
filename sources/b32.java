// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b32 implements bge {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ b32(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // bge
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                s42 s42Var = (s42) callback;
                CharSequence charSequence = (CharSequence) obj;
                s32 s32Var = s42Var.b2;
                s32Var.setText(charSequence);
                s32Var.A(charSequence.length(), charSequence.length());
                s42Var.H0();
                break;
            case 1:
                s42 s42Var2 = (s42) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                p32 p32Var = s42Var2.Q1;
                p32Var.setText(charSequence2);
                p32Var.A(charSequence2.length(), charSequence2.length());
                s42Var2.H0();
                break;
            default:
                qe1 qe1Var = (qe1) callback;
                ge1 ge1Var = qe1Var.f;
                ge1Var.setText((CharSequence) obj);
                ge1Var.l();
                ge1Var.m(true);
                ee1 ee1Var = qe1Var.g0;
                an.r(ee1Var);
                ee1Var.run();
                break;
        }
    }
}
