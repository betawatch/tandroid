// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sn4 extends ao4 {
    public final /* synthetic */ tn4 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sn4(tn4 tn4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.I = tn4Var;
    }

    @Override // ao4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        un4 un4Var = this.I.d;
        un4Var.T1.remove(tL_exportedChatlistInvite);
        un4Var.X0();
        un4Var.Y0(true);
    }

    @Override // ao4
    public final void c() {
        g76 I = g76.I(this.I.d.c, null, this);
        final byte b = 0;
        I.b(R.drawable.msg_copy, xo6.M0(2131751685, null), new Runnable(this) { // from class: rn4
            public final /* synthetic */ sn4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                sn4 sn4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = sn4Var.y;
                        if (str != null && cn.g(str)) {
                            new d61(sn4Var.I.d.U1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        sn4Var.d();
                        break;
                    default:
                        sn4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_qrcode, xo6.M0(2131750353, null), new Runnable(this) { // from class: rn4
            public final /* synthetic */ sn4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                sn4 sn4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = sn4Var.y;
                        if (str != null && cn.g(str)) {
                            new d61(sn4Var.I.d.U1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        sn4Var.d();
                        break;
                    default:
                        sn4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        I.b(R.drawable.msg_delete, xo6.M0(2131751457, null), new Runnable(this) { // from class: rn4
            public final /* synthetic */ sn4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                sn4 sn4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = sn4Var.y;
                        if (str != null && cn.g(str)) {
                            new d61(sn4Var.I.d.U1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        sn4Var.d();
                        break;
                    default:
                        sn4Var.a();
                        break;
                }
            }
        }, true);
        if (xo6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
