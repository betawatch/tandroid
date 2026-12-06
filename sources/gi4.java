// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gi4 extends pi4 {
    public final /* synthetic */ hi4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi4(hi4 hi4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = hi4Var;
    }

    @Override // pi4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ii4 ii4Var = this.F.d;
        ii4Var.Q1.remove(tL_exportedChatlistInvite);
        ii4Var.W0();
        ii4Var.X0(true);
    }

    @Override // pi4
    public final void c() {
        sy5 I = sy5.I(this.F.d.c, null, this);
        final byte b = 0;
        I.b(R.drawable.msg_copy, fg6.M0(2131751720, null), new Runnable(this) { // from class: fi4
            public final /* synthetic */ gi4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                gi4 gi4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = gi4Var.y;
                        if (str != null && ul.g(str)) {
                            new h41(gi4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        gi4Var.d();
                        break;
                    default:
                        gi4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_qrcode, fg6.M0(2131750426, null), new Runnable(this) { // from class: fi4
            public final /* synthetic */ gi4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                gi4 gi4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = gi4Var.y;
                        if (str != null && ul.g(str)) {
                            new h41(gi4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        gi4Var.d();
                        break;
                    default:
                        gi4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        I.b(R.drawable.msg_delete, fg6.M0(2131751492, null), new Runnable(this) { // from class: fi4
            public final /* synthetic */ gi4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                gi4 gi4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = gi4Var.y;
                        if (str != null && ul.g(str)) {
                            new h41(gi4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        gi4Var.d();
                        break;
                    default:
                        gi4Var.a();
                        break;
                }
            }
        }, true);
        if (fg6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
