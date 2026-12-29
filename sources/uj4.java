// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uj4 extends ck4 {
    public final /* synthetic */ vj4 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj4(vj4 vj4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.I = vj4Var;
    }

    @Override // ck4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        wj4 wj4Var = this.I.d;
        wj4Var.T1.remove(tL_exportedChatlistInvite);
        wj4Var.X0();
        wj4Var.Y0(true);
    }

    @Override // ck4
    public final void c() {
        h16 I = h16.I(this.I.d.c, null, this);
        final byte b = 0;
        I.b(R.drawable.msg_copy, fj6.M0(2131751685, null), new Runnable(this) { // from class: tj4
            public final /* synthetic */ uj4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                uj4 uj4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = uj4Var.y;
                        if (str != null && nm.g(str)) {
                            new v41(uj4Var.I.d.U1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        uj4Var.d();
                        break;
                    default:
                        uj4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_qrcode, fj6.M0(2131750352, null), new Runnable(this) { // from class: tj4
            public final /* synthetic */ uj4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                uj4 uj4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = uj4Var.y;
                        if (str != null && nm.g(str)) {
                            new v41(uj4Var.I.d.U1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        uj4Var.d();
                        break;
                    default:
                        uj4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        I.b(R.drawable.msg_delete, fj6.M0(2131751457, null), new Runnable(this) { // from class: tj4
            public final /* synthetic */ uj4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                uj4 uj4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = uj4Var.y;
                        if (str != null && nm.g(str)) {
                            new v41(uj4Var.I.d.U1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        uj4Var.d();
                        break;
                    default:
                        uj4Var.a();
                        break;
                }
            }
        }, true);
        if (fj6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
