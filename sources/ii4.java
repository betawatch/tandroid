// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ii4 extends si4 {
    public final /* synthetic */ ji4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii4(ji4 ji4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = ji4Var;
    }

    @Override // si4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ki4 ki4Var = this.F.d;
        ki4Var.Q1.remove(tL_exportedChatlistInvite);
        ki4Var.W0();
        ki4Var.X0(true);
    }

    @Override // si4
    public final void c() {
        uz5 I = uz5.I(this.F.d.c, null, this);
        final byte b = 0;
        I.b(R.drawable.msg_copy, jh6.M0(2131751721, null), new Runnable(this) { // from class: hi4
            public final /* synthetic */ ii4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                ii4 ii4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = ii4Var.y;
                        if (str != null && am.g(str)) {
                            new m41(ii4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        ii4Var.d();
                        break;
                    default:
                        ii4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_qrcode, jh6.M0(2131750427, null), new Runnable(this) { // from class: hi4
            public final /* synthetic */ ii4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                ii4 ii4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = ii4Var.y;
                        if (str != null && am.g(str)) {
                            new m41(ii4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        ii4Var.d();
                        break;
                    default:
                        ii4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        I.b(R.drawable.msg_delete, jh6.M0(2131751493, null), new Runnable(this) { // from class: hi4
            public final /* synthetic */ ii4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                ii4 ii4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = ii4Var.y;
                        if (str != null && am.g(str)) {
                            new m41(ii4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        ii4Var.d();
                        break;
                    default:
                        ii4Var.a();
                        break;
                }
            }
        }, true);
        if (jh6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
