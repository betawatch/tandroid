// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kn4 extends sn4 {
    public final /* synthetic */ ln4 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn4(ln4 ln4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.I = ln4Var;
    }

    @Override // sn4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        mn4 mn4Var = this.I.d;
        mn4Var.T1.remove(tL_exportedChatlistInvite);
        mn4Var.X0();
        mn4Var.Y0(true);
    }

    @Override // sn4
    public final void c() {
        w66 I = w66.I(this.I.d.c, null, this);
        final byte b = 0;
        I.b(R.drawable.msg_copy, oo6.M0(2131751685, null), new Runnable(this) { // from class: jn4
            public final /* synthetic */ kn4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                kn4 kn4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = kn4Var.y;
                        if (str != null && an.g(str)) {
                            new w51(kn4Var.I.d.U1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        kn4Var.d();
                        break;
                    default:
                        kn4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_qrcode, oo6.M0(2131750352, null), new Runnable(this) { // from class: jn4
            public final /* synthetic */ kn4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                kn4 kn4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = kn4Var.y;
                        if (str != null && an.g(str)) {
                            new w51(kn4Var.I.d.U1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        kn4Var.d();
                        break;
                    default:
                        kn4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        I.b(R.drawable.msg_delete, oo6.M0(2131751457, null), new Runnable(this) { // from class: jn4
            public final /* synthetic */ kn4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                kn4 kn4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = kn4Var.y;
                        if (str != null && an.g(str)) {
                            new w51(kn4Var.I.d.U1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        kn4Var.d();
                        break;
                    default:
                        kn4Var.a();
                        break;
                }
            }
        }, true);
        if (oo6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
