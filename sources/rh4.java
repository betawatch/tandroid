// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class rh4 extends bi4 {
    public final /* synthetic */ sh4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh4(sh4 sh4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = sh4Var;
    }

    @Override // bi4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        th4 th4Var = this.F.d;
        th4Var.Q1.remove(tL_exportedChatlistInvite);
        th4Var.W0();
        th4Var.X0(true);
    }

    @Override // bi4
    public final void c() {
        cy5 I = cy5.I(this.F.d.c, null, this);
        final byte b = 0;
        I.b(R.drawable.msg_copy, pf6.M0(2131751719, null), new Runnable(this) { // from class: qh4
            public final /* synthetic */ rh4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                rh4 rh4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = rh4Var.y;
                        if (str != null && ol.g(str)) {
                            new b41(rh4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        rh4Var.d();
                        break;
                    default:
                        rh4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_qrcode, pf6.M0(2131750425, null), new Runnable(this) { // from class: qh4
            public final /* synthetic */ rh4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                rh4 rh4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = rh4Var.y;
                        if (str != null && ol.g(str)) {
                            new b41(rh4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        rh4Var.d();
                        break;
                    default:
                        rh4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        I.b(R.drawable.msg_delete, pf6.M0(2131751491, null), new Runnable(this) { // from class: qh4
            public final /* synthetic */ rh4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                rh4 rh4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = rh4Var.y;
                        if (str != null && ol.g(str)) {
                            new b41(rh4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        rh4Var.d();
                        break;
                    default:
                        rh4Var.a();
                        break;
                }
            }
        }, true);
        if (pf6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
