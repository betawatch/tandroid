// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qh4 extends ai4 {
    public final /* synthetic */ rh4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qh4(rh4 rh4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = rh4Var;
    }

    @Override // ai4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        sh4 sh4Var = this.F.d;
        sh4Var.Q1.remove(tL_exportedChatlistInvite);
        sh4Var.W0();
        sh4Var.X0(true);
    }

    @Override // ai4
    public final void c() {
        by5 I = by5.I(this.F.d.c, null, this);
        final byte b = 0;
        I.b(R.drawable.msg_copy, of6.M0(2131751719, null), new Runnable(this) { // from class: ph4
            public final /* synthetic */ qh4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                qh4 qh4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = qh4Var.y;
                        if (str != null && ol.g(str)) {
                            new b41(qh4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        qh4Var.d();
                        break;
                    default:
                        qh4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_qrcode, of6.M0(2131750425, null), new Runnable(this) { // from class: ph4
            public final /* synthetic */ qh4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                qh4 qh4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = qh4Var.y;
                        if (str != null && ol.g(str)) {
                            new b41(qh4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        qh4Var.d();
                        break;
                    default:
                        qh4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        I.b(R.drawable.msg_delete, of6.M0(2131751491, null), new Runnable(this) { // from class: ph4
            public final /* synthetic */ qh4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                qh4 qh4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = qh4Var.y;
                        if (str != null && ol.g(str)) {
                            new b41(qh4Var.F.d.R1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        qh4Var.d();
                        break;
                    default:
                        qh4Var.a();
                        break;
                }
            }
        }, true);
        if (of6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
