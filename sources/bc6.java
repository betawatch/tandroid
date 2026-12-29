// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bc6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jc6 b;

    public /* synthetic */ bc6(jc6 jc6Var, byte b) {
        this.a = b;
        this.b = jc6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jc6 jc6Var = this.b;
        switch (b) {
            case 0:
                m8 m8Var = jc6Var.s;
                if (m8Var != null) {
                    m8Var.d(true);
                }
                jc6Var.r.c();
                break;
            case 1:
                jc6Var.g();
                break;
            case 2:
                m8 m8Var2 = jc6Var.s;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                }
                jc6Var.d();
                break;
            default:
                jc6Var.r.i();
                break;
        }
    }
}
