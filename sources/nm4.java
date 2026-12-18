// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nm4 extends vm4 {
    public final /* synthetic */ om4 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nm4(om4 om4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.I = om4Var;
    }

    @Override // vm4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        pm4 pm4Var = this.I.d;
        pm4Var.T1.remove(tL_exportedChatlistInvite);
        pm4Var.W0();
        pm4Var.X0(true);
    }

    @Override // vm4
    public final void c() {
        y56 I = y56.I(this.I.d.c, null, this);
        final byte b = 0;
        I.b(R.drawable.msg_copy, on6.M0(2131751721, null), new Runnable(this) { // from class: mm4
            public final /* synthetic */ nm4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                nm4 nm4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = nm4Var.y;
                        if (str != null && cm.g(str)) {
                            new d51(nm4Var.I.d.U1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        nm4Var.d();
                        break;
                    default:
                        nm4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_qrcode, on6.M0(2131750399, null), new Runnable(this) { // from class: mm4
            public final /* synthetic */ nm4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                nm4 nm4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = nm4Var.y;
                        if (str != null && cm.g(str)) {
                            new d51(nm4Var.I.d.U1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        nm4Var.d();
                        break;
                    default:
                        nm4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        I.b(R.drawable.msg_delete, on6.M0(2131751493, null), new Runnable(this) { // from class: mm4
            public final /* synthetic */ nm4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                nm4 nm4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = nm4Var.y;
                        if (str != null && cm.g(str)) {
                            new d51(nm4Var.I.d.U1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        nm4Var.d();
                        break;
                    default:
                        nm4Var.a();
                        break;
                }
            }
        }, true);
        if (on6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
