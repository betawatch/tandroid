// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e99 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m99 b;
    public final /* synthetic */ String c;

    public /* synthetic */ e99(m99 m99Var, String str, byte b) {
        this.a = b;
        this.b = m99Var;
        this.c = str;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        m99 m99Var = this.b;
        x79 x79Var = (x79) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(m99Var.d, str)) {
                    boolean z = m99Var.u0 == null;
                    m99Var.u0 = x79Var;
                    if (!m99Var.w0) {
                        if (!z) {
                            m99Var.i1(x79Var);
                            break;
                        } else {
                            m99Var.t0.a(x79Var);
                            m99Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(m99Var.e, str)) {
                    m99Var.v0 = x79Var;
                    if (m99Var.w0 && m99Var.x0 && m99Var.B0) {
                        m99Var.B0 = false;
                        m99Var.A0 = System.currentTimeMillis() + 60000;
                        m99Var.C2 = -1;
                    }
                    if (m99Var.w0) {
                        m99Var.i1(x79Var);
                        break;
                    }
                }
                break;
        }
    }
}
