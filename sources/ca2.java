// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ca2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ha2 b;

    public /* synthetic */ ca2(ha2 ha2Var, byte b) {
        this.a = b;
        this.b = ha2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ha2 ha2Var = this.b;
        switch (b) {
            case 0:
                ha2Var.l0();
                break;
            case 1:
                ha2Var.k0();
                break;
            case 2:
                ha2Var.b.dismiss();
                ha2Var.finishFragment();
                break;
            case 3:
                ha2Var.N.setChecked(ha2Var.x0.autotranslation);
                break;
            default:
                ha2Var.e.setImageDrawable(ha2Var.r);
                ha2Var.c0.o(R.drawable.msg_addphoto, ue6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = ha2Var.D0;
                if (user != null) {
                    user.photo = null;
                    ha2Var.getMessagesController().i4(ha2Var.D0, true, false);
                }
                ha2Var.P0 = true;
                if (ha2Var.S0 == null) {
                    ha2Var.S0 = new t69(R.raw.camera_outline, gl.M(50.0f), gl.M(50.0f), false, null);
                }
                ha2Var.c0.e.setTranslationX(-gl.M(8.0f));
                ha2Var.c0.e.setAnimation(ha2Var.S0);
                break;
        }
    }
}
