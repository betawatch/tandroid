// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ki4 extends ti4 {
    public final /* synthetic */ li4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki4(li4 li4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = li4Var;
    }

    @Override // ti4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        mi4 mi4Var = this.F.d;
        mi4Var.Q1.remove(tL_exportedChatlistInvite);
        mi4Var.W0();
        mi4Var.X0(true);
    }

    @Override // ti4
    public final void c() {
        wz5 I = wz5.I(this.F.d.c, null, this);
        final byte b = 0;
        I.b(R.drawable.msg_copy, kh6.M0(2131751720, null), new Runnable(this) { // from class: ji4
            public final /* synthetic */ ki4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                ki4 ki4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = ki4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(ki4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        ki4Var.d();
                        break;
                    default:
                        ki4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_qrcode, kh6.M0(2131750426, null), new Runnable(this) { // from class: ji4
            public final /* synthetic */ ki4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                ki4 ki4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = ki4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(ki4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        ki4Var.d();
                        break;
                    default:
                        ki4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        I.b(R.drawable.msg_delete, kh6.M0(2131751492, null), new Runnable(this) { // from class: ji4
            public final /* synthetic */ ki4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                ki4 ki4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = ki4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(ki4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        ki4Var.d();
                        break;
                    default:
                        ki4Var.a();
                        break;
                }
            }
        }, true);
        if (kh6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
