// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qn4 extends yn4 {
    public final /* synthetic */ rn4 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn4(rn4 rn4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.I = rn4Var;
    }

    @Override // yn4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        sn4 sn4Var = this.I.d;
        sn4Var.T1.remove(tL_exportedChatlistInvite);
        sn4Var.X0();
        sn4Var.Y0(true);
    }

    @Override // yn4
    public final void c() {
        d76 I = d76.I(this.I.d.c, null, this);
        final byte b = 0;
        I.b(R.drawable.msg_copy, uo6.M0(2131751685, null), new Runnable(this) { // from class: pn4
            public final /* synthetic */ qn4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                qn4 qn4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = qn4Var.y;
                        if (str != null && cn.g(str)) {
                            new b61(qn4Var.I.d.U1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        qn4Var.d();
                        break;
                    default:
                        qn4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_qrcode, uo6.M0(2131750352, null), new Runnable(this) { // from class: pn4
            public final /* synthetic */ qn4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                qn4 qn4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = qn4Var.y;
                        if (str != null && cn.g(str)) {
                            new b61(qn4Var.I.d.U1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        qn4Var.d();
                        break;
                    default:
                        qn4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        I.b(R.drawable.msg_delete, uo6.M0(2131751457, null), new Runnable(this) { // from class: pn4
            public final /* synthetic */ qn4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                qn4 qn4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = qn4Var.y;
                        if (str != null && cn.g(str)) {
                            new b61(qn4Var.I.d.U1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        qn4Var.d();
                        break;
                    default:
                        qn4Var.a();
                        break;
                }
            }
        }, true);
        if (uo6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
