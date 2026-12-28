// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tj4 extends bk4 {
    public final /* synthetic */ uj4 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj4(uj4 uj4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.I = uj4Var;
    }

    @Override // bk4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        vj4 vj4Var = this.I.d;
        vj4Var.T1.remove(tL_exportedChatlistInvite);
        vj4Var.X0();
        vj4Var.Y0(true);
    }

    @Override // bk4
    public final void c() {
        g16 I = g16.I(this.I.d.c, null, this);
        final byte b = 0;
        I.b(R.drawable.msg_copy, ki6.M0(2131751685, null), new Runnable(this) { // from class: sj4
            public final /* synthetic */ tj4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                tj4 tj4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = tj4Var.y;
                        if (str != null && nm.g(str)) {
                            new u41(tj4Var.I.d.U1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        tj4Var.d();
                        break;
                    default:
                        tj4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_qrcode, ki6.M0(2131750352, null), new Runnable(this) { // from class: sj4
            public final /* synthetic */ tj4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                tj4 tj4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = tj4Var.y;
                        if (str != null && nm.g(str)) {
                            new u41(tj4Var.I.d.U1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        tj4Var.d();
                        break;
                    default:
                        tj4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        I.b(R.drawable.msg_delete, ki6.M0(2131751457, null), new Runnable(this) { // from class: sj4
            public final /* synthetic */ tj4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                tj4 tj4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = tj4Var.y;
                        if (str != null && nm.g(str)) {
                            new u41(tj4Var.I.d.U1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        tj4Var.d();
                        break;
                    default:
                        tj4Var.a();
                        break;
                }
            }
        }, true);
        if (ki6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
