// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bd2 b;

    public /* synthetic */ uc2(bd2 bd2Var, byte b) {
        this.a = b;
        this.b = bd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bd2 bd2Var = this.b;
        switch (b) {
            case 0:
                bd2Var.t0();
                break;
            case 1:
                bd2Var.b.dismiss();
                bd2Var.finishFragment();
                break;
            case 2:
                bd2Var.s0();
                break;
            case 3:
                bd2Var.e.setImageDrawable(bd2Var.r);
                bd2Var.g0.o(R.drawable.msg_addphoto, oo6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = bd2Var.H0;
                if (user != null) {
                    user.photo = null;
                    bd2Var.getMessagesController().p4(bd2Var.H0, true, false);
                }
                bd2Var.T0 = true;
                if (bd2Var.W0 == null) {
                    bd2Var.W0 = new qi9(R.raw.camera_outline, an.M(50.0f), an.M(50.0f), false, null);
                }
                bd2Var.g0.e.setTranslationX(-an.M(8.0f));
                bd2Var.g0.e.setAnimation(bd2Var.W0);
                break;
            default:
                bd2Var.R.setChecked(bd2Var.B0.autotranslation);
                break;
        }
    }
}
