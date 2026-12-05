// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ci4 extends li4 {
    public final /* synthetic */ di4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci4(di4 di4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = di4Var;
    }

    @Override // li4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ei4 ei4Var = this.F.d;
        ei4Var.Q1.remove(tL_exportedChatlistInvite);
        ei4Var.W0();
        ei4Var.X0(true);
    }

    @Override // li4
    public final void c() {
        ny5 I = ny5.I(this.F.d.c, null, this);
        final byte b = 0;
        I.b(R.drawable.msg_copy, ag6.M0(2131751719, null), new Runnable(this) { // from class: bi4
            public final /* synthetic */ ci4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                ci4 ci4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = ci4Var.y;
                        if (str != null && pl.g(str)) {
                            new c41(ci4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        ci4Var.d();
                        break;
                    default:
                        ci4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_qrcode, ag6.M0(2131750425, null), new Runnable(this) { // from class: bi4
            public final /* synthetic */ ci4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                ci4 ci4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = ci4Var.y;
                        if (str != null && pl.g(str)) {
                            new c41(ci4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        ci4Var.d();
                        break;
                    default:
                        ci4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        I.b(R.drawable.msg_delete, ag6.M0(2131751491, null), new Runnable(this) { // from class: bi4
            public final /* synthetic */ ci4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                ci4 ci4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = ci4Var.y;
                        if (str != null && pl.g(str)) {
                            new c41(ci4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        ci4Var.d();
                        break;
                    default:
                        ci4Var.a();
                        break;
                }
            }
        }, true);
        if (ag6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
