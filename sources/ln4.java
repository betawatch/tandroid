// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ln4 extends tn4 {
    public final /* synthetic */ mn4 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ln4(mn4 mn4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.I = mn4Var;
    }

    @Override // tn4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        nn4 nn4Var = this.I.d;
        nn4Var.T1.remove(tL_exportedChatlistInvite);
        nn4Var.X0();
        nn4Var.Y0(true);
    }

    @Override // tn4
    public final void c() {
        y66 I = y66.I(this.I.d.c, null, this);
        final byte b = 0;
        I.b(R.drawable.msg_copy, qo6.M0(2131751685, null), new Runnable(this) { // from class: kn4
            public final /* synthetic */ ln4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                ln4 ln4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = ln4Var.y;
                        if (str != null && an.g(str)) {
                            new x51(ln4Var.I.d.U1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        ln4Var.d();
                        break;
                    default:
                        ln4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_qrcode, qo6.M0(2131750352, null), new Runnable(this) { // from class: kn4
            public final /* synthetic */ ln4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                ln4 ln4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = ln4Var.y;
                        if (str != null && an.g(str)) {
                            new x51(ln4Var.I.d.U1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        ln4Var.d();
                        break;
                    default:
                        ln4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        I.b(R.drawable.msg_delete, qo6.M0(2131751457, null), new Runnable(this) { // from class: kn4
            public final /* synthetic */ ln4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                ln4 ln4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = ln4Var.y;
                        if (str != null && an.g(str)) {
                            new x51(ln4Var.I.d.U1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        ln4Var.d();
                        break;
                    default:
                        ln4Var.a();
                        break;
                }
            }
        }, true);
        if (qo6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
