// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bg4 extends kg4 {
    public final /* synthetic */ cg4 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg4(cg4 cg4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = cg4Var;
    }

    @Override // kg4
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        dg4 dg4Var = this.F.d;
        dg4Var.U1.remove(tL_exportedChatlistInvite);
        dg4Var.c1();
        dg4Var.d1(true);
    }

    @Override // kg4
    public final void c() {
        jw5 I = jw5.I(this.F.d.c, null, this);
        final byte b = 0;
        I.b(R.drawable.msg_copy, xd6.M0(2131751719, null), new Runnable(this) { // from class: ag4
            public final /* synthetic */ bg4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                bg4 bg4Var = this.b;
                switch (b2) {
                    case 0:
                        String str = bg4Var.y;
                        if (str != null && hl.g(str)) {
                            new e31(bg4Var.F.d.V1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        bg4Var.d();
                        break;
                    default:
                        bg4Var.a();
                        break;
                }
            }
        }, false);
        final byte b2 = 1;
        I.b(R.drawable.msg_qrcode, xd6.M0(2131750425, null), new Runnable(this) { // from class: ag4
            public final /* synthetic */ bg4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                bg4 bg4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = bg4Var.y;
                        if (str != null && hl.g(str)) {
                            new e31(bg4Var.F.d.V1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        bg4Var.d();
                        break;
                    default:
                        bg4Var.a();
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        I.b(R.drawable.msg_delete, xd6.M0(2131751491, null), new Runnable(this) { // from class: ag4
            public final /* synthetic */ bg4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                bg4 bg4Var = this.b;
                switch (b22) {
                    case 0:
                        String str = bg4Var.y;
                        if (str != null && hl.g(str)) {
                            new e31(bg4Var.F.d.V1, null).k(false).j();
                            break;
                        }
                        break;
                    case 1:
                        bg4Var.d();
                        break;
                    default:
                        bg4Var.a();
                        break;
                }
            }
        }, true);
        if (xd6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
