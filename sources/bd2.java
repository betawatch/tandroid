// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class bd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ id2 b;

    public /* synthetic */ bd2(id2 id2Var, byte b) {
        this.a = b;
        this.b = id2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        id2 id2Var = this.b;
        switch (b) {
            case 0:
                id2Var.s0();
                break;
            case 1:
                id2Var.b.dismiss();
                id2Var.finishFragment();
                break;
            case 2:
                id2Var.r0();
                break;
            case 3:
                id2Var.e.setImageDrawable(id2Var.r);
                id2Var.g0.o(R.drawable.msg_addphoto, uo6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = id2Var.H0;
                if (user != null) {
                    user.photo = null;
                    id2Var.getMessagesController().o4(id2Var.H0, true, false);
                }
                id2Var.T0 = true;
                if (id2Var.W0 == null) {
                    id2Var.W0 = new vi9(R.raw.camera_outline, cn.M(50.0f), cn.M(50.0f), false, null);
                }
                id2Var.g0.e.setTranslationX(-cn.M(8.0f));
                id2Var.g0.e.setAnimation(id2Var.W0);
                break;
            default:
                id2Var.R.setChecked(id2Var.B0.autotranslation);
                break;
        }
    }
}
