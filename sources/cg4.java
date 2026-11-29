// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cg4 extends lg4 {
    public final /* synthetic */ dg4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg4(dg4 dg4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = dg4Var;
    }

    @Override // lg4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        eg4 eg4Var = this.F.d;
        eg4Var.U1.remove(tL_exportedChatlistInvite);
        eg4Var.c1();
        eg4Var.d1(true);
    }

    @Override // lg4
    public final void c() {
        bw5 G = bw5.G(this.F.d.c, null, this);
        final byte b = 0;
        G.b(R.drawable.msg_copy, nd6.M0(2131751695, null), new Runnable(this) { // from class: bg4
            public final /* synthetic */ cg4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                cg4 cg4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = cg4Var.y;
                        if (str != null && hm.g(str)) {
                            new d41(cg4Var.F.d.V1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        cg4Var.d();
                        break;
                    default:
                        cg4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        G.b(R.drawable.msg_qrcode, nd6.M0(2131750401, null), new Runnable(this) { // from class: bg4
            public final /* synthetic */ cg4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                cg4 cg4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = cg4Var.y;
                        if (str != null && hm.g(str)) {
                            new d41(cg4Var.F.d.V1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        cg4Var.d();
                        break;
                    default:
                        cg4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        G.b(R.drawable.msg_delete, nd6.M0(2131751467, null), new Runnable(this) { // from class: bg4
            public final /* synthetic */ cg4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                cg4 cg4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = cg4Var.y;
                        if (str != null && hm.g(str)) {
                            new d41(cg4Var.F.d.V1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        cg4Var.d();
                        break;
                    default:
                        cg4Var.a();
                        break;
                }
            }
        }, true);
        if (nd6.a0) {
            G.i = (byte) 3;
        }
        G.a0();
    }
}
